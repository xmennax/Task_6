import java.util.ArrayList;

public class Adapter implements CreditCard{
    private BankDetails bankDetails ;

    public Adapter(BankDetails bankDetails){
        this.bankDetails=bankDetails;
    }
    @Override
    public String getBankDetails() {
        return bankDetails.getCreditCardInfo();
    }

    @Override
    public double getCreditCard() {
        return 20000;
    }
}
