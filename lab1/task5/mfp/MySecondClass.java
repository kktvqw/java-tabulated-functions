package mfp;

public class MySecondClass {
	private int a;
	private int b;
	
	public int get1() {
    		return a;
	}

	public void set1(int value) {
    		a = value;
	}

	public int get2() {
    		return b;
	}

	public void set2(int value) {
    		b = value;
	}
	
	public MySecondClass(int a, int b) {
    		this.a = a;
    		this.b = b;
	}

	public int multiply() {
		return a * b;
	}
}