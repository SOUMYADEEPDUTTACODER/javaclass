
public class Person1 {
    void name (){
        System . out . println (" Name is ... ");
    }
    void gender(){
        System . out . println (" Gender is ... ");
    }
}

class Student extends Person1 {
    void roll (){
        System . out . println (" Roll is ... ");
    }
    void branch(){
        System . out . println (" Branch is ECSC ");
    }
}

class Main {
    public static void main ( String args []) {
        Student stud = new Student ();
        stud . roll ();
        stud . name ();
        stud . gender();
        stud . branch();
    }
}