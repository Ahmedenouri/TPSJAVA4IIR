package ma.emsi.GestionFichier;

import java.io.*;

public class GestionFichier {

    public static void main(String[] args) {

        // 1. Créer et écrire dans le fichier
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("message.txt")
        )) {

            writer.write("Bonjour EMSI");
            writer.newLine();
            writer.write("Je suis Ahmed");
            writer.newLine();

            writer.write("Programmation Java");
            writer.newLine();

            writer.write("Chapitre I/O");

        } catch (IOException e) {
            e.printStackTrace();
        }

        // 2. Lire le fichier ligne par ligne
        int compteur = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader("message.txt"))) {

            String ligne;

            while ((ligne = reader.readLine()) != null) {

                compteur++;

                System.out.println(compteur + " : " + ligne);
            }

            // 3. Afficher le nombre total de lignes
            System.out.println();
            System.out.println("Nombre de lignes : " + compteur);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
