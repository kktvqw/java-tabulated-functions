import functions.FunctionPoint;
import functions.TabulatedFunction;

public class Main {
    public static void main(String[] args) {
        // табулируем y = x^2 на отрезке [0; 4] по пяти точкам
        double[] values = {0, 1, 4, 9, 16};
        TabulatedFunction f = new TabulatedFunction(0, 4, values);

        System.out.println("Исходная функция (y = x^2):");
        printFunction(f);

        System.out.println("\nЗначения с шагом 0.5 (от -1 до 5):");
        printValues(f);

        System.out.println("\n--- Меняем точку с индексом 2 на (2; 100) ---");
        f.setPoint(2, new FunctionPoint(2, 100));
        printFunction(f);
        printValues(f);

        System.out.println("\n--- Пробуем заменить точку 2 на (10; 0) ---");
        f.setPoint(2, new FunctionPoint(10, 0));
        System.out.println("Замена не должна произойти: x вне интервала соседей");
        printFunction(f);

        System.out.println("\n--- Добавляем точку (2.5; 6.25) ---");
        f.addPoint(new FunctionPoint(2.5, 6.25));
        printFunction(f);
        printValues(f);

        System.out.println("\n--- Удаляем точку с индексом 0 ---");
        f.deletePoint(0);
        printFunction(f);
        printValues(f);
    }

    private static void printFunction(TabulatedFunction f) {
        System.out.print("Точки (" + f.getPointsCount() + "): ");
        for (int i = 0; i < f.getPointsCount(); i++) {
            System.out.printf("(%.2f; %.2f) ", f.getPointX(i), f.getPointY(i));
        }
        System.out.printf("%nОбласть определения: [%.2f; %.2f]%n",
                f.getLeftDomainBorder(), f.getRightDomainBorder());
    }

    private static void printValues(TabulatedFunction f) {
        for (double x = -1; x <= 5.001; x += 0.5) {
            System.out.printf("f(%.2f) = %.4f%n", x, f.getFunctionValue(x));
        }
    }
}
