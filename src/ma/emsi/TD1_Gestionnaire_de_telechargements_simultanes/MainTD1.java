package ma.emsi.TD1_Gestionnaire_de_telechargements_simultanes;

public class MainTD1 {

    static void simuler(String fichier, int delai, Resultat r) {
        Thread courant = Thread.currentThread();
        System.out.println("[" + courant.getName() + " | id=" + courant.threadId() + "] Démarrage de " + fichier);

        for (int pct = 0; pct <= 100; pct += 10) {
            if (courant.isInterrupted()) {
                r.marquerInterrompu();
                System.out.println(courant.getName() + " " + fichier + " : interrompu à " + pct + "%");
                return;
            }

            System.out.println(courant.getName() + " " + fichier + " : " + pct + "%");

            if (pct == 100) {
                r.marquerReussi();
                System.out.println(courant.getName() + " " + fichier + " : terminé (100%)");
                return;
            }

            try {
                Thread.sleep(delai);
            } catch (InterruptedException e) {
                courant.interrupt(); // Restaurer le statut d'interruption
                r.marquerInterrompu();
                System.out.println(courant.getName() + " " + fichier + " : interrompu pendant sleep()");
                return;
            }
        }
    }

    public static void main(String[] args) {
        Resultat resPdf = new Resultat();
        Resultat resVideo = new Resultat();
        Resultat resZip = new Resultat();

        Thread pdf = new DownloadThread("PDF", "document.pdf", 80, resPdf);
        Thread video = new Thread(new DownloadTask("video.mp4", 220, resVideo), "VIDEO");
        Thread zip = new Thread(() -> simuler("archive.zip", 130, resZip), "ZIP");

        System.out.println("Avant start() -> VIDEO state=" + video.getState() + ", isAlive=" + video.isAlive());

        Thread surveillant = new Thread(() -> {
            try {
                while (true) {
                    System.out.println("[DAEMON] Surveillance des téléchargements en cours...");
                    Thread.sleep(150);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "SURVEILLANT");
        surveillant.setDaemon(true);
        surveillant.start();

        pdf.start();
        video.start();
        zip.start();

        System.out.println("Après start() -> VIDEO state=" + video.getState() + ", isAlive=" + video.isAlive());

        try {
            Thread.sleep(100);
            System.out.println("Pendant exécution -> VIDEO state=" + video.getState() + ", isAlive=" + video.isAlive());

            Thread.sleep(250);
            System.out.println(">> Demande d'interruption de VIDEO");
            video.interrupt();

            pdf.join();
            video.join();
            zip.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Après join() -> VIDEO state=" + video.getState() + ", isAlive=" + video.isAlive());
        System.out.println("VIDEO isInterrupted() après terminaison : " + video.isInterrupted());

        Thread.currentThread().interrupt();
        System.out.println("Thread.interrupted() (1er appel) : " + Thread.interrupted());
        System.out.println("Thread.interrupted() (2e appel, remis à false) : " + Thread.interrupted());

        System.out.println("Bilan : PDF " + resPdf.etatBilan()
                + ", VIDEO " + resVideo.etatBilan()
                + ", ZIP " + resZip.etatBilan());
    }
}