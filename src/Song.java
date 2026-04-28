public class Song {

    private String title;

    private String artist;

    private float duration;

    public Song(String title , String artist , float duration){

        this.duration=duration;
        this.title=title;
        this.artist=artist;
    }

    public float getDuration() {
        return duration;
    }

    public void setDuration(float time){
        this.duration = time ;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    @Override
    public String toString(){
        return "\"" + title + "\" by " + artist + " (" + duration + " mins)";
    }
}
