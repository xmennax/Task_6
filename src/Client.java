public class Client {
    private ITarget iTarget;
    public Client(ITarget iTarget){
        this.iTarget = iTarget;
    }
    public void displayIntString(){
        System.out.println(iTarget.intToStringNum());
    }
    public void displayDecimalFormatString(){
        System.out.println(iTarget.decimalToString());
    }
}
