import java.util.Random;

public class Subject1 {
    public int getNumber(){
        Random random = new Random();
        return random.nextInt(10000);
    }
}
