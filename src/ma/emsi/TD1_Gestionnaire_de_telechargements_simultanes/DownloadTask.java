package ma.emsi.TD1_Gestionnaire_de_telechargements_simultanes;

public class DownloadTask implements Runnable {
    private final String fichier;
    private final int delai;
    private final Resultat resultat;

    public DownloadTask(String fichier, int delai, Resultat resultat) {
        this.fichier = fichier;
        this.delai = delai;
        this.resultat = resultat;
    }

    @Override
    public void run() {
        MainTD1.simuler(fichier, delai, resultat);
    }
}