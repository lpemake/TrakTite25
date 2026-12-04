import java.util.*;

public class KorttiPeli {
    public static void main(String[] args) {
        KorttiPakka pakka = new KorttiPakka();
        pakka.teePakka();
        pakka.sekoita();

        // tarvitaan käyttäjän syötteen lukemiseen
        Scanner lukija = new Scanner(System.in);

        // jaetaan viisi korttia
        ArrayList<Kortti> kasi = pakka.jaa(5);
        System.out.println("KÄSI");
        for (Kortti k : kasi) {
            System.out.println(k.toString());
        }

        System.out.println("Mitkä kortit vaihdetaan");
        // käyttäjä antaa vaihdettavien korttien järjestysnumerot välilyönneillä erotettuna
        String strVaihdettavat = lukija.nextLine();
        String[] vaihdettavat = strVaihdettavat.split(" ");
        // muutetaan numeroiksi (tässä voisi käyttää myös streameja)
        int[] vaihd = new int[vaihdettavat.length];
        for (int index = 0; index < vaihd.length; index++) {
            // käyttäjän numerot välillä 1...5. Muutetaan 0...4
            vaihd[i] = Integer.parseInt(vaihdettavat[i]) - 1;
        }

        // nyt meillä on lista vaihdettavien korttien järjestysnumeroista
        // Käydään vaihd-taulukko lopusta päin läpi

        for (int j = vaihd.length-1; j >= 0; j--) {
            // poista kasi-taulukosta vaih[i]
        }

        // pyydetään uusia kortteja sen verran mitä poistettiin

        // lisätään uudet kortit käteen (kasi-listaan)

    }
}
