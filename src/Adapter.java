public class Adapter implements ISamsungComputer{
    private SeagateGeneric seagateGeneric;
    private String data = "Data added to the SeagateGeneric";
    public Adapter(SeagateGeneric seagateGeneric){
        this.seagateGeneric = seagateGeneric;
    }
    @Override
    public void bufferData() {
        seagateGeneric.read();
    }

    @Override
    public void flushData() {
        seagateGeneric.write(data);
    }

    @Override
    public void purgeData() {
        System.out.println("All Data Deleted");
    }
}
