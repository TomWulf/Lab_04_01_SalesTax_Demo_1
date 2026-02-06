public class SalesTax
{
    public static void main(String[] args)
    {
        double purchasePrice = 100.00;  // Simulating Input
        final double TAX_RATE = .05;
        double salesTax = 0;
        double totalPrice = 0;

        salesTax = purchasePrice * TAX_RATE;
        totalPrice = purchasePrice + salesTax;

        System.out.println("Sales Tax: " + salesTax);
        System.out.println("Total Price: " + totalPrice);
    }
}
