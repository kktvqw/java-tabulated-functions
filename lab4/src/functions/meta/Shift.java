package functions.meta;

import functions.Function;

public class Shift implements Function {
    private Function f;
    private double shX, shY;

    public Shift(Function func, double shiftX, double shiftY){
        f = func;
        shX = shiftX;
        shY = shiftY;
    }

    public double getLeftDomainBorder(){
        return f.getLeftDomainBorder() + shX;
    }

    public double getRightDomainBorder(){
        return f.getRightDomainBorder() + shX;
    }

    public double getFunctionValue(double x){
        return f.getFunctionValue(x - shX) + shY;
    }
}