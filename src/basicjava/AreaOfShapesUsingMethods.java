package basicjava;

import oopspkg.AccessModifierPg;

public class AreaOfShapesUsingMethods extends AccessModifierPg{

	//method without return type and without parameters
	//area of circle
	public void areaCircle()
	{
		double r = 50;
		double arc = 3.14*r*r;
		System.out.println("The area of circle: "+arc);
	}
	
	//method without return type and with parameters
	//area of rectangle
	public void areaRec(int l, int b)
	{
		int a = l*b;
		System.out.println("The area of rectangle: "+a);
	}
	
	//method with return type and without parameters
	//area of triangle
	public double areaTri()
	{
		double b = 40, h = 30;
		double at = 0.5*b*h;
		return at;
	}
	
	//method with return type and with parameters
	//area of square
	public int areaSq(int a)
	{
		int areaSquare = a*a;
		return areaSquare;
	}
	
	public static void main(String[] args) {
		
		AreaOfShapesUsingMethods obj = new AreaOfShapesUsingMethods();
		
		obj.areaCircle();
		obj.areaRec(20, 40);
		double areaTr = obj.areaTri();
		System.out.println("The area of triangle: "+areaTr);
		System.out.println("The area of square: "+obj.areaSq(5));
		
		//just to check access modifiers works in different packages. 
		//no relations with above Area problem
		obj.pin = 1122;
		
		
	}

}
