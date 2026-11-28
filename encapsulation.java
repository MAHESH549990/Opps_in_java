
class encapsulation {

    public static void main(String args[]) {
        Student s1 = new Student();
        s1.name = "Mahesh Bhatt";
        s1.setRollNo(2492565);
        System.out.print(s1.name + "   " + s1.getRollNo());
    }
}

class Student {

    public String name;
    private int roll_no;

    void setRollNo(int newRollNumber) {
        this.roll_no = newRollNumber;
    }

    int getRollNo() {
        return roll_no;
    }
}
