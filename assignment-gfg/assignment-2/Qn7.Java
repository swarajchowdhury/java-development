import java.util.*;

class Student {
    int id;
    String name;
    int[] marks = new int[5];

    Student(int id, String name, int[] marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    int total() {
        int s = 0;
        for (int m : marks) s += m;
        return s;
    }

    double average() {
        return total() / 5.0;
    }

    int highest() {
        int h = marks[0];
        for (int m : marks) if (m > h) h = m;
        return h;
    }

    int lowest() {
        int l = marks[0];
        for (int m : marks) if (m < l) l = m;
        return l;
    }

    String grade() {
        double avg = average();
        if (avg >= 90) return "A";
        else if (avg >= 75) return "B";
        else if (avg >= 60) return "C";
        else return "D";
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + Arrays.toString(marks));
        System.out.println("Total: " + total());
        System.out.printf("Average: %.2f\n", average());
        System.out.printf("Percentage: %.2f%%\n", average());
        System.out.println("Grade: " + grade());
    }
}

public class StudentSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            String name = sc.next();
            int[] marks = new int[5];
            for (int j = 0; j < 5; j++) marks[j] = sc.nextInt();
            students[i] = new Student(id, name, marks);
        }
        int searchId = sc.nextInt();
        for (Student s : students) {
            if (s.id == searchId) {
                System.out.println("Student Found");
                s.display();
            }
        }
    }
}
