package ma.emsi.TD1_Gestionnaire_de_telechargements_simultanes;

public class Resultat {
    private boolean reussi = false;
    private boolean interrompu = false;

    public synchronized void marquerReussi() {
        if (!interrompu) {
            reussi = true;
        }
    }

    public synchronized void marquerInterrompu() {
        interrompu = true;
        reussi = false;
    }

    public synchronized boolean estReussi() {
        return reussi;
    }

    public synchronized boolean estInterrompu() {
        return interrompu;
    }

    public synchronized String etatBilan() {
        if (interrompu) return "interrompu";
        if (reussi) return "réussi";
        return "incomplet";
    }
}