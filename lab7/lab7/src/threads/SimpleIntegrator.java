package threads;

import functions.Function;
import functions.Functions;

public class SimpleIntegrator implements Runnable {
    private Task task;
    public SimpleIntegrator(Task t) {
        task = t;
    }

    @Override
    public void run() {
        for (int i = 0; i < task.getTaskCount(); ++i) {
            Function func;
            double left, right, step;

            synchronized (task) {
                func = task.getFunction();
                if (func == null) continue;
                left = task.getLeftX();
                right = task.getRightX();
                step = task.getStep();
            }

            double res = Functions.integrate(func, left, right, step);
            System.out.println("Result " + left + " " + right + " " + step + " " + res);
        }
    }
}
