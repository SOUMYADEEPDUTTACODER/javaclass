import java.util.*;
public class Triangle {

    // Member data to store the sides of the triangle
    private double a, b, c;
  
    // Constructor to accept the sides of the triangle
    public Triangle(double a, double b, double c) {
      this.a = a;
      this.b = b;
      this.c = c;
    }
  
    // Member method to display the sides of the triangle
    public void displaySides() {
      System.out.println("The sides of the triangle are: " + a + ", " + b + ", and " + c);
    }
  
    // Member method to find whether the triangle is equilateral, isosceles, or right angled
    public void findType() {
      // Check if the triangle is valid
      if (a + b > c && b + c > a && c + a > b) {
        // Check if the triangle is equilateral
        if (a == b && b == c) {
          System.out.println("The triangle is equilateral.");
        }
        // Check if the triangle is isosceles
        else if (a == b || b == c || c == a) {
          System.out.println("The triangle is isosceles.");
        }
        // Check if the triangle is right angled
        else if (a * a + b * b == c * c || b * b + c * c == a * a || c * c + a * a == b * b) {
          System.out.println("The triangle is right angled.");
        }
        // Otherwise, the triangle is scalene
        else {
          System.out.println("The triangle is scalene.");
        }
      }
      // Otherwise, the triangle is invalid
      else {
        System.out.println("The triangle is invalid.");
      }
    }
  }
  
