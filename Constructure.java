
class Constructure {

    public static void main(String[] args) {
        Student s1 = new Student(21);
        System.out.print(s1.age);
        Student s2 = new Student(s1);
        System.out.print(s2.age);
    }
}

class Student {

    int age;

    Student(int newAge) {
        age = newAge;
    }

    Student(Student s) {
        age = s.age;
    }
}
