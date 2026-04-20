class ShapePoly {
    void draw() {
        System.out.println("Drawing shape");
    }
}

class CirclePoly extends ShapePoly {
    void draw() {
        System.out.println("Drawing circle");
    }
}

class RectanglePoly extends ShapePoly {
    void draw() {
        System.out.println("Drawing rectangle");
    }
}

public class ShapePoly1 {
    public static void main(String[] args) {

        ShapePoly s;   

        s = new CirclePoly();   
        s.draw();

        s = new RectanglePoly();  
        s.draw();
    }
}