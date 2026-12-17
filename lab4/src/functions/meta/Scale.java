package functions.meta;

import functions.Function;

public class Scale implements Function {
    private Function f;
    private double scX, scY;

    public Scale(Function func, double scaleX, double scaleY) {
        if (scaleX == 0) {
            throw new IllegalArgumentException("Коэффициент масштабирования по оси X не может быть нулевым");
        }
        f = func;
        scX = scaleX;
        scY = scaleY;
    }

    public double getLeftDomainBorder() {
        return Math.min(f.getLeftDomainBorder() * scX, f.getRightDomainBorder() * scX);
    }

    public double getRightDomainBorder() {
        return Math.max(f.getLeftDomainBorder() * scX, f.getRightDomainBorder() * scX);
    }

    public double getFunctionValue(double x) {
        return scY * f.getFunctionValue(x/scX);
    }
}