
class static_method {

    public static void main(String[] args) {
        Student s1 = new Student(65, "Mahesh Bhatt");
        Student s2 = new Student(75, "Neeraj Joshi");

        System.out.println("Name of studnet: " + s1.name + " ID: " + s1.id + " College name: " + s1.College_name);
        System.out.println("Name of studnet: " + s2.name + " ID: " + s2.id + " College name: " + s2.College_name);

        calculater.add(12, 34);
        calculater2.add(90, 12);
    }
}

class Student {

    int id;
    String name;
    static String College_name = "GEHU Haldwani";

    Student(int stu_id, String stu_name) {
        id = stu_id;
        name = stu_name;
    }
}

class calculater {

    void add(int a, int b) {
        System.out.println(a + b);
    }
}

class calculater2 {

    static void add(int a, int b) {
        System.out.println(a + b);
    }
}
