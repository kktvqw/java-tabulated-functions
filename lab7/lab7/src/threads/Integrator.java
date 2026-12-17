package threads;

import functions.Function;
import functions.Functions;

public class Integrator extends Thread {
    private Task task;
    private Semaphore semaphore;

    public Integrator(Task task, Semaphore semaphore) {
        this.task = task;
        this.semaphore = semaphore;
    }

    @Override
    public void run() {
        for (int i = 0; i < task.getTaskCount() && !isInterrupted(); ++i) {
            Function func;
            double left, right, step;

            try {
                semaphore.beginRead();
                try {
                    func  = task.getFunction();
                    left  = task.getLeftX();
                    right = task.getRightX();
                    step  = task.getStep();

                    double res = Functions.integrate(func, left, right, step);
                    System.out.println("Result " + left + " " + right + " " + step + " " + res);
                } finally {
                    semaphore.endRead();
                }
            } catch (InterruptedException e) {
                System.out.println("Интегратор прерван");
                return;
            }
        }
    }
}