package functions;

import java.io.*;
import java.lang.reflect.*;

public class TabulatedFunctions {
    private TabulatedFunctions() {}

    private static TabulatedFunctionFactory factory = new ArrayTabulatedFunction.ArrayTabulatedFunctionFactory();

    public static void setTabulatedFunctionFactory(TabulatedFunctionFactory fact) {
        factory = fact;
    }

    public static TabulatedFunction createTabulatedFunction(double leftX, double rightX, int pointsCount) {
        return factory.createTabulatedFunction(leftX, rightX, pointsCount);
    }

    public static TabulatedFunction createTabulatedFunction(double leftX, double rightX, double[] values) {
        return factory.createTabulatedFunction(leftX, rightX, values);
    }

    public static TabulatedFunction createTabulatedFunction(FunctionPoint[] points) {
        return factory.createTabulatedFunction(points);
    }

    public static TabulatedFunction createTabulatedFunction(
            Class<? extends TabulatedFunction> classFunc, double leftX, double rightX, int pointsCount) {
        try {
            Constructor<? extends TabulatedFunction> classConstr = classFunc.getConstructor(double.class, double.class, int.class);
            return classConstr.newInstance(leftX, rightX, pointsCount);
        }
        catch (NoSuchMethodException | InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static TabulatedFunction createTabulatedFunction(
            Class<? extends TabulatedFunction> classFunc, double leftX, double rightX, double[] values) {
        try {
            Constructor<? extends TabulatedFunction> classConstr = classFunc.getConstructor(double.class, double.class, double[].class);
            return classConstr.newInstance(leftX, rightX, values);
        }
        catch (NoSuchMethodException | InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static TabulatedFunction createTabulatedFunction(
            Class<? extends TabulatedFunction> classFunc, FunctionPoint[] points) {
        try {
            Constructor<? extends TabulatedFunction> classConstr = classFunc.getConstructor(FunctionPoint[].class);
            return classConstr.newInstance((Object) points);
        } catch (NoSuchMethodException | InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new IllegalArgumentException(e);
        }
    }

    private static double[] tabulatePoints(Function function, double leftX, double rightX, int pointsCount) {
        if (leftX < function.getLeftDomainBorder() || rightX > function.getRightDomainBorder()) {
            throw new IllegalArgumentException("Границы табулирования выходят за область определения функции");
        }
        if (leftX >= rightX) {
            throw new IllegalArgumentException("Левая граница должна быть меньше правой");
        }
        if (pointsCount < 2) {
            throw new IllegalArgumentException("Количество точек должно быть не меньше двух");
        }

        double[] points = new double[pointsCount];
        double step = (rightX - leftX) / (pointsCount - 1);
        for (int i = 0; i < pointsCount; ++i) {
            points[i] = function.getFunctionValue(leftX + i * step);
        }
        return points;
    }

    public static TabulatedFunction tabulate(Function function, double leftX, double rightX, int pointsCount) {
        return createTabulatedFunction(leftX, rightX, tabulatePoints(function, leftX, rightX, pointsCount));
    }

    public static TabulatedFunction tabulate(Class<? extends TabulatedFunction> classFunc,
                                             Function function, double leftX, double rightX, int pointsCount) {
        return createTabulatedFunction(classFunc, leftX, rightX, tabulatePoints(function, leftX, rightX, pointsCount));
    }

    public static void outputTabulatedFunction(TabulatedFunction function, OutputStream out) throws IOException {
        DataOutputStream dos = new DataOutputStream(out);
        int count = function.getPointsCount();
        dos.writeInt(count);

        for (int i = 0; i < count; ++i) {
            dos.writeDouble(function.getPointX(i));
            dos.writeDouble(function.getPointY(i));
        }
        dos.flush();
    }

    private static FunctionPoint[] inputPoints(InputStream in) throws IOException {
        DataInputStream dis = new DataInputStream(in);
        int count = dis.readInt();
        FunctionPoint[] points = new FunctionPoint[count];

        for (int i = 0; i < count; ++i) {
            double x = dis.readDouble();
            double y = dis.readDouble();
            points[i] = new FunctionPoint(x, y);
        }
        return points;
    }

    public static TabulatedFunction inputTabulatedFunction(InputStream in) throws IOException {
        return createTabulatedFunction(inputPoints(in));
    }

    public static TabulatedFunction inputTabulatedFunction(Class<? extends TabulatedFunction> classFunc, InputStream in)
            throws IOException {
        return createTabulatedFunction(classFunc, inputPoints(in));
    }

    public static void writeTabulatedFunction(TabulatedFunction function, Writer out) {
       PrintWriter pw = new PrintWriter(out);
       int c = function.getPointsCount();
       pw.print(c);

        for (int i = 0; i < function.getPointsCount(); ++i) {
            pw.print(" ");
            pw.print(function.getPointX(i));
            pw.print(" ");
            pw.print(function.getPointY(i));
        }
        pw.flush();
    }

    private static FunctionPoint[] readPoints(Reader in) throws IOException {
        StreamTokenizer st = new StreamTokenizer(in);
        st.nextToken();
        int count = (int) st.nval;
        FunctionPoint[] points = new FunctionPoint[count];

        for (int i = 0; i < count; ++i) {
            st.nextToken();
            double x = st.nval;
            st.nextToken();
            double y = st.nval;
            points[i] = new FunctionPoint(x, y);
        }
        return points;
    }

    public static TabulatedFunction readTabulatedFunction(Reader in) throws IOException {
        return createTabulatedFunction(readPoints(in));
    }

    public static TabulatedFunction readTabulatedFunction(Class<? extends TabulatedFunction> functionClass,
                                                          Reader in) throws IOException {
        return createTabulatedFunction(functionClass, readPoints(in));
    }
}
