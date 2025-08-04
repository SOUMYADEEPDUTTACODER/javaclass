import java.util.Scanner;
public class labshape{
    public static void main(String[]  args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the shape name:");
        
        shape sh = new shape();
        sh.name = sc.nextLine();
        if(sh.name == ("square")){ 
        square se = new square();
        System.out.println("enter the side of square");
        se.side = sc.nextInt();
        System.out.println("area of square"+se.sqarea());
    }
    if(sh.name == ("rectangle")){
        rectangle re = new rectangle();
        System.out.println("enter the length of recatngle");
        re.length = sc.nextInt();
        System.out.println("enter the bredth of rectangle");
        re.bredth = sc.nextInt();
        System.out.println("area of rectangle"+re.rqarea());
    }


    }
}
class shape{
    string name;
    static class square{
        int side;
        int sqarea(){
            return side*side;
        }
    }
    static class rectangle{
        int length;
        int bredth;
        double rqarea(){
            return length*bredth;
        }
    }
}
