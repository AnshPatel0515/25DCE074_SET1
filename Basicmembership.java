public class BasicMembership {
    
    BasicMembership(int basicmonthlyfee)
    {
        this.basicmontlyfee = basicmontlyfee;
    }

}

class PremiumMembership extends BasicMembership{

    int premiummonthlyfee = 2500;
    void totalfee()
    {
        system.out.primtln("totalfee:")
    }
    public static void main(String[] args) {
         BasicMembership bm = new BasicMembership();
        bm.type(1000,2500,7);
        bm.monthlyfee(1000);
        bm.totalfee(6,1000);
        bm.receipt("fs001,6,"Ansh",1000,1000);
        bm.getCreated(10);
    }
}

