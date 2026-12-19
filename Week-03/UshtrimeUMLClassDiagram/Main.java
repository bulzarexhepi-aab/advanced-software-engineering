public class Main {
    public static void main(String[] args) {
        Rectangle r = new Rectangle("Red", 5, 3);
        Circle c = new Circle("Blue", 4);
        Square s = new Square("Green", 5);

        System.out.println(r.calculateArea());
        System.out.println(r.calculatePerimeter());

        System.out.println(c.calculateArea());
        System.out.println(c.calculatePerimeter());

        System.out.println(s.calculateArea());
        System.out.println(s.calculatePerimeter());
    }
}