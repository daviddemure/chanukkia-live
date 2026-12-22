/* UI translations supplement the existing liturgical and interface strings. */
const localization = (() => {
    const catalog = {
      "Chanukka": {
        "nl": "Chanoeka"
      },
      "${days} Tage bis Chanukka": {
        "nl": "Nog {} dagen tot Chanoeka"
      },
      "Chanukka-Zeit": {
        "nl": "Chanoekatijd",
        "fr": "Période de Hanoucca",
        "es": "Periodo de Janucá"
      },
      "Koordinaten": {
        "nl": "Coördinaten",
        "fr": "Coordonnées",
        "es": "Coordenadas"
      },
      "Richtwert": {
        "nl": "Richttijd",
        "fr": "Heure indicative",
        "es": "Hora orientativa"
      },
      "Vorschlag nach Gerätezeitzone:": {
        "nl": "Suggestie op basis van de apparaattijdzone:",
        "fr": "Suggestion d’après le fuseau horaire de l’appareil :",
        "es": "Sugerencia según la zona horaria del dispositivo:"
      },
      "Zeitzone übernommen. Bitte Ort oder Koordinaten selbst wählen.": {
        "nl": "Tijdzone overgenomen. Kies zelf een plaats of voer coördinaten in.",
        "fr": "Fuseau horaire repris. Choisissez un lieu ou saisissez les coordonnées.",
        "es": "Zona horaria aplicada. Elige un lugar o introduce las coordenadas."
      },
      "Ungültige IANA-Zeitzone": {
        "nl": "Ongeldige IANA-tijdzone",
        "fr": "Fuseau horaire IANA invalide",
        "es": "Zona horaria IANA no válida"
      },
      "Sicherung erstellt. Kopiere und bewahre den Text sicher auf.": {
        "nl": "Back-up gemaakt. Kopieer de tekst en bewaar die op een veilige plek.",
        "fr": "Sauvegarde créée. Copiez le texte et conservez-le en lieu sûr.",
        "es": "Copia creada. Copia el texto y guárdalo en un lugar seguro."
      },
      "Kopiert": {
        "nl": "Gekopieerd",
        "fr": "Copié",
        "es": "Copiado"
      },
      "Text markiert. Bitte manuell kopieren.": {
        "nl": "Tekst geselecteerd. Kopieer de tekst handmatig.",
        "fr": "Texte sélectionné. Copiez-le manuellement.",
        "es": "Texto seleccionado. Cópialo manualmente."
      },
      "Gültige Sicherung. Erneut auf Wiederherstellen tippen, um lokale Daten zu ersetzen.": {
        "nl": "Geldige back-up. Tik nogmaals op Herstellen om de lokale gegevens te vervangen.",
        "fr": "Sauvegarde valide. Touchez de nouveau Restaurer pour remplacer les données locales.",
        "es": "Copia válida. Toca de nuevo Restaurar para sustituir los datos locales."
      },
      "Wiederhergestellt": {
        "nl": "Hersteld",
        "fr": "Restauré",
        "es": "Restaurado"
      },
      "Ungültige Sicherung. Keine Daten verändert.": {
        "nl": "Ongeldige back-up. De gegevens zijn ongewijzigd.",
        "fr": "Sauvegarde invalide. Les données restent intactes.",
        "es": "Copia no válida. Los datos se conservan."
      },
      "Grußkarte konnte nicht geteilt werden.": {
        "nl": "De wenskaart kon niet worden gedeeld."
      },
      "Grußkarte konnte nicht erstellt werden.": {
        "nl": "De wenskaart kon niet worden gemaakt.",
        "fr": "Impossible de créer la carte de vœux.",
        "es": "No se pudo crear la tarjeta."
      },
      "Standort und Leuchter": {
        "nl": "Locatie en chanoekia"
      },
      "Zeitzone (IANA)": {
        "nl": "Tijdzone (IANA)"
      },
      "Ort aus Zeitzone vorschlagen": {
        "nl": "Plaats voorstellen op basis van de tijdzone",
        "fr": "Suggérer un lieu selon le fuseau horaire",
        "es": "Sugerir un lugar según la zona horaria"
      },
      "Kein GPS. Ortsvorschlag aus der Gerätezeitzone; bitte überprüfen.": {
        "nl": "Plaats voorgesteld op basis van de tijdzone van het apparaat. Controleer de suggestie.",
        "fr": "Lieu suggéré à partir du fuseau horaire de l’appareil. Vérifiez la suggestion.",
        "es": "Lugar sugerido según la zona horaria del dispositivo. Comprueba la sugerencia."
      },
      "Leuchtermodell": {
        "nl": "Model van de chanoekia",
        "fr": "Modèle de chandelier",
        "es": "Modelo de januquiá"
      },
      "Individuelle Zündgewohnheit": {
        "nl": "Eigen gewoonte voor het aansteken",
        "fr": "Coutume d’allumage personnelle",
        "es": "Costumbre de encendido personal"
      },
      "Sonnenuntergang oder Nachtbeginn als Richtwert. Gemeindebräuche können abweichen.": {
        "nl": "Zonsondergang of het vallen van de nacht als richttijd. Plaatselijke gebruiken kunnen afwijken.",
        "fr": "Le coucher du soleil ou la tombée de la nuit sert de repère. Les coutumes locales peuvent varier.",
        "es": "La puesta del sol o el anochecer sirven de referencia. Las costumbres locales pueden variar."
      },
      "Einrichtung öffnen": {
        "nl": "Configuratie openen",
        "fr": "Ouvrir la configuration",
        "es": "Abrir la configuración"
      },
      "Rückgängig": {
        "nl": "Ongedaan maken"
      },
      "Gebete üben": {
        "nl": "Gebeden oefenen"
      },
      "Tempo": {
        "nl": "Snelheid"
      },
      "Wiederholen": {
        "nl": "Herhalen"
      },
      "Höre die vollständige Bracha langsam oder wiederholt. Lernhilfe, keine Aussprachebewertung.": {
        "nl": "Luister langzaam of herhaaldelijk naar de hele bracha om te oefenen.",
        "fr": "Écoutez la bénédiction entière au ralenti ou en boucle pour vous entraîner.",
        "es": "Escucha la bendición completa a menor velocidad o en bucle para practicar."
      },
      "Datensicherung": {
        "nl": "Back-up"
      },
      "Kopiere den Sicherungstext in eine sichere Notiz. Wiederherstellung ersetzt die lokalen Daten nach zweiter Bestätigung.": {
        "nl": "Kopieer de back-uptekst naar een veilige notitie. Herstellen vervangt de lokale gegevens na een tweede bevestiging.",
        "fr": "Copiez le texte dans une note sûre. La restauration remplace les données locales après une seconde confirmation.",
        "es": "Copia el texto en una nota segura. La restauración sustituye los datos locales tras una segunda confirmación."
      },
      "Sicherung erstellen": {
        "nl": "Back-up maken"
      },
      "Text kopieren": {
        "nl": "Tekst kopiëren"
      },
      "Wiederherstellen": {
        "nl": "Herstellen"
      },
      "Chanukka-Grußkarte": {
        "nl": "Chanoekawenskaart"
      },
      "Grußkarte erstellen": {
        "nl": "Wenskaart maken",
        "fr": "Créer la carte de vœux",
        "es": "Crear la tarjeta"
      },
      "Willkommen bei Chanukkia Live": {
        "nl": "Welkom bij Chanukkia Live",
        "fr": "Bienvenue dans Chanukkia Live",
        "es": "Te damos la bienvenida a Chanukkia Live"
      },
      "Wähle Sprache und Ort. Alles bleibt lokal. Die App begleitet das Lichterfest, ersetzt aber keine echten Lichter.": {
        "nl": "Kies je taal en locatie. Je keuzes blijven op dit apparaat. De app begeleidt het lichtfeest naast het aansteken van echte kaarsen.",
        "fr": "Choisissez la langue et le lieu. Vos choix restent sur l’appareil. L’application accompagne la fête des lumières.",
        "es": "Elige el idioma y el lugar. Tus opciones se guardan en el dispositivo. La aplicación acompaña la fiesta de las luces."
      },
      "Ort vorschlagen": {
        "nl": "Plaats voorstellen",
        "fr": "Suggérer un lieu",
        "es": "Sugerir un lugar"
      },
      "Los geht’s": {
        "nl": "Aan de slag"
      },
      "Überspringen": {
        "nl": "Overslaan"
      },
      "Silber": {
        "nl": "Zilver"
      },
      "Messing": {
        "nl": "Messing"
      },
      "Gerade Arme": {
        "nl": "Rechte armen"
      },
      "Sonnenuntergang": {
        "nl": "Zonsondergang",
        "fr": "Coucher du soleil",
        "es": "Puesta del sol"
      },
      "Nachtbeginn": {
        "nl": "Het vallen van de nacht",
        "fr": "Tombée de la nuit",
        "es": "Anochecer"
      },
      "Noch keine vollständig entzündeten Abende.": {
        "nl": "Nog geen volledig aangestoken avonden.",
        "fr": "Aucune soirée d’allumage terminée.",
        "es": "Aún no se ha completado el encendido de ningún día."
      },
      "Schehechejanu bei erstmaligem Entzünden": {
        "nl": "Sjehechejanoe bij het eerste aansteken",
        "fr": "Chéhé’héyanou au premier allumage",
        "es": "Shehejeianu al encender por primera vez"
      },
      "Segenssprüche": {
        "nl": "zegeningen"
      },
      "Zündzeit": {
        "nl": "Aansteken om"
      },
      "Heute": {
        "nl": "Vandaag"
      },
      "Begonnene Festabende": {
        "nl": "Begonnen feestavonden"
      },
      "Ortszeit": {
        "nl": "Plaatselijke tijd"
      },
      "Vorheriges Jahr": {
        "nl": "Vorig jaar"
      },
      "Nächstes Jahr": {
        "nl": "Volgend jaar"
      },
      "Heutigen Abend wählen": {
        "nl": "Kies de avond van vandaag"
      },
      "Kalender öffnen": {
        "nl": "Kalender openen"
      },
      "Übersetzung": {
        "nl": "Vertaling"
      },
      "Die Instrumentalfassung findest du unter Musik.": {
        "nl": "De instrumentale versie staat onder Muziek."
      },
      "Musik starten": {
        "nl": "Muziek afspelen"
      },
      "Musik stoppen": {
        "nl": "Muziek stoppen"
      },
      "Lichtermeditation": {
        "nl": "Lichtmeditatie"
      },
      "Chanukkia": {
        "nl": "Chanoekia"
      },
      "Lernen": {
        "nl": "Oefenen"
      },
      "Kalender": {
        "nl": "Kalender"
      },
      "Wissen": {
        "nl": "Informatie"
      },
      "Grußkarte teilen": {
        "nl": "Wenskaart delen"
      },
      "PNG speichern": {
        "nl": "PNG opslaan"
      },
      "Lautstärke": {
        "nl": "Volume"
      },
      "Brachot lernen": {
        "nl": "Brachot oefenen"
      },
      "Alle drei Brachot unabhängig vom Festabend üben.": {
        "nl": "Oefen alle drie brachot op elke gewenste dag."
      },
      "Weitere Gebete und Lieder": {
        "nl": "Andere gebeden en liederen"
      },
      "Die acht Festabende": {
        "nl": "De acht feestavonden"
      },
      "Zündzeiten sind astronomische Richtwerte. Örtliche Minhagim beachten.": {
        "nl": "De tijden zijn astronomische schattingen. Volg de plaatselijke gebruiken."
      },
      "Gebetstext und Übersetzung": {
        "nl": "Gebedstekst en vertaling"
      },
      "Weitere Aktionen": {
        "nl": "Meer acties"
      },
      "Bitte zuerst die markierte Fassung wählen.": {
        "nl": "Kies eerst de gemarkeerde houder."
      },
      "Die Kerzen dieses Abends sind abgebrannt.": {
        "nl": "De kaarsen van deze avond zijn opgebrand."
      },
      "Virtuelle Brenndauer": {
        "nl": "Virtuele brandduur"
      },
      "5 und 15 Minuten dienen nur der digitalen Demonstration.": {
        "nl": "Vijf en vijftien minuten zijn bedoeld voor de digitale demonstratie."
      },
      "Automatisch einsetzen": {
        "nl": "Automatisch plaatsen"
      },
      "Kerzen manuell einsetzen": {
        "nl": "Kaarsen handmatig plaatsen"
      },
      "${placed.length}/${a.length} eingesetzt. Festlichter von rechts nach links.": {
        "nl": "{}/{} geplaatst. Plaats de feestkaarsen van rechts naar links."
      },
      "Schamasch einsetzen": {
        "nl": "Sjamasj plaatsen"
      },
      "Nächstes Festlicht einsetzen": {
        "nl": "Volgende feestkaars plaatsen"
      },
      "Nächste Kerze einsetzen": {
        "nl": "Volgende kaars plaatsen"
      },
      "Tippe auf die markierte Fassung.": {
        "nl": "Tik op de gemarkeerde houder."
      },
      "Abend neu beginnen": {
        "nl": "Avond opnieuw beginnen"
      },
      "Schamasch erneut anzünden": {
        "nl": "Sjamasj opnieuw aansteken"
      },
      "Der Schamasch ist abgebrannt. Du kannst ihn erneut anzünden.": {
        "nl": "De sjamasj is opgebrand. Je kunt hem opnieuw aansteken."
      },
      "· Vorschau": {
        "nl": "· Voorbeeld"
      },
      "Bewegungssensoren": {
        "nl": "Bewegingssensoren"
      },
      "Aus: ruhige Animation ohne Neigung.": {
        "nl": "Uit: rustige animatie zonder kanteling."
      },
      "Aktiv: reagiert auf die Bewegung des Geräts.": {
        "nl": "Aan: reageert op beweging van het apparaat."
      },
      "Keine Sensordaten empfangen. Normale Animation bleibt aktiv.": {
        "nl": "Geen sensorgegevens ontvangen. De gewone animatie blijft actief."
      },
      "Musik": {
        "nl": "Muziek"
      },
      "Im Zeremonienmodus startet die Musik nach den Gebeten und dem Entzünden aller Lichter.": {
        "nl": "In de ceremoniemodus begint de muziek na de gebeden en nadat alle kaarsen zijn aangestoken."
      },
      "Schließen": {
        "nl": "Sluiten"
      },
      "Gebet abspielen": {
        "nl": "Gebed afspelen"
      },
      "Gebet stoppen": {
        "nl": "Gebed stoppen"
      },
      "Gebetsaufnahme nicht verfügbar.": {
        "nl": "De gebedsopname is niet beschikbaar."
      },
      "Fortschritt der Zeremonie": {
        "nl": "Voortgang van de ceremonie"
      },
      "${completed} von ${total} Schritten abgeschlossen": {
        "nl": "{} van {} stappen voltooid"
      },
      "Frohes Chanukka!": {
        "nl": "Fijn Chanoeka!"
      },
      "Dynamischer Kerzenschatten": {
        "nl": "Bewegende kaarsschaduwen"
      },
      "Betrachtungsmodus. Berühren, um Schließen einzublenden.": {
        "nl": "Kijkmodus. Tik om de knop Sluiten te tonen."
      },
      "Übungsmodus · kein Archiveintrag": {
        "nl": "Oefenmodus · niets wordt gearchiveerd"
      },
      "Festmodus · Fortschritt wird gespeichert": {
        "nl": "Feestmodus · voortgang wordt opgeslagen"
      },
      "Zum Festmodus": {
        "nl": "Naar de feestmodus"
      },
      "Üben": {
        "nl": "Oefenen"
      },
      "Ausgewählten Ort bestätigen": {
        "nl": "Gekozen plaats bevestigen"
      },
      "Zündzeit: bitte zuerst Ort bestätigen": {
        "nl": "Bevestig eerst de plaats om de aansteektijd te zien"
      },
      "Schritt ${stage} von 5": {
        "nl": "Stap {} van 5"
      },
      "Zu den Brachot": {
        "nl": "Naar de brachot"
      },
      "Zum Abschlussgebet": {
        "nl": "Naar het slotgebed"
      },
      "Betrachtungsmodus öffnen": {
        "nl": "Kijkmodus openen"
      },
      "Betrachtungsmodus schließen": {
        "nl": "Kijkmodus sluiten"
      },
      "Einstellungen suchen": {
        "nl": "Instellingen zoeken"
      },
      "Erweiterte Einstellungen": {
        "nl": "Geavanceerde instellingen"
      },
      "Entzünde die Chanukkia, lerne die Brachot und entdecke lokale Zündzeiten. Du kannst jederzeit üben. Außerhalb des Festes wird kein Archiveintrag erstellt.": {
        "nl": "Steek de chanoekia aan, leer de brachot en bekijk de plaatselijke aansteektijden. Je kunt altijd oefenen. Buiten het feest wordt de voortgang niet gearchiveerd."
      },
      "Ort später auswählen": {
        "nl": "Plaats later kiezen"
      },
      "Kerzen und Zeremonie": {
        "nl": "Kaarsen en ceremonie"
      },
      "Standort und Kalender": {
        "nl": "Locatie en kalender"
      },
      "Erinnerungen": {
        "nl": "Herinneringen"
      },
      "Gebetstexte": {
        "nl": "Gebedsteksten"
      },
      "Sprache": {
        "nl": "Taal",
        "fr": "Langue",
        "es": "Idioma"
      },
      "Schriftgröße der Gebete": {
        "nl": "Tekstgrootte van de gebeden"
      },
      "Betrachtungsmodus automatisch öffnen": {
        "nl": "Kijkmodus automatisch openen"
      },
      "Sanfte Vibration (falls unterstützt)": {
        "nl": "Zachte trilling (indien ondersteund)"
      },
      "Energiesparende Animation": {
        "nl": "Energiezuinige animatie"
      },
      "Darstellung": {
        "nl": "Weergave",
        "fr": "Affichage",
        "es": "Apariencia"
      },
      "Farbschema": {
        "nl": "Kleurenschema",
        "fr": "Thème",
        "es": "Tema"
      },
      "System": {
        "nl": "Systeem",
        "fr": "Système",
        "es": "Sistema"
      },
      "Hell": {
        "nl": "Licht",
        "fr": "Clair",
        "es": "Claro"
      },
      "Dunkel": {
        "nl": "Donker",
        "fr": "Sombre",
        "es": "Oscuro"
      },
      "Automatischer Abendwechsel": {
        "nl": "Automatisch van avond wisselen",
        "fr": "Changement automatique de soirée",
        "es": "Cambio automático de noche"
      },
      "Aktuellen Abend auswählen": {
        "nl": "Huidige avond kiezen",
        "fr": "Sélectionner la soirée en cours",
        "es": "Seleccionar la noche actual"
      },
      "Breitengrad": {
        "nl": "Breedtegraad",
        "fr": "Latitude",
        "es": "Latitud"
      },
      "Längengrad": {
        "nl": "Lengtegraad",
        "fr": "Longitude",
        "es": "Longitud"
      },
      "Nachtbeginn (8,5°)": {
        "nl": "Het vallen van de nacht (8,5°)",
        "fr": "Tombée de la nuit (8,5°)",
        "es": "Anochecer (8,5°)"
      },
      "Freitag: Minuten vor Sonnenuntergang": {
        "nl": "Vrijdag: minuten vóór zonsondergang",
        "fr": "Vendredi : minutes avant le coucher du soleil",
        "es": "Viernes: minutos antes de la puesta del sol"
      },
      "Geführter Ablauf": {
        "nl": "Begeleide ceremonie",
        "fr": "Cérémonie guidée",
        "es": "Ceremonia guiada"
      },
      "Brenndauer": {
        "nl": "Brandduur",
        "fr": "Durée de combustion",
        "es": "Duración de las velas"
      },
      "Hinweis bei geöffneter App": {
        "nl": "Herinnering wanneer de app open is",
        "fr": "Rappel lorsque l’application est ouverte",
        "es": "Recordatorio con la aplicación abierta"
      },
      "Minuten vorher": {
        "nl": "Minuten van tevoren",
        "fr": "Minutes à l’avance",
        "es": "Minutos antes"
      },
      "Aufnahme": {
        "nl": "Opname",
        "fr": "Enregistrement",
        "es": "Grabación"
      },
      "Persönliches Chanukka-Archiv": {
        "nl": "Persoonlijk Chanoeka-archief",
        "fr": "Archives personnelles de Hanoucca",
        "es": "Archivo personal de Janucá"
      },
      "Virtuell vollendete Abende, kein Nachweis religiöser Pflichterfüllung.": {
        "nl": "Avonden die in de app zijn voltooid. Dit is geen bewijs van religieuze naleving.",
        "fr": "Soirées achevées dans l’application, sans valeur d’attestation religieuse.",
        "es": "Noches completadas en la aplicación, sin valor de acreditación religiosa."
      },
      "Sprich die Segenssprüche nach dem Entzünden des Schamasch und vor den Festlichtern.": {
        "nl": "Zeg de zegeningen na het aansteken van de sjamasj en vóór de feestkaarsen.",
        "fr": "Récitez les bénédictions après avoir allumé le chamach, avant les lumières de fête.",
        "es": "Recita las bendiciones tras encender el shamash y antes de las luces festivas."
      },
      "Die virtuelle Chanukkia ist eine Begleitung und ersetzt nicht das rituelle Entzünden realer Lichter.": {
        "nl": "De virtuele chanoekia begeleidt het feest. Het rituele aansteken gebeurt met echte kaarsen.",
        "fr": "La hanoukkia virtuelle accompagne la fête. L’allumage rituel se fait avec de vraies bougies.",
        "es": "La januquiá virtual acompaña la fiesta. El encendido ritual se realiza con velas reales."
      },
      "Geschichte, Tradition und Kalender.": {
        "nl": "Geschiedenis, traditie en kalender.",
        "fr": "Histoire, tradition et calendrier.",
        "es": "Historia, tradición y calendario."
      },
      "Die acht Abende": {
        "nl": "De acht avonden",
        "fr": "Les huit soirées",
        "es": "Las ocho noches"
      },
      "Geschichte und Bedeutung": {
        "nl": "Geschiedenis en betekenis",
        "fr": "Histoire et signification",
        "es": "Historia y significado"
      },
      "Chanukkia und Schamasch": {
        "nl": "Chanoekia en sjamasj",
        "fr": "Hanoukkia et chamach",
        "es": "Januquiá y shamash"
      },
      "Ma’oz Tzur und Bräuche": {
        "nl": "Ma’oz Tzur en gebruiken",
        "fr": "Ma’oz Tsour et coutumes",
        "es": "Ma’oz Tzur y costumbres"
      },
      "Quellen und Datenschutz": {
        "nl": "Bronnen en privacy",
        "fr": "Sources et confidentialité",
        "es": "Fuentes y privacidad"
      },
      "Am Freitag vor Schabbatkerzen, am Samstag nach Schabbat. Die App berechnet astronomische Richtwerte. Bitte örtliche Minhagim und verbindliche Zündzeiten beachten.": {
        "nl": "Op vrijdag vóór de sjabbatkaarsen, op zaterdag na sjabbat. De app berekent astronomische schattingen. Volg de plaatselijke gebruiken en de geldende tijden.",
        "fr": "Le vendredi, avant les bougies du Chabbat ; le samedi, après le Chabbat. L’application calcule des horaires indicatifs. Suivez les usages locaux et les horaires faisant autorité.",
        "es": "El viernes, antes de las velas de Shabat; el sábado, después de Shabat. La aplicación calcula horarios orientativos. Sigue las costumbres locales y los horarios oficiales."
      },
      "Chanukka erinnert an die Wiedereinweihung des Jerusalemer Tempels im Jahr 164 v. d. Z. nach dem Aufstand der Makkabäer. Das Fest beginnt am 25. Kislew und dauert acht Tage.": {
        "nl": "Chanoeka herdenkt de herinwijding van de tempel in Jeruzalem in 164 v.Chr., na de opstand van de Makkabeeën. Het feest begint op 25 kislev en duurt acht dagen.",
        "fr": "Hanoucca commémore la nouvelle consécration du Temple de Jérusalem en 164 avant notre ère, après la révolte des Maccabées. La fête commence le 25 kislev et dure huit jours.",
        "es": "Janucá conmemora la nueva consagración del Templo de Jerusalén en el año 164 a. e. c., tras la revuelta de los macabeos. La fiesta comienza el 25 de kislev y dura ocho días."
      },
      "Im Talmud (Schabbat 21b) wird erzählt, dass ein Vorrat reinen Öls für einen Tag acht Tage brannte.": {
        "nl": "Volgens de Talmoed (Sjabbat 21b) brandde een voorraad zuivere olie voor één dag acht dagen lang.",
        "fr": "Le Talmud (Chabbat 21b) raconte qu’une réserve d’huile pure pour un jour a brûlé huit jours.",
        "es": "El Talmud (Shabat 21b) cuenta que una reserva de aceite puro para un día ardió durante ocho días."
      },
      "Die acht Festlichter stehen auf gleicher Höhe. Der Schamasch ist davon abgesetzt. Jeden Abend wird rechts beginnend ein Licht ergänzt; entzündet wird das neueste Licht zuerst, dann nach rechts.": {
        "nl": "De acht feestkaarsen staan op dezelfde hoogte. De sjamasj staat apart. Vanaf rechts komt er elke avond een kaars bij. Steek eerst de nieuwste kaars aan, daarna de kaarsen rechts ervan.",
        "fr": "Les huit lumières de fête sont à la même hauteur. Le chamach est à part. Ajoutez une lumière chaque soir à partir de la droite. Allumez la plus récente en premier, puis continuez vers la droite.",
        "es": "Las ocho luces festivas están a la misma altura. El shamash está separado. Añade una luz cada noche empezando por la derecha. Enciende primero la más reciente y sigue hacia la derecha."
      },
      "Ma’oz Tzur ist ein traditioneller Hymnus, der häufig nach dem Anzünden gesungen wird. Zu den Bräuchen gehören Dreidel, Chanukka-Geld und in Öl gebackene Speisen.": {
        "nl": "Ma’oz Tzur is een traditioneel lied dat vaak na het aansteken wordt gezongen. Bij het feest horen de dreidel, chanoekageld en in olie gebakken gerechten.",
        "fr": "Ma’oz Tsour est un hymne traditionnel souvent chanté après l’allumage. Les coutumes comprennent la toupie, l’argent de Hanoucca et les aliments frits.",
        "es": "Ma’oz Tzur es un himno tradicional que suele cantarse después de encender las velas. Entre las costumbres están la peonza, el dinero de Janucá y los alimentos fritos."
      },
      "Kalender: hebräischer Kalender, 25. Kislew. Datumsabgleich mit Hebcal (hebcal.com). Tradition: Chabad, Anleitung zum Anzünden, chabad.org/holidays/chanukah.": {
        "nl": "Kalender: 25 kislev volgens de Hebreeuwse kalender, vergeleken met Hebcal (hebcal.com). Traditie: de aansteekhandleiding van Chabad, chabad.org/holidays/chanukah.",
        "fr": "Calendrier : 25 kislev selon le calendrier hébraïque, dates comparées à Hebcal (hebcal.com). Tradition : guide d’allumage de Chabad, chabad.org/holidays/chanukah.",
        "es": "Calendario: 25 de kislev según el calendario hebreo, contrastado con Hebcal (hebcal.com). Tradición: guía de encendido de Chabad, chabad.org/holidays/chanukah."
      },
      "Die App arbeitet offline. Kerzenstände und Einstellungen werden lokal gespeichert. Keine Werbung, keine Analyse- oder Netzwerkberechtigungen.": {
        "nl": "De app werkt offline. Kaarsstanden en instellingen blijven op het apparaat. De app bevat geen advertenties, analysefuncties of netwerktoegang.",
        "fr": "L’application fonctionne hors ligne. L’état des bougies et les paramètres sont stockés sur l’appareil. Pas de publicité, d’analyses ni d’autorisation réseau.",
        "es": "La aplicación funciona sin conexión. El estado de las velas y los ajustes se guardan en el dispositivo. Sin anuncios, análisis ni permisos de red."
      },
      "Manuelle Uhrzeit als Rückfalloption. Die standortbezogenen Richtzeiten findest du oben.": {
        "nl": "Handmatige tijd als alternatief. De richttijden voor je locatie staan hierboven.",
        "fr": "Heure manuelle de secours. Les horaires estimés selon le lieu figurent ci-dessus.",
        "es": "Hora manual como alternativa. Los horarios estimados según el lugar aparecen arriba."
      },
      "Samstag: Nachtbeginn 8,5° unter Horizont. Zeiten in gewählter Ortszeitzone. Außerhalb mittlerer Breiten können Werte fehlen.": {
        "nl": "Zaterdag: het vallen van de nacht bij 8,5° onder de horizon. Tijden gelden voor de gekozen tijdzone. Op hoge breedtegraden kunnen tijden ontbreken.",
        "fr": "Samedi : tombée de la nuit à 8,5° sous l’horizon. Horaires dans le fuseau choisi. Certaines valeurs peuvent manquer aux latitudes élevées.",
        "es": "Sábado: anochecer a 8,5° bajo el horizonte. Horas en la zona elegida. En latitudes altas pueden faltar valores."
      },
      "Der Bildschirm bleibt bei aktiver App eingeschaltet. Android-Systemleisten werden im Querformat ausgeblendet.": {
        "nl": "Het scherm blijft aan zolang de app actief is. In de compacte liggende lampweergave zijn de Android-systeembalken verborgen.",
        "fr": "L’écran reste allumé lorsque l’application est active. Les barres système sont masquées dans la vue compacte du chandelier.",
        "es": "La pantalla permanece encendida con la aplicación activa. Las barras del sistema se ocultan en la vista horizontal compacta."
      },
      "Hinweise funktionieren nur bei aktiver App. Keine Android-Hintergrundbenachrichtigung.": {
        "nl": "Herinneringen werken alleen zolang de app actief is.",
        "fr": "Les rappels fonctionnent uniquement lorsque l’application est active.",
        "es": "Los recordatorios solo funcionan con la aplicación activa."
      },
      "Akzentfarbe": {
        "nl": "Accentkleur"
      },
      "Android-Systemfarbe": {
        "nl": "Android-systeemkleur"
      },
      "Eigene Farbe": {
        "nl": "Eigen kleur"
      },
      "Akzentvorschau": {
        "nl": "Voorbeeld van accentkleur"
      },
      "Ausprobieren": {
        "nl": "Uitproberen"
      },
      "Android-Systemfarbe nicht verfügbar. Chanukkia Live Standard ist aktiv.": {
        "nl": "De Android-systeemkleur is niet beschikbaar. De standaardkleur van Chanukkia Live is actief."
      },
      "Chanukkia Live Standard": {
        "nl": "Standaardkleur van Chanukkia Live"
      },
      "Gold": {
        "nl": "Goud"
      },
      "Israelblau": {
        "nl": "Israëlisch blauw"
      },
      "Salbeigrün": {
        "nl": "Saliegroen"
      },
      "Petrol": {
        "nl": "Petrolblauw"
      },
      "Violett": {
        "nl": "Violet"
      },
      "Rosé": {
        "nl": "Roze"
      },
      "Kupfer": {
        "nl": "Koper"
      },
      "Ma’oz Tzur · Klavier & Klangflächen": {
        "nl": "Ma’oz Tzur · piano en klanklagen",
        "fr": "Ma’oz Tsour · piano et nappes",
        "es": "Ma’oz Tzur · piano y fondos sonoros",
        "uk": "Маоз Цур · фортепіано та звукові шари",
        "he": "מעוז צור · פסנתר ומרקמי צליל",
        "en": "Ma’oz Tzur · piano and textures"
      },
      "Ma’oz Tzur · ruhige Variation": {
        "nl": "Ma’oz Tzur · rustige variant",
        "fr": "Ma’oz Tsour · variation calme",
        "es": "Ma’oz Tzur · variación tranquila",
        "uk": "Маоз Цур · спокійна варіація",
        "he": "מעוז צור · וריאציה שקטה",
        "en": "Ma’oz Tzur · quiet variation"
      },
      "Lichtermeditation · Original": {
        "nl": "Lichtmeditatie · origineel",
        "fr": "Méditation de lumière · originale",
        "es": "Meditación de luz · original",
        "uk": "Медитація зі світлом · оригінал",
        "he": "מדיטציית אור · מקורית",
        "en": "Light meditation · original"
      },
      "Audio · Chanukkia Live. Ma’oz Tzur und Ma’oz Tzur Ambient verwenden die traditionelle Melodie Nr. 10 aus": {
        "nl": "Audio · Chanukkia Live. Ma’oz Tzur en Ma’oz Tzur Ambient gebruiken de traditionele melodie nr. 10 uit",
        "fr": "Audio · Chanukkia Live. Ma’oz Tsour et sa variation utilisent la mélodie traditionnelle no 10 de",
        "es": "Audio · Chanukkia Live. Ma’oz Tzur y su variación usan la melodía tradicional n.º 10 de",
        "uk": "Аудіо · Chanukkia Live. Маоз Цур і його варіація використовують традиційну мелодію № 10 з видання",
        "he": "שמע · Chanukkia Live. מעוז צור והווריאציה שלו מבוססים על לחן מסורתי מס׳ 10 מתוך",
        "en": "Audio · Chanukkia Live. Ma’oz Tzur and its variation use traditional melody No. 10 from"
      },
      "(gemeinfreie Notenvorlage). Neue Instrumentalarrangements und Lichtermeditation ·": {
        "nl": "(partituur in het publieke domein). Nieuwe instrumentale arrangementen en lichtmeditatie ·",
        "fr": "(partition dans le domaine public). Nouveaux arrangements instrumentaux et méditation de lumière ·",
        "es": "(partitura de dominio público). Nuevos arreglos instrumentales y meditación de luz ·",
        "uk": "(ноти в суспільному надбанні). Нові інструментальні аранжування та медитація зі світлом ·",
        "he": "(תווים בנחלת הכלל). עיבודים אינסטרומנטליים חדשים ומדיטציית אור ·",
        "en": "(public-domain score). New instrumental arrangements and light meditation ·"
      },
      ". Drei Brachot und HaNerot Halalu · lokale hebräische Sprachsynthese mit": {
        "nl": ". Drie brachot en HaNerot Halalu · lokale Hebreeuwse spraaksynthese met",
        "fr": ". Trois bénédictions et Hanerot Halalu · synthèse vocale hébraïque locale avec",
        "es": ". Tres bendiciones y Hanerot Halalu · síntesis local de voz hebrea con",
        "uk": ". Три благословення й Га-нерот галалу · локальний синтез голосу івритом за допомогою",
        "he": ". שלוש ברכות והנרות הללו · דיבור מסונתז מקומי בעברית באמצעות",
        "en": ". Three blessings and Hanerot Halalu · local Hebrew speech synthesis with"
      },
      "und eigenen Aussprachevorgaben ·": {
        "nl": "en eigen uitspraakinstructies ·",
        "fr": "et des consignes de prononciation propres à l’application ·",
        "es": "e indicaciones de pronunciación propias ·",
        "uk": "і власних правил вимови ·",
        "he": "והנחיות הגייה מותאמות ·",
        "en": "and custom pronunciation guidance ·"
      },
      "Navigation": {
        "nl": "Navigatie",
        "fr": "Navigation",
        "es": "Navegación",
        "uk": "Навігація",
        "he": "ניווט",
        "en": "Navigation"
      },
      "Festjahr": {
        "nl": "Feestjaar",
        "fr": "Année de la fête",
        "es": "Año de la fiesta",
        "uk": "Рік свята",
        "he": "שנת החג",
        "en": "Festival year"
      },
      "Abend auswählen": {
        "nl": "Avond kiezen",
        "fr": "Choisir une soirée",
        "es": "Elegir una noche",
        "uk": "Вибрати вечір",
        "he": "בחירת ערב",
        "en": "Select evening"
      },
      "Interaktiver Chanukka-Leuchter": {
        "nl": "Interactieve chanoekia",
        "fr": "Hanoukkia interactive",
        "es": "Januquiá interactiva",
        "uk": "Інтерактивна ханукія",
        "he": "חנוכייה אינטראקטיבית",
        "en": "Interactive Chanukah lamp"
      },
      "Entzündete Lichter": {
        "nl": "Aangestoken kaarsen",
        "fr": "Lumières allumées",
        "es": "Luces encendidas",
        "uk": "Запалені свічки",
        "he": "נרות דולקים",
        "en": "Kindled lights"
      },
      "Übersicht": {
        "nl": "Overzicht",
        "fr": "Vue d’ensemble",
        "es": "Vista general",
        "uk": "Огляд",
        "he": "סקירה",
        "en": "Overview"
      },
      "Mehr": {
        "nl": "Meer",
        "fr": "Plus",
        "es": "Más",
        "uk": "Більше",
        "he": "עוד",
        "en": "More"
      },
      "Schamasch": {
        "nl": "Sjamasj",
        "fr": "Chamach",
        "es": "Shamash",
        "uk": "Шамаш",
        "he": "שמש",
        "en": "Shamash"
      },
      "Festlicht": {
        "nl": "Feestkaars",
        "fr": "Lumière de fête",
        "es": "Luz festiva",
        "uk": "Святкова свічка",
        "he": "נר חג",
        "en": "Festival light"
      },
      "entzündet": {
        "nl": "aangestoken",
        "fr": "allumée",
        "es": "encendida",
        "uk": "запалено",
        "he": "דולק",
        "en": "lit"
      },
      "als Nächstes entzünden": {
        "nl": "als volgende aansteken",
        "fr": "à allumer ensuite",
        "es": "enciende a continuación",
        "uk": "запалити наступною",
        "he": "להדליק הבא",
        "en": "light next"
      },
      "abgeschlossen": {
        "nl": "voltooid",
        "fr": "terminée",
        "es": "completada",
        "uk": "завершено",
        "he": "הושלם",
        "en": "completed"
      },
      "Musik konnte nicht gestartet werden.": {
        "nl": "De muziek kon niet worden gestart.",
        "fr": "Impossible de démarrer la musique.",
        "es": "No se pudo iniciar la música.",
        "uk": "Не вдалося запустити музику.",
        "he": "לא ניתן להפעיל מוזיקה.",
        "en": "Could not start music."
      },
      "Bitte zuerst die nächste Kerze entzünden.": {
        "nl": "Steek eerst de volgende kaars aan.",
        "fr": "Allumez d’abord la prochaine bougie.",
        "es": "Enciende primero la siguiente vela.",
        "uk": "Спочатку запаліть наступну свічку.",
        "he": "הדליקו תחילה את הנר הבא.",
        "en": "Light the next candle first."
      },
      "Drehe das Smartphone für die ungestörte Leuchteransicht.": {
        "nl": "Draai je telefoon voor een weergave met alleen de chanoekia.",
        "fr": "Tournez le téléphone pour voir uniquement la hanoukkia.",
        "es": "Gira el teléfono para ver solo la januquiá."
      },
      "Der Bildschirm bleibt bei aktiver App eingeschaltet. Android-Systemleisten werden im kompakten Leuchtermodus ausgeblendet.": {
        "nl": "Het scherm blijft aan zolang de app actief is. De Android-systeembalken zijn verborgen in de compacte lampweergave.",
        "fr": "L’écran reste allumé lorsque l’application est active. Les barres système sont masquées dans la vue compacte du chandelier.",
        "es": "La pantalla permanece encendida con la aplicación activa. Las barras del sistema se ocultan en la vista compacta de la januquiá.",
        "uk": "Екран залишається ввімкненим, доки застосунок активний. У компактному режимі ханукії системні панелі Android приховано.",
        "he": "המסך נשאר דולק כשהיישום פעיל. סרגלי Android מוסתרים בתצוגת החנוכייה הקומפקטית.",
        "en": "The screen stays awake while the app is active. Android system bars are hidden in the compact lamp view."
      }
    };

    const supported = Object.freeze(['de', 'en', 'he', 'fr', 'es', 'uk', 'nl']);
    const languages = new Set(supported);
    const tagged = {de:'de-DE', en:'en-GB', he:'he-IL', fr:'fr-FR', es:'es-ES', uk:'uk-UA', nl:'nl-NL'};
    const variants = Object.entries(catalog).filter(([key]) => key.includes('${'));
    const escapePattern = value => value.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
    const patterns = variants.map(([key, row]) => [
        new RegExp('^' + key.split(/\$\{[^}]+\}/g).map(escapePattern).join('(.*?)') + '$'), row
    ]);
    const normalizeText = value => value.trim().replace(/\s+/g, ' ');
    const exact = new Map(Object.entries(catalog).map(([key,row]) => [normalizeText(key),row]));
    const staticKeys = new Set(exact.keys());

    function canonical(language) {
        const base=String(language || '').toLowerCase().split(/[-_]/)[0];
        return base === 'iw' ? 'he' : base;
    }

    function choose(language, ...alternatives) {
        const base=canonical(language);
        const key=alternatives[0];
        const inline=alternatives[supported.indexOf(base)];
        const row=exact.get(normalizeText(key));
        if (inline !== undefined && inline !== null && inline !== '') return inline;
        if (row?.[base]) {
            const trailing=key.match(/\s+$/)?.[0] || '';
            const leading=key.match(/^\s+/)?.[0] || '';
            return leading+row[base]+trailing;
        }
        for(const [pattern,messages] of patterns){
            if (!messages[base]) continue;
            const match=key.match(pattern);
            if(match){
                let index=1;
                return messages[base].replace(/\{\}/g,()=>match[index++]);
            }
        }
        return alternatives[1] || key;
    }

    // Isolate dates, times and ordinal numbers adjacent to text in either direction.
    const isolate = value => '\u2068' + value + '\u2069';
    return {supported, languages, tagged, choose, isolate, staticKeys, canonical, normalizeText};


})();
