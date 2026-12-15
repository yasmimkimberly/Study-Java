package rectangle;

public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height){
        this.height = height;
        this.width = width;
    }

    public double getWidth(){
        return width;
    }
    public double getHeight(){
        return height;
    }
    public void setWidth(double width){
        this.width = width;
    }
    public void setHeight(double height){
        this.height = height;
    }

    // metodos
    public double area(){
        double a = width * height ;
        return a;
    }
    public double perimeter(){
        double p = (width + width) + (height + height);
        return  p;
    }
    public double diagonal(){
        double d = (width*width) + (height*height);
        return Math.sqrt(d);
    }

    // toString

    public String toString(){
        return "Area =  " + area() + "  Perimeter = " + perimeter() + "  Diagonal = " + diagonal();
    }
}
