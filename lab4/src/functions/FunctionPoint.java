package functions;

import java.io.Serializable;

public class FunctionPoint implements Serializable {
    private double coord_x;
    private double coord_y;

    public double getX() { return coord_x; }
    public void setX( double x) { coord_x = x; }

    public double getY() { return coord_y; }
    public void setY( double y) { coord_y = y; }

    public FunctionPoint(double x, double y) {
        coord_x = x;
        coord_y =y;
    }

    public FunctionPoint(FunctionPoint point) {
        coord_x = point.coord_x;
        coord_y = point.coord_y;
    }

    public FunctionPoint() {
        coord_x = 0;
        coord_y = 0;
    }
}
