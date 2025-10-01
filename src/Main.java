public class Main {
    public static void main(String[] args) {
        Subject1 subject1 = new Subject1();
        ITarget iTarget = new Adapter(subject1);
        Client client = new Client(iTarget);
        client.displayIntString();
        client.displayDecimalFormatString();
    }
}