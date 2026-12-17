package threads;

import functions.Function;
import functions.basic.Log;

public class SimpleGenerator implements Runnable {
    private Task task;
    public SimpleGenerator(Task t) {
        task = t;
    }

    @Override
    public void run() {
        for (int i = 0; i < task.getTaskCount(); ++i) {
            Function f = new Log(1 + Math.random() * 9);
            double left = (1 - Math.random()) * 100;
            double right = 100 + Math.random() * 100;
            double step = 1 - Math.random();

            synchronized (task) {
                task.setFunction(f);
                task.setLeftX(left);
                task.setRightX(right);
                task.setStep(step);
                System.out.println("Source " + left + " " + right + " " + step);
            }
        }
    }
}
