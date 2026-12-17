import functions.*;
import functions.basic.*;
import threads.*;

public class Main {
    public static void main(String[] args) {
        Function exp = new Exp();
        double th = Math.E - 1;
        double[] steps = {0.1, 0.01, 0.001, 0.0005, 0.0001};
        for (double s : steps) {
            double res = Functions.integrate(exp, 0, 1, s);
            //System.out.println(s + " " + res + " " + Math.abs(res - th));
        }

        //nonThread();
        simpleThreads();
        //complicatedThreads();
    }

    public static void nonThread() {
        Task t = new Task(50);
        for (int i = 0; i < t.getTaskCount(); ++i) {
            t.setFunction(new Log(1 + Math.random() * 9));
            t.setLeftX((1 - Math.random()) * 100);
            t.setRightX(100 + Math.random() * 100);
            t.setStep(1 - Math.random());

            System.out.println("Source " + t.getLeftX() + " " + t.getRightX() + " " + t.getStep());
            double res = Functions.integrate(t.getFunction(), t.getLeftX(), t.getRightX(), t.getStep());
            System.out.println("Result " + t.getLeftX() + " " + t.getRightX() + " " + t.getStep() + " " + res);
        }
    }

    public static void simpleThreads() {
        Task t = new Task(100);
        Thread generator = new Thread(new SimpleGenerator(t));
        Thread integrator = new Thread(new SimpleIntegrator(t));

        generator.start();
        integrator.start();
    }

    public static void complicatedThreads() {
        Task task = new Task(100);
        Semaphore semaphore = new Semaphore();
        Generator generator = new Generator(task, semaphore);
        Integrator integrator = new Integrator(task, semaphore);

        // generator.setPriority(Thread.MAX_PRIORITY);
        // integrator.setPriority(Thread.MIN_PRIORITY);

        generator.start();
        integrator.start();

        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        generator.interrupt();
        integrator.interrupt();
    }
}