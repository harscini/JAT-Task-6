package task6;
import java.util.Scanner;
public class Circle {
	double radius;
	
	public Circle() {
		this.radius = 0.0;
	}
	public Circle(double radius) {
		this.radius = radius;
	}
	
	public double calculateCircumference() {
		return 2 * Math.PI * radius;
	}
	
	public static void main(String args[]) {
		Circle circle1 = new Circle();
		System.out.println("Circumference of circle1:" + circle1.calculateCircumference());
		
		Circle circle2 = new Circle(5.0);
		System.out.println("Circumference of circle2:" + circle2.calculateCircumference());
		
	}

}
