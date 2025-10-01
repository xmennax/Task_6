public class Main {
    public static void main(String[] args) {
        HyperOnlineShop hyperOnlineShop = new HyperOnlineShop();
        hyperOnlineShop.addProduct(new Product("Phone" , 5000.0 ));
        hyperOnlineShop.addProduct(new Product("Laptop" , 20000.0));
        hyperOnlineShop.addProduct(new Product("Head Phones" , 1000.0));
        BankDetails bankDetails = new BankDetails("HSBC" ,"Ahmed",1234567 );
        hyperOnlineShop.displayProductInfo();
        CreditCard customer = new Adapter(bankDetails);
        hyperOnlineShop.addCreditCard(customer);
        hyperOnlineShop.displayCreditCardInfo();


    }
}