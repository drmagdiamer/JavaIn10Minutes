package course02.intro;

public class ex5 {
  public static void main(String[] args) {
    Turtle.bgcolor("lightblue");

    Turtle bob = new Turtle();
    // default background white

    // turtle,square, rectangle,triangle,arrow,circle
    bob.shape("turtle"); // default shape classic
    bob.fillColor("black"); // default color green
    bob.penColor("black"); // default pen color black
    bob.width(1);
    bob.up();
    for (int i = 0; i < 10; i++) {
      bob.left(36);
      bob.forward(100);
      bob.stamp();
      bob.left(180);
      bob.forward(100);
      bob.left(180);
    }
  }
}
