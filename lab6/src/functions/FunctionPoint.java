package functions;

import java.io.Serializable;
import java.util.function.DoubleToLongFunction;

public class FunctionPoint implements Serializable, Cloneable {
    private double cord_x;
    private double cord_y;

    public double getX() { return cord_x; }
    public void setX( double x) { cord_x = x; }

    public double getY() { return cord_y; }
    public void setY( double y) { cord_y = y; }

    public FunctionPoint(double x, double y) {
        cord_x = x;
        cord_y =y;
    }

    public FunctionPoint(FunctionPoint point) {
        cord_x = point.cord_x;
        cord_y = point.cord_y;
    }

    public FunctionPoint() {
        cord_x = 0;
        cord_y = 0;
    }

    @Override
    public String toString() {
        return "(" + cord_x + "; " + cord_y + ")";
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof FunctionPoint other)) return false;
        return Double.compare(cord_x, other.cord_x) == 0 && Double.compare(cord_y, other.cord_y) == 0;
    }

    @Override
    public int hashCode(){
        long xBits = Double.doubleToLongBits(cord_x);
        long yBits = Double.doubleToLongBits(cord_y);
        int xHash = (int)(xBits ^ (xBits >>> 32)); // Long.hashCode(xBits)
        int yHash = (int)(yBits ^ (yBits >>> 32));
        return xHash ^ (yHash << 1); //31*xHash+yHash
    }

    @Override
    public Object clone() {
        try{
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }
}
