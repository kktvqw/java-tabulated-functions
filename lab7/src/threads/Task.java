package threads;

import functions.Function;

public class Task {
    private Function f;
    private double leftX, rightX, step;
    private int taskCount;

    public Function getFunction() {
        return f;
    }
    public void setFunction(Function func) {
        f = func;
    }

    public double getLeftX() {
        return leftX;
    }
    public void setLeftX(double l) {
        leftX = l;
    }

    public double getRightX() {
        return rightX;
    }
    public void setRightX(double r) {
        rightX = r;
    }

    public double getStep() {
        return step;
    }
    public void setStep(double s) {
        step = s;
    }

    public int getTaskCount() {
        return taskCount;
    }
    public void setTaskCount(int c) {
        taskCount = c;
    }

    public Task(int cnt) {
        taskCount = cnt;
    }
}
