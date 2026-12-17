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
            Function f;
            double left, right, step;

            synchronized (task) {
                f = task.getFunction();
                if (f == null) {
                    --i;
                    continue;
                }
                left = task.getLeftX();
                right = task.getRightX();
                step = task.getStep();
            }

            double res = Functions.integrate(f, left, right, step);
            System.out.println("Result " + left + " " + right + " " + step + " " + res);
        }
    }
}
