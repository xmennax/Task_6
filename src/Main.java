public class Main {
    public static void main(String[] args) {

        SeagateGeneric seagateGeneric = new SeagateGeneric();
        ISamsungComputer computer = new Adapter(seagateGeneric);
        computer.bufferData();
        computer.flushData();
        computer.purgeData();



    }
}