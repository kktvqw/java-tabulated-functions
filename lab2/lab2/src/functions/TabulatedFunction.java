package functions;

public class TabulatedFunction {
    private FunctionPoint points[];
    private int pointsCount;

    public int getPointsCount() { return pointsCount; }

    public FunctionPoint getPoint(int index) {
        return new FunctionPoint(points[index]);
        // Для обеспечения инкапсуляции возвращаем сслыку на объект-копию точки
    }

    public void setPoint(int index, FunctionPoint point) {
        double newX = point.getX();

        boolean left  = (index == 0) || (newX > points[index - 1].getX());
        boolean right = (index == pointsCount - 1) || (newX < points[index + 1].getX());

        if (left && right) {
            points[index] = new FunctionPoint(point);
        }
    }

    public double getPointX(int index) {
        return points[index].getX();
    }

    public void setPointX(int index, double x) {
        boolean left  = (index == 0) || (x > points[index - 1].getX());
        boolean right = (index == pointsCount - 1) || (x < points[index + 1].getX());

        if (left && right) {
            points[index].setX(x);
        }
    }

    public double getPointY(int index) {
        return points[index].getY();
    }

    public void setPointY(int index, double y) {
        points[index].setY(y);
    }

    public TabulatedFunction(double leftX, double rightX, int pCnt) {
        this.pointsCount = pCnt;
        this.points = new FunctionPoint[pCnt];

        double step = (rightX - leftX) / (pCnt - 1);
        for (int i = 0; i < pCnt; ++i) {
            points[i] = new FunctionPoint(leftX + i * step, 0);
        }
    }

    public TabulatedFunction(double leftX, double rightX, double[] values) {
        this.pointsCount = values.length;
        this.points = new FunctionPoint[values.length];

        double step = (rightX - leftX) / (values.length - 1);
        for (int i = 0; i < values.length; ++i) {
            points[i] = new FunctionPoint(leftX + i * step, values[i]);
        }
    }

    public double getLeftDomainBorder() {
        return points[0].getX();
    }

    public double getRightDomainBorder() {
        return points[getPointsCount() - 1].getX();
    }

    public double getFunctionValue(double x) {
        double result = Double.NaN;

        if (x >= getLeftDomainBorder() && x <= getRightDomainBorder()) {
            int i = 0;
            while (points[i + 1].getX() < x) {
                i++;
            }

            double x1 = points[i].getX();
            double y1 = points[i].getY();
            double x2 = points[i + 1].getX();
            double y2 = points[i + 1].getY();

            result = y1 + (y2 - y1) * (x - x1) / (x2 - x1);
        }

        return result;
    }

    public void deletePoint(int index) {
        System.arraycopy(points, index + 1, points, index, pointsCount - index - 1);
        pointsCount--;
    }

    private void checkCapacity() {
        if (pointsCount == points.length) {
            FunctionPoint[] newPoints = new FunctionPoint[points.length * 2];
            System.arraycopy(points, 0, newPoints, 0, pointsCount);
            points = newPoints;
        }
    }

    public void addPoint(FunctionPoint point) {
        checkCapacity();

        int index = 0;
        while (index < pointsCount && points[index].getX() < point.getX()) {
            index++;
        }

        System.arraycopy(points, index, points, index + 1, pointsCount - index);
        points[index] = new FunctionPoint(point);
        pointsCount++;
    }
}
