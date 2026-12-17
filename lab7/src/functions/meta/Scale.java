package functions.meta;

import functions.Function;

public class Scale implements Function {
    private Function f;
    private double scaleX, scaleY;

    public Scale(Function f, double scaleX, double scaleY) {
        if (scaleX == 0) {
            throw new IllegalArgumentException("Коэффициент масштабирования по оси X не может быть нулевым");
        }
        this.f = f;
        this.scaleX = scaleX;
        this.scaleY = scaleY;
    }

    public double getLeftDomainBorder() {
        return Math.min(f.getLeftDomainBorder() * scaleX, f.getRightDomainBorder() * scaleX);
    }

    public double getRightDomainBorder() {
        return Math.max(f.getLeftDomainBorder() * scaleX, f.getRightDomainBorder() * scaleX);
    }

    public double getFunctionValue(double x) {
        return scaleY * f.getFunctionValue(x / scaleX);
    }
}