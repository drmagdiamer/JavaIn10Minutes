package course02.intro;

import java.awt.*;

public class ex2 {
  public static void main(String[] args) {
    Turtle bob = new Turtle();
    Turtle.bgcolor("lightblue"); // default background white

    // turtle,square, rectangle,triangle,arrow,circle
    bob.shape("turtle"); // default shape classic
    bob.fillColor("blue"); // default color green
    bob.penColor("red"); // default pen color black
    bob.width(3); // default width 1
    bob.forward(150);
    bob.left(90);
    bob.forward(75);
  }
}
