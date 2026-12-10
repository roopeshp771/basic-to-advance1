 class Shape {
    void draw(){
        System.out.println("Drawing a shape");
    }
}
class Circle extends Shape{
    void draw(){
        System.out.println("Drawing a Circle");
    }
}
class Square extends Shape{
    void draw(){
        System.out.println("Drawing a Square");
    }
}
public class Main{
    public static void main(String[] args) {
        Shape s;
        s = new Shape();
        s.draw();
        s = new Circle();
        s.draw();
        s = new Square();
        s.draw();
    }
}
