class Main2 
{
    public static void main(String[] args) 
    {
        FourthYear student = new FourthYear(); student.display();
        student.displayBranch(); student.displayGender();
        student.displayYear4Variable();
    }
}
class FirstYear 
{
    int rollNumber;
    String name;
    public FirstYear() 
    {
        rollNumber = 2230210; name = "Subhadeep";
    }
    void display() 
    {
        System.out.println("Roll is " + rollNumber); System.out.println("Name is " + name);
    }
}
class FirstSem extends FirstYear 
{ 
    String branch;
    public FirstSem() 
    { 
        super();
        branch = "ECSC";
    }
    void displayBranch()
    {
        System.out.println("Branch is " + branch);
    }
}
class Student extends FirstSem 
{ 
    String gender;
    public Student() 
    { 
        super();
        gender = "male";
    }
    void displayGender() 
    {
        System.out.println("Gender is " + gender);
    }
}
class SecondYear extends Student 
{ 
    int year2Variable;
    public SecondYear() 
    { 
        super();
        year2Variable = 0;
    }
    void displayYear2Variable() 
    {
        System.out.println("Year 2 variable is " + year2Variable);
    }
}
class ThirdYear extends Student 
{ 
    String year3Variable;
    public ThirdYear() 
    { 
        super();
        year3Variable = "";
    }
    
    void displayYear3Variable() 
    {
        System.out.println("Year 3 variable is " + year3Variable);
    }
}
class FourthYear extends Student 
{
    double year4Variable;
    public FourthYear() 
    { 
        super();
        year4Variable = 0.0;
    }
    void displayYear4Variable() 
    {
        System.out.println("Year 4 variable is " + year4Variable);
    }
}
