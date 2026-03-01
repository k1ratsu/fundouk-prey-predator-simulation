package animals;

// Java
import java.util.ArrayList;

// Processing
import processing.core.PApplet;
import processing.core.PImage;
import processing.core.PVector;

// Fundouk
import world.World;



// ================================ //
//            PREY CLASS            //
// ================================ //



public class Prey extends Animal {

    // CONSTRUCTOR

    public Prey(PVector position) {
        super(position);
    }

    // ACTIONS
    
    protected PVector flee(ArrayList<Animal> animals) {
        PVector steer = new PVector(0, 0);
        int count = 0;

        for (Animal a : animals) {
            if (a instanceof Predator) {
                float d = PVector.dist(position, a.getPosition());
                if (d < SAFE_DISTANCE && d > 0) {
                    PVector diff = PVector.sub(position, a.position);
                    diff.normalize();
                    diff.div(d);
                    steer.add(diff);
                    count++;
                }
            } 
        }

        if (count > 0) {
            steer.div(count);
            steer.setMag(maxSpeed);
            steer.sub(velocity);
            steer.limit(maxForce);
        }

        return steer;
    }

    @Override
    protected void wander(World world, float dt) {
        handleWander(dt);

        PVector fleeForce = flee(world.getAnimals()).mult(FEAR_COEFF);
        PVector wanderForce = PVector.random2D();
        PVector totalSteer = PVector.add(fleeForce, wanderForce);

        velocity.add(totalSteer);
        velocity.limit(maxSpeed);
        position.add(PVector.mult(velocity, dt));
    }

    @Override
    protected Food findTarget(World world) {
        ArrayList<Food> food = world.getFood();
        float targetDist = Float.MAX_VALUE; 
        Food target = null;

        for (Food f : food) {
            float dist = PVector.dist(f.getPosition(), position);
            if (dist < targetDist) {
                target = f;
                targetDist = dist;
            }
        }
        return target;
    }

    // DISPLAY

    @Override
    protected void displayNormal(PApplet app, World world) {
        app.pushStyle();

        PImage spritesheet = world.getSprite("moving-carrot");

        int frames = 4;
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
        app.image(spritesheet, 0, 0, 20, 50, x1, y1, x2, y2);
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

        PImage spritesheet = world.getSprite("eating-carrot");

        int frames = 15;
        int frameWidth = spritesheet.width / frames;
        int frameHeight = spritesheet.height;

        int currentFrame = (int) PApplet.map(eatTimer, 0, EAT_DURATION, 0, frames);
        currentFrame = PApplet.constrain(currentFrame, 0, frames - 1);

        int x1 = frameWidth * currentFrame;
        int y1 = 0;
        int x2 = x1 + frameWidth;
        int y2 = frameHeight;

        app.pushMatrix();
        app.translate(position.x , position.y);
        app.imageMode(PApplet.CENTER);
        app.image(spritesheet, 0, 0, 25, 55, x1, y1, x2, y2);
        app.popMatrix();
        
        app.popStyle();
    }

    @Override
    protected void displayReproduce(PApplet app, World world) {
        app.pushStyle();

        PImage spritesheet = world.getSprite("reproducing-carrot");

        int frames = 17;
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
        app.image(spritesheet, 0, 0, 50, 50, x1, y1, x2, y2);
        app.popMatrix();

        app.popStyle();
    }

    @Override
    protected void displayDie(PApplet app, World world) {
        app.pushStyle();

        PImage spritesheet = world.getSprite("dying-carrot");

        int frames = 11;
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
        app.image(spritesheet, 0, 0, 24, 60, x1, y1, x2, y2);
        app.popMatrix();

        app.popStyle();
    }

}


