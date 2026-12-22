import java.util.Scanner;
class ShoppingCart {
    Scanner sc = new Scanner(System.in);
    double addToCart() {
        System.out.print("How many products to add? ");
        int n = sc.nextInt();
        double total = 0;
        for (int j = 1; j <= n; j++) {
            System.out.println("\nProduct " + j);
            System.out.print("Enter Product Name: ");
            String name = sc.next();
            System.out.print("Enter Price: ");
            double price = sc.nextDouble();
            System.out.print("Enter Quantity: ");
            int quantity = sc.nextInt();
            double productTotal = price * quantity;
            total = total + productTotal;
            System.out.println("Added to Cart: " + name);
            System.out.println("Product Total: " + productTotal);
            System.out.println("Product Added Successfully!");
        }
        return total;
    }
    double calculateTotal(double total) {
        System.out.println("Total Cart Value: " + total);
        return total;
    }
    int findExpensiveCart(double[] cartValues) {
        double max = cartValues[0];
        int cart = 1;
        for (int i = 1; i < cartValues.length; i++) {
            if (cartValues[i] > max) {
                max = cartValues[i];
                cart = i + 1;
            }
        }
        return cart;
    }
    public static void main(String[] args) {
        ShoppingCart obj = new ShoppingCart();
        double[] cartValues = new double[3];
        for (int i = 0; i < 3; i++) {
            System.out.println("\n===== CART " + (i + 1) + " =====");
            double total = obj.addToCart();
            cartValues[i] = obj.calculateTotal(total);
        }
        int expensiveCart = obj.findExpensiveCart(cartValues);
        System.out.println("\n===== FINAL CART DETAILS =====");
        System.out.println("Expensive Cart: Cart " + expensiveCart);
        System.out.println("Expensive Cart Value: "+ cartValues[expensiveCart - 1]);
        obj.sc.close();
    }
}