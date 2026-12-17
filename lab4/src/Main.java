import functions.*;
import functions.basic.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        TabulatedFunction tabExp = TabulatedFunctions.tabulate(new Exp(), 0, 10, 11);
        try (Writer out = new FileWriter("exp1.txt")){
            TabulatedFunctions.writeTabulatedFunction(tabExp, out);
        } catch(IOException e) {
            System.out.println(e);
        }
        TabulatedFunction readExp = null;
        try (Reader in = new FileReader("exp1.txt")){
            readExp = TabulatedFunctions.readTabulatedFunction(in);
        } catch(IOException e) {
            System.out.println(e);
        }
        if(readExp != null) {
            boolean fl = false;
            for (int i=0; i< tabExp.getPointsCount();++i){
                if (tabExp.getFunctionValue(i) == readExp.getFunctionValue(i)) {
                    fl = true;
                }
                fl = false;
            }
            if(fl == true) {
                System.out.println("yes");
            }
            else{
                System.out.println("no");
            }
        }


    }
}