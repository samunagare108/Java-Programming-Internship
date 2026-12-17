public class StudentUser extends User {

    private String department;

    public StudentUser(int userId, String name, String department) {
        super(userId, name);
        this.department = department;
    }

    @Override
    public void displayUser() {
        super.displayUser();
        System.out.println("Department: " + department);
    }
}