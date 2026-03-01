package animals;

// Java
import java.util.Random;

// Processing
import processing.core.PVector;
import processing.core.PApplet;
import processing.core.PImage;

// Fundouk
import world.World;



// ================================ //
//            FOOD CLASS            //
// ================================ //



public class Food implements Targetable {
    private static Random rand = new Random();

    private PVector position;
    float energy;

    // CONSTRUCTOR

    public Food(PVector position) {
        this.position = position;
        this.energy = 50.0f + (rand.nextFloat() - 0.5f) * 60;
    }

    // DISPLAY

    public void display(PApplet app, World world) {
        PImage img = world.getSprite("minerals");
        float size = PApplet.map(energy, 20, 80, 6, 16);
        app.image(img, position.x, position.y, size, size);
    }

    // GETTERS

    public PVector getPosition() { return position; }
    public float getEnergy() { return energy; }
}
