class Student {
    int id;
    String name;
    int mark;
    char grade;

    Student(int id, String name, int mark) {
        this.id = id;
        this.name = name;
        this.mark = mark;
        calculateGrade();
    }

    void calculateGrade() {
        if (mark >= 90)
            grade = 'A';
        else if (mark >= 75)
            grade = 'B';
        else if (mark >= 60)
            grade = 'C';
        else if (mark >= 50)
            grade = 'D';
        else
            grade = 'F';
    }

    void display() {
        System.out.println(
            "ID: " + id +
            " | Name: " + name +
            " | Mark: " + mark +
            " | Grade: " + grade
        );
    }
}

class UG extends Student {

    UG(int id, String name, int mark) {
        super(id, name, mark);
    }

    void display() {
        System.out.println(
            "Type: UG | ID: " + id +
            " | Name: " + name +
            " | Mark: " + mark +
            " | Grade: " + grade
        );
    }
}

class PG extends Student {

    PG(int id, String name, int mark) {
        super(id, name, mark);
    }

    void display() {
        System.out.println(
            "Type: PG | ID: " + id +
            " | Name: " + name +
            " | Mark: " + mark +
            " | Grade: " + grade
        );
    }
}

public class Main {

    static Student[] students = new Student[3];
    static int count = 0;

    // READ / CREATE
    static void read() {
        students[0] = new UG(1, "Arun", 85);
        students[1] = new PG(2, "Bala", 72);
        students[2] = new UG(3, "Kumar", 95);

        count = 3;
    }

    // DISPLAY
    static void display() {
        System.out.println("\n--- STUDENT DETAILS ---");

        for (int i = 0; i < count; i++) {
            students[i].display();
        }
    }

    // UPDATE
    static void update(int id, String name, int mark) {

        for (int i = 0; i < count; i++) {

            if (students[i].id == id) {

                students[i].name = name;
                students[i].mark = mark;
                students[i].calculateGrade();

                System.out.println("\nStudent Updated!");
                return;
            }
        }
    }

    // DELETE
    static void delete(int id) {

        for (int i = 0; i < count; i++) {

            if (students[i].id == id) {

                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }

                students[count - 1] = null;
                count--;

                System.out.println("\nStudent Deleted!");
                return;
            }
        }
    }

    public static void main(String[] args) {

        read();

        System.out.println("BEFORE UPDATE:");
        display();

        update(2, "Bala Kumar", 88);

        System.out.println("\nAFTER UPDATE:");
        display();

        delete(1);

        System.out.println("\nAFTER DELETE:");
        display();
    }
}
