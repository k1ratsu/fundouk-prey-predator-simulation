
// Processing
import processing.core.PApplet;
import processing.core.PFont;
import processing.core.PVector;
import processing.core.PImage;

// Fundouk
import animals.Animal;
import world.World;
import hud.Hud;


// ================================ //
//               MAIN               //
// ================================ //


public class Main extends PApplet {
    World world;
    Hud hud; 

    PImage backgroundImage;

    PFont font;

    public static void main(String[] args) {
        PApplet.main("Main");
    }

    public void settings() {
        size(1920, 1000, P2D);
        pixelDensity(1);
    }

    public void setup() {
        java.awt.Dimension screenSize = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - width) / 2;
        int y = (screenSize.height - height) / 2;
        surface.setLocation(x, y);

        frameRate(60);

        font = createFont("assets/font/MelonPop.ttf", 15);
        textFont(font);

        world = new World();
        world.loadAssets(this);
        backgroundImage = world.getSprite("full-grass");
        hud = new Hud(world, width);
    }

    public void draw() {
        image(backgroundImage, 0, 0, width, height);
        float dt = (frameRate < 10.0f) ? 1.0f/60.0f : 1.0f / frameRate; // Relative dt
        world.update(this, dt);
        hud.display(this, dt);
    }

    // ================================ //
    //              EVENTS              //
    // ================================ //

    public void mousePressed() {
        if (hud.isMouseOverHelpButton(mouseX, mouseY)) {
            hud.switchHelpBubble();
            return;
        }

        Animal a = world.getAnimalAt(mouseX, mouseY);
        if (a != null) {
            hud.setAnimalSelected(a);
            hud.newAnimalSelected();
            return;
        }   

        if (mouseButton == LEFT) {
            world.createPredator(new PVector(mouseX, mouseY));
        }
        else if (mouseButton == RIGHT) {
            world.createPrey(new PVector(mouseX, mouseY));
        }
    }
}

