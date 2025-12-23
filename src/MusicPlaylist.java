import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Scanner;

public class MusicPlaylist {       // <- Class starts here
    LinkedList<Song> playlist = new LinkedList<>();
    ListIterator<Song> iterator = playlist.listIterator();

    // Add a song
    public void addSong(Song song) {
        playlist.add(song);
        iterator = playlist.listIterator();
        System.out.println("Song added!");
    }

    // Play next song
    public void playNext() {
        if(iterator.hasNext()) {
            System.out.println("Playing: " + iterator.next());
        } else {
            System.out.println("End of playlist.");
        }
    }

    // Play previous song
    public void playPrevious() {
        if(iterator.hasPrevious()) {
            System.out.println("Playing: " + iterator.previous());
        } else {
            System.out.println("Start of playlist.");
        }
    }

    // Remove a song by title
    public void removeSong(String title) {
        for(Song s : playlist) {
            if(s.getTitle().equalsIgnoreCase(title)) {
                playlist.remove(s);
                iterator = playlist.listIterator();
                System.out.println("Song removed!");
                return;
            }
        }
        System.out.println("Song not found.");
    }

    // Display the full playlist
    public void showPlaylist() {
        if(playlist.isEmpty()) {
            System.out.println("Playlist is empty.");
            return;
        }
        System.out.println("Playlist:");
        for(Song s : playlist) {
            System.out.println(s);
        }
    }

    // Main method
    public static void main(String[] args) {
        MusicPlaylist mp = new MusicPlaylist();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Music Playlist ---");
            System.out.println("1. Add Song");
            System.out.println("2. Play Next Song");
            System.out.println("3. Play Previous Song");
            System.out.println("4. Remove Song");
            System.out.println("5. Show Playlist");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch(choice) {
                case 1:
                    System.out.print("Enter song title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter artist: ");
                    String artist = sc.nextLine();
                    mp.addSong(new Song(title, artist));
                    break;
                case 2:
                    mp.playNext();
                    break;
                case 3:
                    mp.playPrevious();
                    break;
                case 4:
                    System.out.print("Enter title to remove: ");
                    String removeTitle = sc.nextLine();
                    mp.removeSong(removeTitle);
                    break;
                case 5:
                    mp.showPlaylist();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while(choice != 6);

        sc.close();
    }
}  // <- Class ends here
