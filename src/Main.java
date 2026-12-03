public class Main {
    public static void main(String[] args) {
        Turtle jay = new Turtle();
        Turtle.bgcolor("black");
        jay.speed(0);


        jay.up();
        jay.home();
        jay.left(180);
        jay.forward(180);
        jay.right(90);
        jay.forward(380);
        jay.right(162);
        jay.down();

        jay.penColor("gold");
        jay.width(4);
        for (int i = 0; i < 5; i++) {
            jay.forward(15);
            jay.left(72);
            jay.forward(15);
            jay.right(144);
        }

        jay.penColor("white");
        jay.width(2);
        for(int i = 0; i < 20; i++){
            double snowX = -380 + Math.random() * 400;
            double snowY = Math.random() * 400;

            jay.up();
            jay.home();
            jay.forward(snowX);
            jay.left(90);
            jay.forward(snowY);
            jay.down();

            for (int j = 0; j < 6; j++){
                jay.forward(12);
                jay.left(45);
                jay.forward(5);
                jay.backward(5);
                jay.right(90);
                jay.forward(5);
                jay.backward(5);
                jay.left(45);
                jay.backward(12);
                jay.right(60);
            }
        }

        jay.width(2);
        jay.up();
        jay.home();
        jay.left(180);
        jay.forward(180);
        jay.right(90);
        jay.down();

        drawTree(jay, 11, 75);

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