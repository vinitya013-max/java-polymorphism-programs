class Student {
    Student() {
        System.out.println("Default constructor");
    }
    Student(String name) {
        System.out.println("vinit:" + name);
    }
    public static void main(String[] args) {
        new Student();
        new Student("name");
    }
}