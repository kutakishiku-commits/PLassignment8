import java.util.Scanner;

public class Task07 {
    static class Student {
        String name;
        int mathScore;
        int physicsScore;
        int chemistryScore;

        public Student(String name, int mathScore, int physicsScore, int chemistryScore) {
            this.name = name;
            this.mathScore = mathScore;
            this.physicsScore = physicsScore;
            this.chemistryScore = chemistryScore;
        }

        public double average() {
            return (mathScore + physicsScore + chemistryScore) / 3.0;
        }

        public boolean hasPassed() {
            return mathScore >= 50 && physicsScore >= 50 && chemistryScore >= 50;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            students[i] = new Student(sc.next(), sc.nextInt(), sc.nextInt(), sc.nextInt());
        }

        for (Student s : students) {
            if (s.hasPassed()) {
                System.out.printf("%s %.1f%n", s.name, s.average());
            }
        }
        sc.close();
    }
}