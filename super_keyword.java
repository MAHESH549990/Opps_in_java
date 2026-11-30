
class super_keyword {

    public static void main(String[] args) {
        Staff s1 = new Staff();
        s1.display();
    }
}

class Teacher {

    int t_id = 101;
    String t_name = "Viashali";
}

class Staff extends Teacher {

    String[] staff_subjects = {"Ml", "Dl", "Python"};

    void display() {
        for (int i = 0; i < staff_subjects.length; i++) {
            System.out.println(staff_subjects[i]);
        }
        System.out.println(super.t_id + super.t_name);
    }
}
