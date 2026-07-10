package OOP.example.lab06;

public class Manager extends Person implements Trainable {

  private int teamSize;

    public Manager(String name, int age, int teamSize) {
        super(name, age);
        this.teamSize = teamSize;
    }

    public int getTeamSize() {
    return teamSize;
  }

  public void setTeamSize(int teamSize) {
    this.teamSize = teamSize;
  }


  @Override
  void work() {
    System.out.println(
        "Manager " + super.getName() + " is managing a team of " + this.teamSize + " people.");
  }

  @Override
  public void attendTraining(String topic) {
    System.out.println(
        "Manager " + super.getName() + " is attending management training on " + topic);
  }
}
