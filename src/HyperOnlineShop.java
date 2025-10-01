import java.util.ArrayList;

public class HyperOnlineShop {
    private ArrayList<CreditCard>creditCards=new ArrayList<>();
    private ArrayList<Product>products=new ArrayList<>();

    public void addProduct(Product product){
        products.add(product);
    }
    public void removeProduct(Product product){
        products.remove(product);
    }
    public void displayProductInfo(){
        System.out.println("Products Purchased: ");
        for(Product p :products){
            System.out.println(p);
        }
        System.out.println("------------------------------");
    }

    public void addCreditCard(CreditCard creditCard){
        creditCards.add(creditCard);
    }
    public void displayCreditCardInfo(){
        System.out.println("Customer Paid Using: ");
        for(CreditCard c:creditCards){
            System.out.println(c.getBankDetails());
            System.out.println("Credit Card Balance: "+c.getCreditCard());
        }
    }

}
