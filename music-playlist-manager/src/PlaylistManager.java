import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class PlaylistManager {

    private ArrayList<Song> playlist = new ArrayList<>();

    // Add a song to the playlist

    public void addsong(Song song){
        playlist.add(song);
        System.out.println(song.getTitle() + " added to the playlist ");
    }

    // Remove a song from playlist by index

    public void removesong(int index){
        if(isValidIndex(index)) {
            System.out.println(playlist.get(index).getTitle() + " removed from the playlist ");
            playlist.remove(index);
        }
        else {
            System.out.println(" Invalid Index ");
        }
    }

    // Search song by title

    public Song getSong(String title){
        for (Song song : playlist){
            if (song.getTitle().equalsIgnoreCase(title)){
                return song;
            }
        }
        System.out.println("Song not found");
        return null;
    }

    // Get song by index - 0(1) with ArrayList
    public Song getSong(int index){
        if(isValidIndex(index)){
            return playlist.get(index);
        }
        System.out.println(" invalid index");
        return null;
    }

    // Shuffle and return songs
    public ArrayList<Song> shuffle (){
        ArrayList<Song> shuffled = new ArrayList<>(playlist);
        Collections.shuffle(shuffled);
        System.out.println(" Playlist Shuffled ");
        return shuffled;
    }

    // Display all songs
    public void display (){
        if (playlist.isEmpty()){
            System.out.println(" Playlist is Empty ");
            return;
        }
        System.out.println("\n----- Playlist -----");
        for(int i = 0 ; i<playlist.size() ; i++){
            System.out.println( i + ". " + playlist.get(i));
        }
    }



    // helper to validate Index

    public boolean isValidIndex(int index){
        return index >=0 && index < playlist.size();
    }



}
