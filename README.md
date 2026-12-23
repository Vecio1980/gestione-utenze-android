# Gestione Utenze Appartamenti — versione 1.0 (progetto Android)

Aprire la cartella con **Android Studio** (JDK 17, Android SDK 35), attendere la sincronizzazione Gradle e scegliere **Build > Build APK(s)**. APK debug: `app/build/outputs/apk/debug/app-debug.apk`.

Funziona offline in una WebView Android. I dati sono salvati localmente con localStorage. Include appartamenti rinominabili, inquilini, letture delle quattro utenze, tariffe e Applica a tutti, import TXT (prime 8 righe non vuote), foto, cambio stagione manuale, calcolo dei giorni, riepilogo e stampa PDF Android, backup JSON.

**Limiti della v1:** non è stato compilato né testato su un dispositivo in questo ambiente. L'archivio WebView ha limiti di spazio: ridurre le foto e creare backup JSON regolari. Non è presente sincronizzazione fra dispositivi. La ripartizione di periodi con cambi tariffa o cambio inquilino richiede letture di chiusura distinte; non viene interpolata automaticamente. Il cambio stagione è registrato come indicatore e le letture devono essere registrate separatamente. Il PDF usa la funzione Stampa/Salva come PDF di Android. Verificare le unità di misura dei file TXT del proprio contatore, soprattutto i separatori numerici.

Il progetto è modificabile in futuro. Conservare questa cartella e i backup dei dati.
