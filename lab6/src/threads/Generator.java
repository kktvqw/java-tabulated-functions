package threads;

import functions.Function;
import functions.basic.Log;

public class Generator extends Thread {
    private Task task;
    private Semaphore semaphore;

    public Generator(Task t, Semaphore s) {
        task = t;
        semaphore = s;
    }

    @Override
    public void run() {
        for (int i = 0; i < task.getTaskCount(); ++i) {
            Function func = new Log(1 + Math.random() * 9);
            double left = (1 - Math.random()) * 100;
            double right = 100 + Math.random() * 100;
            double step = 1 - Math.random();

            try {
                semaphore.beginWrite();
                try {
                    task.setFunction(func);
                    task.setLeftX(left);
                    task.setRightX(right);
                    task.setStep(step);

                    System.out.println("Source " + left + " " + right + " " + step);
                }
                finally {
                    semaphore.endWrite();
                }
            } catch (InterruptedException e) {
                System.out.println("Генератор прерван");
                return;
            }
        }
    }
}