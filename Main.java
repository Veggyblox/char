public class CashRegister {
    private double purchase;
    private double payment;
    private int itemCount;

    public CashRegister() {
        purchase = 0;
        payment = 0;
        itemCount = 0;
    }

    public void recordPurchase(double amount) {
        purchase += amount;
        itemCount++;
    }

    public void receivePayment(double amount) {
        payment += amount;
    }

    public double giveChange() {
        double change = payment - purchase;
        purchase = 0;
        payment = 0;
        itemCount = 0;
        return change;
    }

    // Part (a): Returns the number of purchases recorded for this CashRegister
    public int getItemCount() {
        return itemCount;
    }

    // Part (b): Returns total items purchased across all CashRegister objects in the array
    public static int countTotal(CashRegister[] registers) {
        int totalItems = 0;
        for (CashRegister reg : registers) {
            if (reg != null) {
                totalItems += reg.getItemCount();
            }
        }
        return totalItems;
    }

    public String toString() {
        return "CashRegister[items=" + itemCount + ", purchase=" + purchase + ", payment=" + payment + "]";
    }

    public static void main(String[] args) {
        CashRegister reg1 = new CashRegister();
        reg1.recordPurchase(12.50);
        reg1.recordPurchase(4.00);

        CashRegister reg2 = new CashRegister();
        reg2.recordPurchase(9.99);
        reg2.recordPurchase(2.50);
        reg2.recordPurchase(5.00);

        System.out.println("Register 1 items: " + reg1.getItemCount()); // 2
        System.out.println("Register 2 items: " + reg2.getItemCount()); // 3

        CashRegister[] allRegisters = { reg1, reg2 };
        System.out.println("Total items across all registers: " + CashRegister.countTotal(allRegisters)); // 5
    }
}
