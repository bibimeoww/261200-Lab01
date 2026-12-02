public class Main {
    public static void main(String[] args) {
        Turtle joshua = new Turtle();
        Turtle.bgcolor("black");
        joshua.speed(0);
        joshua.width(2);


        joshua.up();
        joshua.home();
        joshua.left(180);
        joshua.forward(180);
        joshua.right(90);
        joshua.forward(380);
        joshua.right(162);
        joshua.down();

        joshua.penColor("gold");
        for (int i = 0; i < 5; i++) {
            joshua.forward(15);
            joshua.left(72);
            joshua.forward(15);
            joshua.right(144);
        }


        joshua.up();
        joshua.home();
        joshua.left(180);
        joshua.forward(180);
        joshua.right(90);
        joshua.down();

        drawTree(joshua, 11, 75);
    }


    public static void drawTree(Turtle t, int depth, double length) {
        if (depth <= 0) {
            return;
        }

        t.penColor("green");
        t.forward(length);
        drawTree(t, depth - 1, length * 0.8);

        t.right(120);
        drawTree(t, depth - 3, length * 0.5);


        if (Math.random() < 0.08) {
            if (Math.random() < 0.5) {
                t.penColor("red");
            } else {
                t.penColor("gold");
            }

            for (int i = 0; i < 12; i++) {
                t.forward(2);
                t.left(30);
            }
            t.penColor("green");
        }

        t.right(120);
        drawTree(t, depth - 3, length * 0.5);

        t.right(120);
        t.backward(length);
    }
}