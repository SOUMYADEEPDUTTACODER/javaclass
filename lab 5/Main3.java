class UniversityMember 
{ 
    String name;
    String gender;
    public class Main3 
    {
        public static void main(String[] args) 
        { 
            System.out.println("Name : Subhadeep Paul "+" Roll : 2230209");
        Year student1=new Year ("SUBHADEEP PAUL","Male","BTech","ECSC",2 ,3 ,8.5f); student1.displayInfo();
        
        }
        }
    
    public UniversityMember(String name, String gender) 
    {
         this.name = name;
    this.gender = gender;
    }
    
    
    public void displayInfo() { System.out.println("Name: " + name); System.out.println("Gender: " + gender);
    }
    }
    
    
    class Student extends UniversityMember 
    { 
        String course;
    
    String branch;
    
    
    public Student(String name, String gender, String course, String branch) 
    {
         super(name, gender);
    this.course = course; this.branch = branch;
    }
    
    
    public void displayInfo() 
    {
         super.displayInfo(); 
         System.out.println("Course: " + course); 
         System.out.println("Branch: " + branch);
    }
    }
    class Year extends Student 
    {
         int yearID;
    int semID; float SGPA;
    
    
    public Year(String name, String gender, String course, String branch, int yearID,int semID,float SGPA) 
    {
    
    super(name,gender,course,branch);
    
    this.yearID=yearID; this.semID=semID; this.SGPA=SGPA;
    
    }
    
    
    public void displayInfo() 
    {
         super.displayInfo();
    
    System.out.println("Year ID: "+yearID); System.out.println("Semester ID: "+semID); System.out.printf("SGPA: %.2f\n", SGPA);
    
    }
    }
    public class Main3 
    {
        public static void main(String[] args) 
        { 
            System.out.println("Name : Subhadeep Paul "+" Roll : 2230209");
        Year student1=new Year ("SUBHADEEP PAUL","Male","BTech","ECSC",2 ,3 ,8.5f); student1.displayInfo();
        
        }
        }
    
    
