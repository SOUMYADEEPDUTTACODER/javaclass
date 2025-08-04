class time{
    int hour;
    int minute;
    int second;
    time(){
        hour = 0;
        minute = 0;
        second = 0;
    }
    time(int a){
        hour = a;
        minute = 0;
        second = 0;
    }
    time(int a,int b){
        hour = a;
        minute = b;
        second = 0;
    }
    time (int a,int b,int c){
        hour = a;
        minute = b;
        second = c;
    }
    void displaytime(){
        System.out.println("HOUR:"+hour);
        System.out.println("MINUTE:"+minute);
        System.out.println("SECOND:"+second);
    }


}

public class Main1 {
    
    public static void main(String[] args){
        time t1 = new time();
        time t2 = new time(7);
        time t3 = new time(7,30);
        time t4 = new time(7,30,42);
        t1.displaytime();
        t2.displaytime();
        t3.displaytime();
        t4.displaytime();

    }

    
}
