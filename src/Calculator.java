
public class Calculator {
	public int add(int a, int b) {
		return a+b;
	}
	public int multiply(int a, int b) {
		return a*b;
	}
	public int sub(int a, int b) {
		return a-b;
	}
	public double temperatureCelcius(double celcius) {
		double farenhight=(celcius * 9/5) + 32;
		return farenhight;
	}
}
