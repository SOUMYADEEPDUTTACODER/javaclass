class UniversityMember {
    String name;
    String gender;
    public UniversityMember(String name, String gender) {
    this.name = name;
    this.gender = gender;
    }
    public void displayInfo() {
    System.out.println("Name: " + name + ", Gender: " + gender);
    }
    }
    class Student extends UniversityMember {
    String course;
    String branch;
    public Student(String name, String gender, String course, String branch) {
    super(name, gender);
    this.course = course;
    this.branch = branch;
    }
    public void displayInfo() {
    super.displayInfo();
    System.out.println("Course: " + course + ", Branch: " + branch);
    }
    }
    class Year extends Student {
    int yearID;
    int semID;
    int rollNumber;
    double SGPA;
    public Year(String name, String gender, String course, String branch, int
    yearID, int semID, int rollNumber,
    double SGPA) {
    super(name, gender, course, branch);
    this.yearID = yearID;
    this.semID = semID;
    this.rollNumber = rollNumber;
    this.SGPA = SGPA;
    }
    public void displayInfo() {
    super.displayInfo();
    System.out.println( "Year ID: " + yearID + ", Semester ID: " + semID + ", Roll Number: " + rollNumber);
    
    }
    }
    class Employee extends UniversityMember {
    int employeeId;
    public Employee(String name, String gender, int employeeId) {
    super(name, gender);
    this.employeeId = employeeId;
    }
    public void displayInfo() {
    super.displayInfo();
    System.out.println("Employee ID: " + employeeId);
    }
    }
    class Teaching extends Employee {
    private final static boolean isTeaching = true;
    private final static boolean isNonTeaching = false;
    private boolean designation = isTeaching;
    public Teaching(String name, String gender, int employeeId) {
    super(name, gender, employeeId);
    }
    public void displayInfo() {
    super.displayInfo();
    if (designation == isTeaching)
    System.out.println("Designation: Teaching");
    else
    System.out.println("Designation: Non-Teaching");
    }
    }
    class NonTeaching extends Employee {
    private final static boolean isTeaching = true;
    private final static boolean isNonTeaching = false;
    private boolean designation = isNonTeaching;
    public NonTeaching(String name, String gender, int employeeId) {
    super(name, gender, employeeId);
    }
    public void displayInfo() {
    super.displayInfo();
    if (designation == isTeaching)
    System.out.println("Designation: Teaching");
    else
    System.out.println("Designation: Non-Teaching");
    }
    }
    public class lab5e {
    public static void main(String[] args) {
    System.out.println("NAME:Soumyadeep Dutta");
    System.out.println("ROLL:2230207");

    Year student1 = new Year("Soumyadeep Dutta", "Male", "BTech", "ECS", 2, 4, 207,
    8.7);
    student1.displayInfo();
    Teaching teacher1 = new Teaching("P Sunil", "male", 203);
    teacher1.displayInfo();
    NonTeaching staff1 = new NonTeaching("NK ROUT", "MALE", 303);
    staff1.displayInfo();
    }
    }
