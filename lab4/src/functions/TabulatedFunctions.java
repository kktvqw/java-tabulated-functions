package functions;

import java.io.*;

public class TabulatedFunctions {
    private TabulatedFunctions() { }

    public static TabulatedFunction tabulate(Function function, double leftX, double rightX, int pointsCount) {
        if (pointsCount < 2){
            throw new IllegalArgumentException("Количество точек должно быть не меньше двух");
        }
        if (leftX < function.getLeftDomainBorder() || rightX > function.getRightDomainBorder()){
            throw new IllegalArgumentException("Границы табулирования выходят за область определения функции");
        }
        if (leftX >= rightX){
            throw new IllegalArgumentException("Левая граница должна быть меньше правой");
        }

        double[] vals = new double[pointsCount];
        double step = (rightX - leftX) / (pointsCount - 1);
        for (int i = 0; i < pointsCount; ++i) {
            vals[i] = function.getFunctionValue(leftX + step * i);
        }
        return new ArrayTabulatedFunction(leftX, rightX, vals);
    }

    public static void outputTabulatedFunction(TabulatedFunction function, OutputStream out) throws IOException {
        DataOutputStream dos = new DataOutputStream(out);
        int cnt = function.getPointsCount();
        dos.writeInt(cnt);
        for (int i = 0; i < cnt; ++i) {
            dos.writeDouble(function.getPointX(i));
            dos.writeDouble(function.getPointY(i));
        }
        dos.flush();
    }

    public static TabulatedFunction inputTabulatedFunction(InputStream in) throws IOException {
        DataInputStream dis = new DataInputStream(in);
        int cnt = dis.readInt();
        FunctionPoint[] pts = new FunctionPoint[cnt];

        for (int i = 0; i < cnt; ++i) {
            double x = dis.readDouble();
            double y = dis.readDouble();
            pts[i] = new FunctionPoint(x, y);
        }
        return new ArrayTabulatedFunction(pts);
    }

    public static void writeTabulatedFunction(TabulatedFunction function, Writer out) {
       PrintWriter pw = new PrintWriter(out);
       int cnt = function.getPointsCount();
       pw.print(cnt);

       for (int i = 0; i < cnt; ++i) {
           pw.print(" ");
           pw.print(function.getPointX(i));
           pw.print(" ");
           pw.print(function.getPointY(i));
       }
       pw.flush();
    }

    public static TabulatedFunction readTabulatedFunction(Reader in) throws IOException {
        StreamTokenizer st = new StreamTokenizer(in);
        st.nextToken();
        int cnt = (int)st.nval;
        FunctionPoint[] pts = new FunctionPoint[cnt];

        for(int i = 0; i < cnt; ++i) {
            st.nextToken();
            double x = st.nval;
            st.nextToken();
            double y = st.nval;
            pts[i] = new FunctionPoint(x, y);
        }
        return new ArrayTabulatedFunction(pts);
    }
}
