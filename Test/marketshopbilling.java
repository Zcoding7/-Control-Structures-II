import java.util.Scanner;

public class marketshopbilling {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of items you want to buy: ");
        int n = sc.nextInt();

        double total = 0;
        double discount = 0;
        double tax = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("\nEnter item name: ");
            String name = sc.next();

            System.out.print("Enter item category (1=Food, 2=Clothes, 3 = E Electronics): ")
            int category = sc.nextInt();

            System.out.print("Enter item price: ");
            double price = sc.nextDouble();

            // Validation (if-else)
            if (price <= 0) {
                System.out.println("Invalid price! Skipping this item.");
                continue; // skip invalid item
           }

           if (category < 1 || category > 3) {
               System.out.println("Invalid category! Skipping this item.");
               continue;
           }

        total += price;
        // Discount rule (nested if)
        if (price >= 500) {
            discount += price * 0.10; //10% discount
        } else if (price >= 200) {
            discount += price * 0.05; // 5% discount
        }

        // Tax calculation (switch)
        switch (category) {
          case 1: // Food
              tax += price * 0.05;
              break;
          case 2: // Clothes
              tax += price * 0.10;
              break;
          case 3: // Electronics
              tax += price * 0.15;
              break;
          default:
              break;
        }
        // Extra rule: Stop if total exceeds 5000
        if (total > 5000) {
            System.out.println("Bill limit exceeded. No more items can be added.");
            break;
        }
        } // end of for loop 
        double finalAmount = total - discount + tax;
        
        System.out.println("\n- BILL SUMMARY ------");
        System.out.println("Total Price:" + total);
        System.out.println("Discount: " + discount);
        System.out.println("Tax: " + tax);
        System.out.println("Final Bill: " + finalBill);
    }
}