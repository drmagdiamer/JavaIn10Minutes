package course02.intro;

public class ex4 {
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
    for (int i = 0; i < 4; i++) {
      bob.forward(50);
      bob.stamp();
    }
  }
}
