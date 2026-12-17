package functions.meta;

import functions.Function;

public class Power implements Function {
    private Function f;
    private double p;

    public Power(Function func, double power){
        f = func;
        p = power;
    }

    public double getLeftDomainBorder(){
        return f.getLeftDomainBorder();
    }

    public double getRightDomainBorder(){
        return f.getRightDomainBorder();
    }

    public double getFunctionValue(double x){
        return Math.pow(f.getFunctionValue(x), p);
    }
}