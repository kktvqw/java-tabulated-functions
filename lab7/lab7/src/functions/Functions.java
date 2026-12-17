package functions;

import functions.meta.*;

public class Functions {
    private Functions() { }

    public static Function shift(Function f, double shiftX, double shiftY) {
        return new Shift(f, shiftX, shiftY);
    }

    public static Function scale(Function f, double scaleX, double scaleY) {
        return new Scale(f, scaleX, scaleY);
    }

    public static Function power(Function f, double power) {
        return new Power(f, power);
    }

    public static Function sum(Function f1, Function f2) {
        return new Sum(f1, f2);
    }

    public static Function mult(Function f1, Function f2) {
        return new Mult(f1, f2);
    }

    public static Function composition(Function f1, Function f2) {
        return new Composition(f1, f2);
    }

    public static double integrate(Function f, double leftX, double rightX, double step) {
        if (f == null) {
            throw new IllegalArgumentException("Функция не задана");
        }
        if (step <= 0) {
            throw new IllegalArgumentException("Шаг дискретизации должен быть положительным");
        }
        if (leftX > rightX) {
            throw new IllegalArgumentException("Левая граница больше правой");
        }
        if (leftX < f.getLeftDomainBorder() || rightX > f.getRightDomainBorder()) {
            throw new IllegalArgumentException("Интервал интегрирования выходит за область определения функции");
        }

        double res = 0.0;
        double valueLeft = f.getFunctionValue(leftX);

        while (leftX < rightX) {
            double nextX = Math.min(leftX + step, rightX);
            double valueRight = f.getFunctionValue(nextX);

            res += (nextX - leftX) * (valueRight + valueLeft) / 2;
            leftX = nextX;
            valueLeft = valueRight;
        }

        return res;
    }
}
