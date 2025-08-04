import java.util.*;
class Student {
    // Declare two member variables: name and roll
    String name;
    int roll;
  
    // Define a no-argument constructor to initialize the variables
    Student() {
      name = "Unknown";
      roll = 0;
    }
  
    // Define a member method info() to print the name and roll number
    void info() {
      System.out.println("Name: " + name);
      System.out.println("Roll: " + roll);
    }
  }
  
  // Define a child class called FirstSem that extends Student
  class FirstSem extends Student {
    // Declare a member variable SGPA
    double SGPA;
  
    // Define a no-argument constructor to initialize the SGPA
    FirstSem() {
      SGPA = 8.5;
    }
  
    // Override the info() method to print the name, roll number and SGPA
    @Override
    void info() {
      super.info(); // Call the parent class method
      System.out.println("SGPA: " + SGPA);
    }
  }
  
  // Define a child class called SecondSem that extends Student
  class SecondSem extends Student {
    // Declare a member variable SGPA
    double SGPA;
  
    // Define a no-argument constructor to initialize the SGPA
    SecondSem() {
      SGPA = 9.0;
    }
  
    // Override the info() method to print the name, roll number and SGPA
    @Override
    void info() {
      super.info(); // Call the parent class method
      System.out.println("SGPA: " + SGPA);
    }
  }
  
  // Define a child class called ThirdSem that extends Student
  class ThirdSem extends Student {
    // Declare a member variable SGPA
    double SGPA;
  
    // Define a no-argument constructor to initialize the SGPA
    ThirdSem() {
      SGPA = 9.5;
    }
  
    
    
    void info() {
      super.info(); // Call the parent class method
      System.out.println("SGPA: " + SGPA);
    }
  }

public class lab7c {
    public static void main(String[] args) {
        FirstSem fs = new FirstSem();
        fs.name = "SUBHO";
        fs.roll = 209;
        fs.info();
    
        SecondSem ss = new SecondSem();
        ss.name = "SUBHA";
        ss.roll = 210;
        ss.info();
    
        ThirdSem ts = new ThirdSem();
        ts.name = "SAHIL";
        ts.roll = 189;
        ts.info();
        System.out.println("NAME:Soumyadeep Dutta");
        System.out.println("ROLL:2230207");
      }
    
}
