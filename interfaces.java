
class interfaces {

    public static void main(String[] args) {
        Child d1 = new Child();
        d1.cooking();
        d1.job();
    }
}

interface Mother {

    public void cooking();
}

interface Father {

    public void job();
}

class Child implements Mother, Father {

    public void cooking() {
        System.out.print("Child can prepare food");
    }

    public void job() {
        System.out.print("Child can do job");
    }
}
