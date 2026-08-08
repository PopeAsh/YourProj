import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class SongBuilder {

    String name;
    String singer;
    String albumName;
    int lengthSeconds;

    public SongBuilder setName(String n) {
        name = n;
        return this;
    }

    public SongBuilder setSinger(String s) {
        singer = s;
        return this;
    }

    public SongBuilder setAlbumName(String a) {
        albumName = a;
        return this;
    }

    public SongBuilder setLengthSeconds(int l) {
        lengthSeconds = l;
        return this;
    }

    public Song build() {
        return new Song(name, singer, albumName, lengthSeconds);
    }
}


class Song {
    String filePath;
    String name;
    String singer;
    String albumName;
    int lengthSeconds;

    Song(String name, String singer, String albumName, int lengthSeconds) {
        this.name = name;
        this.singer = singer;
        this.albumName = albumName;
        this.lengthSeconds = lengthSeconds;
    }

    public void setFilePath(String path) {
        this.filePath = path;
    }

    @Override
    public String toString() {
        return "File: " + filePath +
               "\nName: " + name +
               "\nSinger: " + singer +
               "\nAlbum: " + albumName +
               "\nLength: " + lengthSeconds + "s";
    }
}


public class Mp3App {

    static List<Song> library = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                addSong();
            } else if (choice.equals("2")) {
                listSongs();
            } else if (choice.equals("3")) {
                searchSong();
            } else if (choice.equals("4")) {
                System.out.println("Goodbye.");
                running = false;
            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    
    static void printMenu() {
        System.out.println("\n=== MP3 Manager ===");
        System.out.println("1. Add Song");
        System.out.println("2. List Songs");
        System.out.println("3. Search Song");
        System.out.println("4. Exit");
        System.out.print("Choose: ");
    }

    
    static void addSong() {
        System.out.print("File path: ");
        String path = scanner.nextLine();

        System.out.print("Song name: ");
        String name = scanner.nextLine();

        System.out.print("Singer: ");
        String singer = scanner.nextLine();

        System.out.print("Album: ");
        String albumName = scanner.nextLine();

        System.out.print("Length (seconds): ");
        int lengthSeconds = Integer.parseInt(scanner.nextLine());

        SongBuilder builder = new SongBuilder();
        builder.name = name;
        builder.singer = singer;
        builder.albumName = albumName;
        builder.lengthSeconds = lengthSeconds;

        Song song = builder.build();
        song.setFilePath(path);

        library.add(song);

        System.out.println("Song added.");
    }

    
    static void listSongs() {
        if (library.isEmpty()) {
            System.out.println("Library empty.");
            return;
        }

        System.out.println("\n=== Songs ===");
        for (Song song : library) {
            System.out.println(song);
            System.out.println("----------------");
        }
    }

    
    static void searchSong() {
        System.out.print("Search name: ");
        String name = scanner.nextLine();

        boolean found = false;

        for (Song song : library) {
            if (song.name.equalsIgnoreCase(name)) {
                System.out.println("Found MEEP SONG:");
                System.out.println(song);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Not MEEP found.");
        }
       
class PlayingState implements PlayerState {
    public void play(MP3Player player) {
        System.out.println("Already playing.");
    }

    public void pause(MP3Player player) {
        System.out.println("Pausing playback.");
        player.setState(new PausedState());
    }

    public void stop(MP3Player player) {
        System.out.println("Stopping playback.");
        player.setState(new StoppedState());
    }
}

class PausedState implements PlayerState {
    public void play(MP3Player player) {
        System.out.println("Resuming playback.");
        player.setState(new PlayingState());
    }

    public void pause(MP3Player player) {
        System.out.println("Already paused.");
    }

    public void stop(MP3Player player) {
        System.out.println("Stopping playback.");
        player.setState(new StoppedState());
    }
}

class StoppedState implements PlayerState {
    public void play(MP3Player player) {
        System.out.println("Starting playback.");
        player.setState(new PlayingState());
    }

    public void pause(MP3Player player) {
        System.out.println("Cannot pause. Player is stopped.");
    }

    public void stop(MP3Player player) {
        System.out.println("Already stopped.");
    }
}

class MP3Player {
    private PlayerState state;

    public MP3Player() {
        state = new StoppedState();
    }

    public void setState(PlayerState state) {
        this.state = state;
    }

    public void play() {
        state.play(this);
    }

    public void pause() {
        state.pause(this);
    }

    public void stop() {
        state.stop(this);
    }
}
    }
    
}
