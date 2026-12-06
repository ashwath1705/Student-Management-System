public class Student {
    private final int id;
    private final String name;
    private final String email;
    private final String department;
    private final double marks;

    public Student(int id, String name, String email,
                   String department, double marks) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    public double getMarks() { return marks; }

    public void display() {
        System.out.printf("%-6d %-22s %-28s %-16s %7.2f%n",
                id, name, email, department, marks);
    }
}
