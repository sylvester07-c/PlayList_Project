import java.util.ArrayList;

public class Album {

    private String name;
    private String artist;
    private ArrayList<Song> songs;

    public Album(String name, String artist){
        this.name = name;
        this.artist = artist;
        this.songs = new ArrayList<>();
    }

    public boolean addSong(String title, double duration) {
        Song song = new Song(title, duration);
        if(songs.add(song)){
            System.out.println("Song with title: " + song.getTitle() + " has been successfully added.");
            return true;
        }
        return false;
    }

}
