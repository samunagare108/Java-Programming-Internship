
class Student {

    int rollNo;
    String name;
    String department;
    double marks;

    void displayInfo() {
        System.out.println("Student Information");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.rollNo = 101;
        s1.name = "Samruddhi";
        s1.department = "Computer Engineering";
        s1.marks = 85.5;

        s1.displayInfo();
    }
}
