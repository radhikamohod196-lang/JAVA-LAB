class Student {

    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student("Radhika", 19);
        Student s2 = new Student("Vaishnavi", 20);
        Student s3 = new Student("Mahitha", 19);

        s1.display();
        s2.display();
        s3.display();
    }
}