 
package a4; 
 class Shape { 
    public double getArea() { 
        return 0.0;
    }
}  
 class Rectangle extends Shape { 
    private double length;
    private double width; 
    public Rectangle(double length, double width) { 
        this.length = length; 
        this.width = width;
    } 
    @Override 
    public double getArea() { 
        return length * width;
    }
} 
public class A4 { 
    public static void main(String[] args) { 
        Rectangle rectangle = new Rectangle(5.0, 30.0); 
        double area = rectangle.getArea();      
        System.out.println("The area of the rectangle is: " + area);
    }
} 