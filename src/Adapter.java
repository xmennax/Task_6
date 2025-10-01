import java.text.DecimalFormat;

public class Adapter implements ITarget{
    private Subject1 subject;
    public Adapter(Subject1 subject){
        this.subject=subject;
    }
    @Override
    public String intToStringNum() {
        return String.valueOf(subject.getNumber());
    }

    @Override
    public String decimalToString() {
        DecimalFormat formatter = new DecimalFormat("#,000.00");
        return formatter.format(subject.getNumber());
    }
}
