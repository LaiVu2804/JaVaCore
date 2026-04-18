package OOP.example.lab06;

public class video85 {

  public static void main(String[] args) {
    Engineer engineer = new Engineer("LaiHoangVu", 22, "BaoTram");
    Manager mng = new Manager("BaoTram", 21, 2000);

    Person[] listperson = {engineer, mng}; //upcasting

    for (Person person : listperson) {
      person.introduce();
      person.work();

      if (person instanceof Trainable) { //downcasting
        Trainable test = (Trainable) person;
        test.attendTraining("Madueke");
        test.feedback();
      }
      System.out.println();
    }
  }

}
