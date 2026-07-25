mport javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.util.List;

import java.util.Collections;
import java.util.Comparator;



      public class MP3File {
    private String path;
    private mp3data data;

    public MP3File(String path, mp3data metadata) {
        this.path = path;
        this.metadata = metadata;
    }

    public String getPath() { return path; }
    public  mp3data getMetadata() { return metadata; }

   public class mp3data {
    private String title;
    private String artist;
    private String album;
    private int duration;

    public mp3data(String title, String artist, String album, int duration) {
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.duration = duration;
    }

    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getAlbum() { return album; }
    public int getDuration() { return duration; }
}
    public class MP3Manager {
    private SortStrategy strategy;

    public void setSortStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public void sortFiles(List<MP3File> files) {
        if (strategy != null) {
            strategy.sort(files);
        }
    }
}
public class SortByArtist implements SortStrategy {
    public void sort(List<MP3File> files) {
        Collections.sort(files, Comparator.comparing(f -> f.getdata().getArtist()));
    }
}
