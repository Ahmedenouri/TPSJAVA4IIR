package ma.emsi.TD1_Gestionnaire_de_telechargements_simultanes;

public class DownloadThread extends Thread {
    private final String fichier;
    private final int delai;
    private final Resultat resultat;

    public DownloadThread(String name, String fichier, int delai, Resultat resultat) {
        super(name);
        this.fichier = fichier;
        this.delai = delai;
        this.resultat = resultat;
    }

    @Override
    public void run() {
        MainTD1.simuler(fichier, delai, resultat);
    }
}