package OOP.example.Generics.video125;

public class graduateStudent extends Student {
    private String thesisTitle;

    public graduateStudent(String name, String studentId, String thesisTitle) {
        super(name, studentId);
        this.thesisTitle = thesisTitle;
    }

    public String getThesisTitle() {
        return thesisTitle;
    }

    public void setThesisTitle(String thesisTitle) {
        this.thesisTitle = thesisTitle;
    }

    @Override
    public String toString() {
        return "graduateStudent{" +
                "name='" + getName() + '\'' +
                ", studentId='" + getStudentId() + '\'' +
                ", thesisTitle='" + thesisTitle + '\'' +
                '}';
    }
}
