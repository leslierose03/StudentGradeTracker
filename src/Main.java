import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("alice ", 101, 95.5);
        s1.displayGrade();
        Student s2 = new Student("leslie ", 103, 75);
        s2.displayGrade();
        Student s3 = new Student("rose ", 105, 45.5);
        s3.displayGrade();
        Student s4 = new Student("stella ", 102, 52);
        s4.displayGrade();

    }
}