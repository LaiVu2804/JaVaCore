package OOP.example.Interface;

public class Video implements Playable {

  String title;
  int duration;

  public Video(int duration, String title) {
    this.duration = duration;
    this.title = title;
  }

  @Override
  public void play() {
    System.out.println("Playing video: " + title + " || min: " + this.duration);
  }

  @Override
  public void pause() {
    System.out.println("Pausing video: " + this.title);
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public int getDuration() {
    return duration;
  }

  public void setDuration(int duration) {
    this.duration = duration;
  }
}
