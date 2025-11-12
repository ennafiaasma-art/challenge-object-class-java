public class Student {
    String nom;
    int age;
    String grade;

    Student(String nom, int age, String grade) {
        this.nom = nom;
        this.age = age;
        this.grade = grade;
    }

    void displayInfo() {
        System.out.println("nom " + nom);
        System.out.println("age " + age);
        System.out.println("grade " + grade);
    }
}


