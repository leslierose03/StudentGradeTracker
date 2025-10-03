import javax.print.DocFlavor;

public class Student {
    private  String name;
    private  int rollNo;
    private  double marks;

    public Student(String name, int rollNo, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public  String calculateGrade() {
        if (marks >= 90) {
            return "A";
        } else if (marks >= 75 && marks <= 89.99) {
            return "B";
        } else if (marks >= 60 && marks <= 74.99) {
            return "C";
        } else if (marks >= 50 && marks <= 59.99) {
            return "D";
        } else if (marks <= 50) {
            return "F";
        } else {
            return "Does not exist";
        }
    }

    public  void displayGrade() {
        System.out.println("Nom de l'etudiant : " + name);
        System.out.println("Numero matricule : " + rollNo);
        System.out.println("Notes : " + marks);
        System.out.println("Note : " + calculateGrade());
        System.out.println("-------------------------------------");


    }
}

