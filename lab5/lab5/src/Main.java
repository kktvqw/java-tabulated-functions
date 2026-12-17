import functions.*;
import functions.basic.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        FunctionPoint[] pts = {new FunctionPoint(1, 2), new FunctionPoint(2, 3)};
        TabulatedFunction arr1 = new ArrayTabulatedFunction(pts);
        TabulatedFunction arr2 = new ArrayTabulatedFunction(0, 4, new double[] {0, 1, 4, 9, 16});
        TabulatedFunction list = new LinkedListTabulatedFunction(pts);

        System.out.println(arr1);
        System.out.println(list);

        System.out.println(arr1.equals(list));
        System.out.println(arr1.equals(arr2));

        System.out.println(arr1.hashCode() + " " + list.hashCode());
        arr1.setPointY(1, 2.001);
        System.out.println(arr1.hashCode());

        TabulatedFunction arr1Clone = (TabulatedFunction) arr1.clone();
        TabulatedFunction arr2Clone = (TabulatedFunction) arr2.clone();
        arr1.setPointY(1, 56);
        arr2.setPointY(0, 100);
        System.out.println(arr1Clone + " " + arr1);
        System.out.println(arr2Clone + " " + arr2);
    }
}