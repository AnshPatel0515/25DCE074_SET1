
package util.club.model;

public class Main {

    void monthlyfee(int onemonthfee) {
        System.out.println("One month fee: " + onemonthfee);
    }

    void totalfee(int x, int onemonthfee) {
        System.out.println("Total month fee: " + (x * onemonthfee));
    }

    void receipt(String id, String name, int basic, int month, double onemonthfee) {

        if (basic == 1000) {
            System.out.println("Created: " + id + " " + name
                    + " BASIC " + month + " month(s) Rs."
                    + (month * onemonthfee));
        }
        else if (basic == 2500 && month >= 6) {
            System.out.println("Created: " + id + " " + name
                    + " PREMIUM " + month + " month(s) Rs."
                    + (month * onemonthfee));
        }
    }

    public static void main(String[] args) {

        Main obj = new Main();

        obj.monthlyfee(1000);
        obj.totalfee(6, 1000);

        obj.receipt("101", "Ansh", 1000, 6, 1000);
        obj.receipt("102", "Jeet", 2500, 6, 2500);
    }
}
