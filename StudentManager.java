import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public double getAverageGrade() {

        if(students.isEmpty())
            return 0;

        double sum = 0;

        for(Student s : students) {
            sum += s.getGrade();
        }

        return sum / students.size();
    }

    public double getHighestGrade() {

        double highest = students.get(0).getGrade();

        for(Student s : students) {
            if(s.getGrade() > highest)
                highest = s.getGrade();
        }

        return highest;
    }

    public double getLowestGrade() {

        double lowest = students.get(0).getGrade();

        for(Student s : students) {
            if(s.getGrade() < lowest)
                lowest = s.getGrade();
        }

        return lowest;
    }
}