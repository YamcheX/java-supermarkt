import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Product bread = new Product("bread", 2.05, 20);
        Product fruit = new Product("fruit", 1.50, 10);
        Product cheese = new Product("cheese", 5.50, 10);
        Product toiletPaper = new Product("toiletpaper", 6.30, 12);
        SuperMarket superMarket = new SuperMarket(bread, fruit, cheese, toiletPaper);
        Customer customer = new Customer("Customer");

        Scanner scanner = new Scanner(System.in);
        System.out.println("Which product do you want to buy? ");
        String productName = scanner.nextLine();

        System.out.println("How many do you want to buy?");
        int amount = scanner.nextInt();

        //customer.buyItem(productName, amount);
        customer.goToSuperMarket(superMarket);
        customer.buyItem(productName, amount);

        scanner.close();







    }
}
