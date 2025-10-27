import processing.core.*;

public class App extends PApplet {
    int circle1X = 400;
    int circle1Y = 300;
    int circle1Size = 200;
    int score = 0;

    boolean scoreable = true;

    public static void main(String[] args) {
        PApplet.main("App");
    }

    public void setup() {

        textSize(50);

    }

    public void settings() {
        size(800, 600);
    }

    public void draw() {
        background(100);
        circle(circle1X, circle1Y, circle1Size);
        // fill(255);
        text("Score: " + score, 580, 50);

        if (dist(circle1X, circle1Y, mouseX, mouseY) < circle1Size / 2) {
            if (scoreable == true) {
                score++;
                scoreable = false;
            }

        }else{
            scoreable =  true;
        }
    }

}
