import java.util.*;
import java.nio.file.*;

public class ReadSongsStream {
    public static void main(String[] args) {
        record Song(String title, String artist, String genre,
            int streams, int duration) {};

        ArrayList<Song> songs = new ArrayList<>();

        try {
            // malli: LueKunnatStream.java
            // luetaan data suoraan oliotaulukkoon streameilla
            Files.lines(Paths.get("songs.txt"))
                .map(rivi -> rivi.split(";"))
                .map(p -> new Song(p[0], p[1], p[2],
                    Integer.parseInt(p[3]), Integer.parseInt(p[4])))
                .forEach(song -> songs.add(song));

            // Järjestä lista kappaleen nimen mukaan.
            songs.stream()
                .sorted((s1, s2) -> s1.title().compareTo(s2.title()))
                .forEach(s -> System.out.println(s));

            System.out.println("Genret -------------------------");
            // tulosta genret aakkosjärjestyksessä
            songs.stream()
                .map(song -> song.genre())
                .distinct()
                .sorted()
                .forEach(g -> System.out.println(g));

            // halutaan luokitella laulut genreihin
            HashMap<String, ArrayList<Song>> songsByGenre = new HashMap<>();
            // läydään songs-lista läpi
            for (Song s : songs) {
                if (!songsByGenre.containsKey(s.genre())) {
                    // ei löytynyt. lisätään uusi genre
                    songsByGenre.put(s.genre(), new ArrayList<>());
                }
                // ArrayList<Song> genresSong = songsByGenre.get(s.genre());
                // genresSong.add(s);
                songsByGenre.get(s.genre()).add(s);
            }

            System.out.println("laulut kuuntelukertojen mukaisessa järjestyksessä genreittäit");
            // tulosta laulut kuuntelukertojen mukaisessa järjestyksessä genreittäit
            // käydään hajautustaulu läpi
            for (HashMap.Entry<String, ArrayList<Song>> pair : songsByGenre.entrySet()) {
                String key = pair.getKey();
                ArrayList<Song> value = pair.getValue();
                System.out.println(key + "-----------------");
                // käydään genren laulut läpi
                value.stream()
                    .sorted((s1, s2) -> s2.streams() - s1.streams())
                    .forEach(s -> System.out.println(s));
                System.out.println();
            }            

        } catch (Exception e) {
            System.out.println("virhe");
        }
    }
}
