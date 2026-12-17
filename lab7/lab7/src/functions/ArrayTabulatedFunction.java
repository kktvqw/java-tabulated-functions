package functions;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayTabulatedFunction implements TabulatedFunction {
    private FunctionPoint[] points;
    private int pointsCount;

    @Override
    public Iterator<FunctionPoint> iterator() {
        return new Iterator<FunctionPoint>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < pointsCount;
            }

            @Override
            public FunctionPoint next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return new FunctionPoint(points[index++]);
            }
            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }

        };
    }

    public static class ArrayTabulatedFunctionFactory implements TabulatedFunctionFactory {
        @Override
        public TabulatedFunction createTabulatedFunction(double leftX, double rightX, int pointsCount) {
            return new ArrayTabulatedFunction(leftX, rightX, pointsCount);
        }

        @Override
        public TabulatedFunction createTabulatedFunction(double leftX, double rightX, double[] values) {
            return new ArrayTabulatedFunction(leftX, rightX, values);
        }

        @Override
        public TabulatedFunction createTabulatedFunction(FunctionPoint[] points) {
            return new ArrayTabulatedFunction(points);
        }
    }

    public ArrayTabulatedFunction(FunctionPoint[] points) {
        if (points.length < 2) {
            throw new IllegalArgumentException("Количество точек должно быть не меньше двух");
        }
        for (int i = 1; i < points.length; ++i) {
            if (points[i].getX() <= points[i - 1].getX()) {
                throw new IllegalArgumentException("Точки не упорядочены по значению абсциссы");
            }
        }

        this.pointsCount = points.length;
        this.points = new FunctionPoint[points.length];
        for (int i = 0; i < points.length; ++i) {
            this.points[i] = new FunctionPoint(points[i]); // копия — инкапсуляция
        }
    }

    public ArrayTabulatedFunction(double leftX, double rightX, int pCnt) {
        if (leftX >= rightX) {
            throw new IllegalArgumentException("Левая граница должна быть меньше правой");
        }
        if (pCnt < 2) {
            throw new IllegalArgumentException("Количество точек должно быть не меньше двух");
        }

        this.pointsCount = pCnt;
        this.points = new FunctionPoint[pCnt];

        double step = (rightX - leftX) / (pCnt - 1);
        for (int i = 0; i < pCnt; ++i) {
            points[i] = new FunctionPoint(leftX + i * step, 0);
        }

        points[pointsCount - 1].setX(rightX);
    }

    public ArrayTabulatedFunction(double leftX, double rightX, double[] values) {
        if (leftX >= rightX) {
            throw new IllegalArgumentException("Левая граница должна быть меньше правой");
        }
        if (values.length < 2) {
            throw new IllegalArgumentException("Количество точек должно быть не меньше двух");
        }

        this.pointsCount = values.length;
        this.points = new FunctionPoint[values.length];

        double step = (rightX - leftX) / (values.length - 1);
        for (int i = 0; i < values.length; ++i) {
            points[i] = new FunctionPoint(leftX + i * step, values[i]);
        }

        points[pointsCount - 1].setX(rightX);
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

    public int getPointsCount() { return pointsCount; }

    private void checkIndex(int index) {
        if (index < 0 || index >= pointsCount) {
            throw new FunctionPointIndexOutOfBoundsException(
                    "Индекс " + index + " вне диапазона [0, " + (pointsCount - 1) + "]");
        }
    }

    public FunctionPoint getPoint(int index) {
        checkIndex(index);
        return new FunctionPoint(points[index]);
    }

    public void setPoint(int index, FunctionPoint point) throws InappropriateFunctionPointException{
        checkIndex(index);
        double newX = point.getX();

        boolean left  = (index == 0) || (newX > points[index - 1].getX());
        boolean right = (index == pointsCount - 1) || (newX < points[index + 1].getX());

        if (!(left && right)) {
            throw new InappropriateFunctionPointException("Координата x = " + newX + " вне интервала соседних точек");
        }

        points[index] = new FunctionPoint(point);
    }

    public double getPointX(int index) {
        checkIndex(index);
        return points[index].getX();
    }

    public void setPointX(int index, double x) throws InappropriateFunctionPointException {
        checkIndex(index);
        boolean left  = (index == 0) || (x > points[index - 1].getX());
        boolean right = (index == pointsCount - 1) || (x < points[index + 1].getX());

        if (!(left && right)) {
            throw new InappropriateFunctionPointException(
                    "Координата x = " + x + " вне интервала соседних точек");
        }

        points[index].setX(x);
    }

    public double getPointY(int index) {
        checkIndex(index);
        return points[index].getY();
    }

    public void setPointY(int index, double y) {
        checkIndex(index);
        points[index].setY(y);
    }

    public void deletePoint(int index) {
        checkIndex(index);
        if (pointsCount < 3) {
            throw new IllegalStateException("Нельзя удалить точку: точек меньше трёх");
        }

        System.arraycopy(points, index + 1, points, index, pointsCount - index - 1);
        pointsCount--;
        points[pointsCount] = null;
    }

    private void checkCapacity() {
        if (pointsCount == points.length) {
            FunctionPoint[] newPoints = new FunctionPoint[points.length * 2];
            System.arraycopy(points, 0, newPoints, 0, pointsCount);
            points = newPoints;
        }
    }

    public void addPoint(FunctionPoint point) throws InappropriateFunctionPointException {
        int index = 0;
        while (index < pointsCount && points[index].getX() < point.getX()) {
            index++;
        }

        if (index < pointsCount && points[index].getX() == point.getX()) {
            throw new InappropriateFunctionPointException(
                    "Точка с x = " + point.getX() + " уже существует");
        }

        checkCapacity();
        System.arraycopy(points, index, points, index + 1, pointsCount - index);
        points[index] = new FunctionPoint(point);
        pointsCount++;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < pointsCount; ++i) {
            if (i > 0) sb.append(", ");
            sb.append(points[i]);
        }
        sb.append("}");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof TabulatedFunction other1)) return false;

        if (o instanceof ArrayTabulatedFunction other2) {
            if (pointsCount != other2.getPointsCount()) return false;
            for (int i = 0; i < pointsCount; ++i) {
                if (!points[i].equals(other2.points[i])) return false;
            }
            return true;
        }

        if (pointsCount != other1.getPointsCount()) return false;
        for (int i = 0; i < pointsCount; ++i) {
            if (!points[i].equals(other1.getPoint(i))) return false;
        }
        return true;
    }

    @Override
    public int hashCode(){
        int hash = pointsCount;
        for (int i = 0; i < pointsCount; ++i) {
            hash ^= points[i].hashCode();
            hash = (hash * 31) + points[i].hashCode();
        }
        return hash;
    }

    @Override
    public Object clone() {
        try {
            ArrayTabulatedFunction res = (ArrayTabulatedFunction) super.clone();
            res.points = new FunctionPoint[points.length];
            for (int i = 0; i < pointsCount; ++i) {
                res.points[i] = (FunctionPoint) points[i].clone();
            }
            return res;
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }

    /*
    public ArrayTabulatedFunction() { }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeInt(pointsCount);
        for(int i = 0; i < pointsCount; ++i){
            out.writeDouble(points[i].getX());
            out.writeDouble(points[i].getY());
        }
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException {
        int count = in.readInt();
        points = new FunctionPoint[pointsCount];
        for (int i = 0; i < count; ++i) {
            double x = in.readDouble();
            double y = in.readDouble();
            points[i] = new FunctionPoint(x, y);
        }
    }*/
}