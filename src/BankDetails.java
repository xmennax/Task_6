public class BankDetails {
    private String bankName;
    private String accHolderName;
    private long accNumber;
    public BankDetails(String bankName , String accHolderName , long accNumber){
        this.bankName = bankName;
        this.accHolderName = accHolderName;
        this.accNumber = accNumber;
    }

    public String getBankName() {
        return bankName;
    }

    public String getAccHolderName() {
        return accHolderName;
    }

    public long getAccNumber() {
        return accNumber;
    }
    public String getCreditCardInfo(){
        return "Bank Name: "+getBankName()+'\n'+
                "Account Holder Name: " + getAccHolderName()+'\n'+
                "Account Number: " + getAccNumber();
    }

}
