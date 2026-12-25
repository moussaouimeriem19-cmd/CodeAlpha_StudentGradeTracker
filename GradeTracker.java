import java.util.ArrayList;

public class GradeTracker {
    private ArrayList<Student> students;

    public GradeTracker() {
        this.students = new ArrayList<>();
    }

    public void addStudent(String name, double grade) {
        students.add(new Student(name, grade));
    }

    public boolean isEmpty() {
        return students.isEmpty();
    }

    public double calculateAverage() {
        if (students.isEmpty()) return 0;
        double sum = 0;
        for (Student s : students) {
            sum += s.getGrade();
        }
        return sum / students.size();
    }

    public Student getHighest() {
        if (students.isEmpty()) return null;
        Student highest = students.get(0);
        for (Student s : students) {
            if (s.getGrade() > highest.getGrade()) {
                highest = s;
            }
        }
        return highest;
    }

    public Student getLowest() {
        if (students.isEmpty()) return null;
        Student lowest = students.get(0);
        for (Student s : students) {
            if (s.getGrade() < lowest.getGrade()) {
                lowest = s;
            }
        }
        return lowest;
    }

    public void displaySummaryReport() {
        if (students.isEmpty()) {
            System.out.println("\nNo students recorded yet.");
            return;
        }

        System.out.println("\n========== SUMMARY REPORT ==========");
        System.out.printf("%-20s %s%n", "Student Name", "Grade");
        System.out.println("------------------------------------");
        for (Student s : students) {
            System.out.printf("%-20s %.2f%n", s.getName(), s.getGrade());
        }
        System.out.println("------------------------------------");
        System.out.printf("Total Students : %d%n", students.size());
        System.out.printf("Average Grade  : %.2f%n", calculateAverage());

        Student highest = getHighest();
        Student lowest = getLowest();
        System.out.printf("Highest Grade  : %.2f (%s)%n", highest.getGrade(), highest.getName());
        System.out.printf("Lowest Grade   : %.2f (%s)%n", lowest.getGrade(), lowest.getName());
        System.out.println("====================================");
    }
}