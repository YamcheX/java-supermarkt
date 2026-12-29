public class Customer {
    public String name;
    public SuperMarket superMarket;

    public Customer(String name) {
        this.name = name;

    }

    public void goToSuperMarket(SuperMarket superMarket) {
        this.superMarket = superMarket;
    }

    public void buyItem(String productName, int amount) {
        if (this.superMarket == null) {
            System.out.println("Select a supermarket to go to first ");
            return;
        }

        if (productName.equals("bread")) {
            superMarket.buyBread(amount);
        } else if (productName.equals("cheese")) {
            superMarket.buyCheese(amount);
        } else if (productName.equals("fruit")) {
            superMarket.buyFruit(amount);
        } else if (productName.equals("toiletpaper")) {
            superMarket.buyToiletpaper(amount);
        } else {
            System.out.println("We don't have this item in stock");
        }
    }
}