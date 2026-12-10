import java.util.*;
import java.nio.file.Paths;

public class ReadSongs {
    public static void main(String[] args) {

        record Song(String title, String artist, String genre,
            int streams, int duration) {};

        ArrayList<Song> songs = new ArrayList<>();

        try {
            Scanner file = new Scanner(Paths.get("songs.txt"));

            while (file.hasNextLine()) {
                String line = file.nextLine();

                String[] pieces = line.split(";");
                String title = pieces[0];
                String artist = pieces[1];
                String genre = pieces[2];
                int streams = Integer.parseInt(pieces[3]);
                int duration = Integer.parseInt(pieces[4]);

                // tee olio ja lisää se listaan
                Song song = new Song(title, artist, genre, streams, duration);
                songs.add(song);
            }

            // järjestämisoperaatiot

            // Järjestä lista kuuntelukertojen mukaan, suosituin ensin.
            Collections.sort(songs, (s1, s2) -> -s1.streams() + s2.streams());

            // Järjestä lista kappaleen nimen mukaan.
            Collections.sort(songs, (s1, s2) -> s1.title().compareTo(s2.title()));

            // Järjestä lista ensin genren ja sitten kuuntelukertojen mukaan.
            Collections.sort(songs, (s1, s2) -> {
                int res = s1.genre().compareTo(s2.genre());
                if (res == 0)
                    res = s2.streams() - s1.streams();
                return res;
            });

            for (Song song : songs) {
                System.out.println(song);
            }

            // Laske kunkin genren kuuntelukerrat yhteensä
            // Käydään songs-lista läpi ja tehdää hajautustaulu
            HashMap<String, Long> streamsByGenre = new HashMap<>();

            for (Song song : songs) {
                // onko genre jo hajautustaulussa?
                if (!streamsByGenre.containsKey(song.genre())) {
                    // ei ole. lisätään se
                    streamsByGenre.put(song.genre(), (long)song.streams());
                } else {
                    // tähän mennessä kertyneet kuuntelukerrat
                    long sum = streamsByGenre.get(song.genre());
                    // lisätään nykyisen laulun kuuntelukerrat
                    sum += song.streams();
                    // viedään hajautustauluun
                    streamsByGenre.put(song.genre(), sum);
                }
            }

            System.out.println("streamsByGenre -----------------------------");

            // käydään hajautustaulu läpi
            for (HashMap.Entry<String, Long> pair : streamsByGenre.entrySet()) {
                String key = pair.getKey();
                long value = pair.getValue();
                System.out.println(key + ": " + value);
            }

        } catch (Exception e) {
            System.out.println("virhe");
        }

    }
}