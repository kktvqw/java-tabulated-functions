package functions.basic;
import functions.Function;

public class Log implements Function {
    private double lnBase;

    public Log(double b) {
        if (b <= 0 || b == 1) {
            throw new IllegalArgumentException("Основание логарифма должно быть > 0 и не равно 1");
        }
        lnBase = Math.log(b);
    }

    public double getLeftDomainBorder()  { return 0; }
    public double getRightDomainBorder() { return Double.POSITIVE_INFINITY; }

    public double getFunctionValue(double x) {
        return Math.log(x) / lnBase;
    }
}
