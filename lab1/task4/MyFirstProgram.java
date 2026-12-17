class MyFirstClass {
	public static void main(String[] s) {
        	MySecondClass o = new MySecondClass(0, 0);
        	int i, j;
        	for (i = 1; i <= 8; i++) {
            		for (j = 1; j <= 8; j++) {
                		o.set1(i);
                		o.set2(j);
                		System.out.print(o.multiply());
                		System.out.print(" ");
            		}
           		System.out.println();
        	}
    	}
}

class MySecondClass {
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