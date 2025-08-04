import java.util.*;
class animal{
    public static void main(String[] args){
        System.out.println("i am an animal");
        dog dg = new dog();
        dg.eat();
    }
}
class  dog{
    void eat(){
        System.out.println("i am eating");
    }
}
