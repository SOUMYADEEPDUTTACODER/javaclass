import java.util.*;
public class boxdemo{
    public static void main(String[] args){
        double volume;
        double volume2;
        box b = new box(0,0,0);
        b.length = 5;
        b.bredth = 10;
        b.height = 6;
        volume = b.volume ();
        System.out.println("volume of box b"+volume);

        

        box b2 = new box(0,0,0);
        b2.length = 7;
        b2.bredth = 11;
        b2.height = 15;
        volume2 = b2.volume ();
        System.out.println("Volume of box b2"+volume2);
        System.out.println("NAME:Soumyaddep Dutta");
        System.out.println("ROLL:223027");
        
       
    



    }

}

class box{
    double length;
    double bredth;
    double height;
    //calculate volume of box
    double volume (){
        return length*bredth*height;
    }
    
    
}
