package course02.intro;

public class ex3 {
  public static void main(String[] args) {
    Turtle.bgcolor("lightblue");

    Turtle bob = new Turtle();
    // default background white

    // turtle,square, rectangle,triangle,arrow,circle
    bob.shape("turtle"); // default shape classic
    bob.fillColor("black"); // default color green
    bob.penColor("black"); // default pen color black
    bob.width(1); // default width 1
    bob.forward(150);
    bob.left(90);
    for (int i = 0; i < 10; i++) {
      if (i % 2 == 0) {
        bob.down();
      } else {
        bob.up();
      }
      bob.forward(10);
    }

    Turtle tom = new Turtle();
    tom.shape("turtle"); // default shape classic
    tom.fillColor("red"); // default color green
    tom.penColor("orange"); // default pen color black
    tom.width(5);
    tom.right(90);
    tom.forward(80);
  }
}
