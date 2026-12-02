
import java.util.Scanner;

abstract class Membership{

    abstract void type();
    abstract void  monthlyfee();
    abstract void totalfee();
    abstract void receipe();


    
};

class BasicMembership extends Membership{

    void type(int basic,int premium,int month){
       
       if(basic==1000){
            System.out.println("BASIC");
       }
       
       else if(premium == 2500 && month>=6)
       {
         System.out.println("PREMIUM");
       }
        
    }

    void monthlyfee(int onemonthfee){
        System.out.println("one month fee:" + onemonthfee);
    }
    void totalfee(int x,int onemonthfee){
        System.out.println("Total month fee:" + x * onemonthfee );

    }
    void receipt(String id,int x,String name,int basic,int month,double onemonthfee){
          if(basic==1000){
        System.out.println("Created:" + id + name + "BASIC" + month + "month(s) Rs." + x*onemonthfee );
    }
    else if(2500 == 2500 && month>=6)
    {
        System.out.println("Created:" + id + name + "PREMIUM" + month + "month(s) Rs." + x*onemonthfee);
    }
}

    void getCreated(int member){
        System.out.println("Members:" + member);

    }

     public static  void main(String arg[])
    {
        BasicMembership bm = new BasicMembership();
        bm.type(1000,2500,7);
        bm.monthlyfee(1000);
        bm.totalfee(6,1000);
        bm.receipt("fs001,6,"Ansh",1000,1000);
        bm.getCreated(10);
    }
};
   
