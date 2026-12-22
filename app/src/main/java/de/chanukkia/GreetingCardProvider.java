package de.chanukkia;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.OpenableColumns;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/** Grants the selected Android recipient read access to a single generated PNG. */
public final class GreetingCardProvider extends ContentProvider {
    private static final String DIRECTORY = "shared-greeting-cards";
    private static final String SUFFIX = ".greeting-card";
    private static final Pattern FILE_NAME = Pattern.compile("[0-9a-f-]{36}\\.png");
    private static final String DISPLAY_NAME = "chanukkia.png";

    static Uri store(Context context, byte[] png) throws IOException {
        File directory = new File(context.getCacheDir(), DIRECTORY);
        if (!directory.isDirectory() && !directory.mkdirs()) {
            throw new IOException("Unable to create the greeting card cache");
        }
        long cutoff = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1);
        File[] expired = directory.listFiles(file ->
                FILE_NAME.matcher(file.getName()).matches() && file.lastModified() < cutoff);
        if (expired != null) {
            for (File file : expired) file.delete();
        }
        File card = new File(directory, UUID.randomUUID() + ".png");
        try (FileOutputStream stream = new FileOutputStream(card)) {
            stream.write(png);
        } catch (IOException error) {
            card.delete();
            throw error;
        }
        return new Uri.Builder().scheme("content")
                .authority(context.getPackageName() + SUFFIX).appendPath(card.getName()).build();
    }

    @Override public boolean onCreate() {
        return true;
    }

    @Override public String getType(Uri uri) {
        return findCard(uri) == null ? null : "image/png";
    }

    @Override public Cursor query(Uri uri, String[] projection, String selection,
                                  String[] selectionArgs, String sortOrder) {
        String[] columns = projection != null ? projection
                : new String[]{OpenableColumns.DISPLAY_NAME, OpenableColumns.SIZE};
        MatrixCursor cursor = new MatrixCursor(columns, 1);
        File file = findCard(uri);
        if (file != null) {
            MatrixCursor.RowBuilder row = cursor.newRow();
            for (String column : columns) {
                switch (column) {
                    case OpenableColumns.DISPLAY_NAME -> row.add(DISPLAY_NAME);
                    case OpenableColumns.SIZE -> row.add(file.length());
                    default -> row.add(null);
                }
            }
        }
        return cursor;
    }

    @Override public ParcelFileDescriptor openFile(Uri uri, String mode) throws FileNotFoundException {
        File file = findCard(uri);
        if (!"r".equals(mode) || file == null) throw new FileNotFoundException();
        return ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY);
    }

    private File findCard(Uri uri) {
        Context context = getContext();
        if (context == null || uri.getPathSegments().size() != 1
                || !FILE_NAME.matcher(uri.getLastPathSegment()).matches()
                || !(context.getPackageName() + SUFFIX).equals(uri.getAuthority())) {
            return null;
        }
        File file = new File(new File(context.getCacheDir(), DIRECTORY), uri.getLastPathSegment());
        return file.isFile() ? file : null;
    }

    @Override public Uri insert(Uri uri, ContentValues values) {
        throw new UnsupportedOperationException();
    }

    @Override public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        throw new UnsupportedOperationException();
    }

    @Override public int delete(Uri uri, String selection, String[] selectionArgs) {
        throw new UnsupportedOperationException();
    }
}
