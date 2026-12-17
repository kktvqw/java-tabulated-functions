package functions.meta;

import functions.Function;

public class Mult implements Function {
    private Function f1, f2;

    public Mult(Function func1, Function func2) {
        if (Math.max(func1.getLeftDomainBorder(), func2.getLeftDomainBorder())
                > Math.min(func1.getRightDomainBorder(), func2.getRightDomainBorder())) {
            throw new IllegalArgumentException("Области определения функций не пересекаются");
        }
        f1 = func1;
        f2 = func2;
    }

    public double getLeftDomainBorder() {
        return Math.max(f1.getLeftDomainBorder(), f2.getLeftDomainBorder());
    }

    public double getRightDomainBorder() {
        return Math.min(f1.getRightDomainBorder(), f2.getRightDomainBorder());
    }

    public double getFunctionValue(double x) {
        return f1.getFunctionValue(x) * f2.getFunctionValue(x);
    }
}