import functions.*;

public class Main {
    public static void main(String[] args) {
        TabulatedFunction f = new LinkedListTabulatedFunction(0, 4, new double[]{0, 1, 4, 9, 16});
        try {
            int i=0;
            while ( i<f.getPointsCount() -1){
                if(Math.abs(f.getPointY(i + 1) - f.getPointY(i)) > 1) {
                    f.addPoint(new FunctionPoint((f.getPointX(i+1) + f.getPointX(i) )/ 2,
                                             (f.getPointY(i+1) + f.getPointY(i) )/ 2));

                }
                else {
                    ++i;
                }
            }
        } catch (InappropriateFunctionPointException e) {
            System.out.println(e.getMessage());
        }
        for(int i=0;i<f.getPointsCount();i++){
            System.out.println(f.getPointX(i) + " " + f.getPointY(i));
        }
    }
}