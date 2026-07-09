public class Student {
    String name;
    String uin;
    int marks;

    public Student(String name, String uin, int marks) {
        this.name = name;
        this.uin = uin;
        this.marks = marks;
    }

    public void display() {
        System.out.println("-----------------------");
        System.out.println("Name: " + name);
        System.out.println("UIN: " + uin);
        System.out.println("Marks: " + marks);
        System.out.println("-----------------------");
    }

}
