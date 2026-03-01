package animals;

// Java
import java.util.ArrayList;

// Processing
import processing.core.PApplet;
import processing.core.PVector;
import processing.core.PImage;

// Fundouk
import world.World;




// ================================ //
//          PREDATOR CLASS          //
// ================================ //


public class Predator extends Animal {

    // CONSTRUCTOR 

    public Predator(PVector position) {
        super(position);
    }

    // ACTIONS

    @Override
    protected Animal findTarget(World world) {
        ArrayList<Animal> allAnimals = world.getAnimals();
        float targetDist = Float.MAX_VALUE; 
        Animal target = null;

        for (Animal a : allAnimals) {
            if (a instanceof Prey) {
                float dist = PVector.dist(a.getPosition(), position);
                if (dist < targetDist) {
                    target = a;
                    targetDist = dist;
                }
            }
        }
        return target;
    }

    // DISPLAY

    @Override
    protected void displayNormal(PApplet app, World world) {
        app.pushStyle();

        PImage spritesheet = world.getSprite("moving-rabbit");

        int frames = 8;
        int frameWidth = spritesheet.width / frames;
        int frameHeight = spritesheet.height;

        int currentFrame = (int) PApplet.map(wanderTimer, 0, WANDER_DURATION, 0, frames);
        currentFrame = PApplet.constrain(currentFrame, 0, frames - 1);

        int x1 = currentFrame * frameWidth;
        int y1 = 0;
        int x2 = x1 + frameWidth;
        int y2 = frameHeight;

        app.pushMatrix();
        app.translate(position.x, position.y);

        float angle = velocity.heading();
        app.rotate(angle + PApplet.PI);
        if (angle > -PApplet.HALF_PI && angle < PApplet.HALF_PI) {
            app.scale(1, -1);
        }

        app.imageMode(PApplet.CENTER);
        app.image(spritesheet, 0, 0, 60, 60, x1, y1, x2, y2);
        app.popMatrix();

        
        app.fill(255);
        app.textSize(12);
        app.text(currentTask.toString(), position.x, position.y - 50);
        app.text(energy, position.x, position.y + 50);
        app.text(age, position.x, position.y + 70);
        
        
        app.popStyle();
    }

    @Override
    protected void displayEat(PApplet app, World world) {
        app.pushStyle();

        PImage spritesheet = world.getSprite("eating-rabbit");

        int frames = 11;
        int frameWidth = spritesheet.width / frames;
        int frameHeight = spritesheet.height;

        int currentFrame = (int) PApplet.map(eatTimer, 0, EAT_DURATION, 0, frames);
        currentFrame = PApplet.constrain(currentFrame, 0, frames - 1);

        int x1 = currentFrame * frameWidth;
        int y1 = 0;
        int x2 = x1 + frameWidth;
        int y2 = frameHeight;

        app.pushMatrix();
        app.translate(position.x, position.y);
        app.imageMode(PApplet.CENTER);
        app.image(spritesheet, 0, 0, 35, 70, x1, y1, x2, y2);
        app.popMatrix();

        app.popStyle();
    }

    @Override
    protected void displayReproduce(PApplet app, World world) {
        app.pushStyle();

        PImage spritesheet = world.getSprite("reproducing-rabbit");

        int frames = 11;
        int frameWidth = spritesheet.width / frames;
        int frameHeight = spritesheet.height;

        int currentFrame = (int) PApplet.map(reproTimer, 0, REPRO_DURATION, 0, frames);
        currentFrame = PApplet.constrain(currentFrame, 0, frames - 1);

        int x1 = currentFrame * frameWidth;
        int y1 = 0;
        int x2 = x1 + frameWidth;
        int y2 = frameHeight;

        app.pushMatrix();
        app.translate(position.x, position.y);
        app.imageMode(PApplet.CENTER);
        app.image(spritesheet, 0, 0, 100, 50, x1, y1, x2, y2); 
        app.popMatrix();

        app.popStyle();
    }

    @Override
    protected void displayDie(PApplet app, World world) {
        app.pushStyle();

        PImage spritesheet = world.getSprite("dying-rabbit");

        int frames = 8;
        int frameWidth = spritesheet.width / frames;
        int frameHeight = spritesheet.height;

        int currentFrame = (int) PApplet.map(deathTimer, 0, DEATH_DURATION, 0, frames);
        currentFrame = PApplet.constrain(currentFrame, 0, frames - 1);

        int x1 = currentFrame * frameWidth;
        int y1 = 0;
        int x2 = x1 + frameWidth;
        int y2 = frameHeight;

        app.pushMatrix();
        app.translate(position.x, position.y);
        app.imageMode(PApplet.CENTER);
        app.image(spritesheet, 0, 0, 90, 90, x1, y1, x2, y2);
        app.popMatrix();

        app.popStyle();
    }    
}
