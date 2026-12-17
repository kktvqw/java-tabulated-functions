import functions.*;
import functions.basic.*;
import threads.*;

import java.io.*;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        TabulatedFunction f1 = TabulatedFunctions.tabulate(new Exp(), 0, 10, 11);
        for (FunctionPoint p : f1) {
            System.out.println(p);
        }


    }
}