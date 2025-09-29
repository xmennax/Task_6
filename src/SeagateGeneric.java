public class SeagateGeneric implements ISeagateGeneric{
    @Override
    public void read() {
        System.out.println("Reading Data...");
    }

    @Override
    public void write(String data) {
        System.out.println("Writing & Saving data: " + data);
    }
}
