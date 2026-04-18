package OOP.example.Interface;

public class video82 {

  public static void main(String[] args) {
    Song song = new Song("Shape of You", "Ed Sheeran");
    Video video = new Video(123, "LaiHoangVu");

    Playable[] play = {song, video};

    for (Playable playable : play) {
      playable.play();
      playable.pause();
    }
  }

}
