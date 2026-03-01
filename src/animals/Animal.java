package animals;

// Java 
import java.util.Random;
import java.util.ArrayList;

// Processing
import processing.core.PApplet;
import processing.core.PVector;

// Fundouk
import world.World;



// ================================ //
//          ANIMAL CLASS            //
// ================================ //



abstract public class Animal implements Targetable {
    public enum AnimalTask {
        WANDER,
        HUNT,
        EAT,
        SEARCH_MATE,
        REPRODUCE,
        DIE
    }

    private static int idGenerator = 0;
    private static Random rand = new Random();

    // Constants for animal properties
    protected final float ENERGY_TO_HUNT = 30.0f;
    protected final int AGE_TO_REPRODUCE = 2;
    protected final float ENERGY_TO_REPRODUCE = 69.0f;
    protected final float DECISION_REPRO_DURATION = 15.0f;
    protected final float SAFE_DISTANCE = 100.0f;
    protected final float FEAR_COEFF = 1.5f;

    // Constants for animations durations
    protected final float WANDER_DURATION = 0.5f;
    protected final float EAT_DURATION = 1.2f;
    protected final float REPRO_DURATION = 1.5f;
    protected final float DEATH_DURATION = 0.8f;

    // Animal attributes
    protected int id;
    protected float reproduceProb;
    protected int age = 0;
    protected float energy = 100.0f; 
    protected float maxSpeed;
    protected float maxForce;
    protected AnimalTask currentTask = AnimalTask.WANDER;

    // Moving
    protected PVector position;
    protected PVector velocity = new PVector(0, 0);

    // Reproducing state
    protected Boolean isMother = false;
    protected float decisionReproTimer = 0.0f;

    // Timers
    private float updateAgeTimer = 0.0f;
    protected float wanderTimer = 0.0f;
    protected float eatTimer = 0.0f;
    protected float reproTimer = 0.0f;
    protected float deathTimer = 0.0f;

    // CONSTRUCTOR
        
    public Animal(PVector position) {
        this.id = idGenerator++;
        this.reproduceProb = rand.nextFloat();
        this.maxSpeed = 150 + (rand.nextFloat() - 0.5f) * 100;
        this.maxForce = 0.9f + (rand.nextFloat() - 0.3f);
        this.position = position;
    }

    // LIFECYCLE

    private void updateAge(float dt) {
        updateAgeTimer += dt;
        if (updateAgeTimer >= 60.0) {
            age++;
            updateAgeTimer = 0;
        }
    }

    protected void handleMetabolism(float dt) { 
        double basalCost = 0.5 * dt;
        double movementCost = maxSpeed * 0.005 * dt;
        energy -= (basalCost + movementCost);
    }

    // DECISIONS

    protected void decideNextTask() {
        if (energy <= 0) {
            currentTask = AnimalTask.DIE;
            return;
        }

        if (energy <= ENERGY_TO_HUNT) {
            currentTask = AnimalTask.HUNT;
            return;
        }

        if (age >= AGE_TO_REPRODUCE && energy >= ENERGY_TO_REPRODUCE && decisionReproTimer >= DECISION_REPRO_DURATION && reproduceProb <= rand.nextFloat()) {
            decisionReproTimer = 0.0f;
            currentTask = AnimalTask.SEARCH_MATE;
            return;
        } 

        currentTask = AnimalTask.WANDER;
    }

    // ACTIONS

    protected void wander(World world, float dt) {
        handleWander(dt);

        PVector steer = PVector.random2D();
        velocity.add(steer);
        velocity.limit(maxSpeed);
        position.add(PVector.mult(velocity, dt));
    }

    abstract protected Targetable findTarget(World world);

    protected void hunt(World world, float dt) {
        Targetable target = findTarget(world);
        if (target != null) {
            handleWander(dt);

            PVector desired = PVector.sub(target.getPosition(), position);
            PVector steer = PVector.sub(desired, velocity);
            steer.limit(maxForce);
            velocity.add(steer);
            velocity.limit(maxSpeed);
            position.add(PVector.mult(velocity, dt));

            // If on target
            if (PVector.dist(position, target.getPosition()) < 30) {
                if (target instanceof Prey) {
                    world.eat((Prey) target);
                }
                else if (target instanceof Food) {
                    world.eat((Food) target);
                }
                energy = Math.min(100.0f, energy + target.getEnergy());
                currentTask = AnimalTask.EAT;
            }
        }
        else {
            wander(world, dt);
        }
    }

    protected Animal findMate(World world) {
        ArrayList<Animal> allAnimals = world.getAnimals();
        float mateDist = Float.MAX_VALUE;
        Animal mate = null;

        for (Animal a : allAnimals) {
            if (a != this && a.getClass() == this.getClass() && a.getCurrentTask() == AnimalTask.SEARCH_MATE) {
                float dist = PVector.dist(a.getPosition(), position);
                if (dist < mateDist) {
                    mate = a;
                    mateDist = dist;
                }
            }
        }
        return mate;
    }

    protected void searchMate(World world, float dt) {
        Animal mate = findMate(world);
        if (mate != null) {
            handleWander(dt);

            PVector desired = PVector.sub(mate.getPosition(), position);
            PVector steer = PVector.sub(desired, velocity);
            steer.limit(maxForce);
            velocity.add(steer);
            velocity.limit(maxSpeed);
            position.add(PVector.mult(velocity, dt));

            // If on mate
            if (PVector.dist(position, mate.getPosition()) < 30) {
                energy /= 2;
                mate.setEnergy(mate.getEnergy() / 2);

                isMother = true;
                mate.isMother = false;

                currentTask = AnimalTask.REPRODUCE;
                mate.setCurrentTask(AnimalTask.REPRODUCE);
            }
        }
        else {
            wander(world, dt);
        }
    }

    protected void executeTask(World world, float dt) {
        switch(currentTask) {
            case WANDER: {
                wander(world, dt);
                break;
            }
            case HUNT: {
                hunt(world, dt);
                break;
            }
            case SEARCH_MATE: {
                searchMate(world, dt);
                break;
            }
            case DIE: {
                handleDeath(world, dt);
                break;
            }
            default: break;
        }
    }

    // TIMERS

    protected void handleWander(float dt) {
        wanderTimer += dt;
        if (wanderTimer >= WANDER_DURATION) {
            wanderTimer = 0.0f;
        } 
    }

    protected void handleEat(float dt) {
        eatTimer += dt;
        if (eatTimer >= EAT_DURATION) {
            eatTimer = 0.0f;
            currentTask = AnimalTask.WANDER;
        }
    }

    protected void handleReproduce(World world, float dt) {
        reproTimer += dt;
        if (reproTimer >= REPRO_DURATION) {
            if (isMother) {
                world.spawn(this);
            }
            reproTimer = 0.0f;
            currentTask = AnimalTask.WANDER;
        }
    }

    protected void handleDeath(World world, float dt) {
        deathTimer += dt;
        if (deathTimer >= DEATH_DURATION) {
            world.eat(this);
        }
    }   

    // UPDATE AND DISPLAY

    public void update(PApplet app, World world, float dt) {
        if (currentTask == AnimalTask.DIE || energy <= 0.0f) {
            currentTask = AnimalTask.DIE; 
            handleDeath(world, dt);
            return;
        }

        updateAge(dt);
        handleMetabolism(dt);

        switch (currentTask) {
            case HUNT: hunt(world, dt); break;
            case SEARCH_MATE: { 
                if (energy <= ENERGY_TO_HUNT) currentTask = AnimalTask.HUNT; 
                else searchMate(world, dt); 
                break;
            }
            case EAT: handleEat(dt); break;
            case REPRODUCE: handleReproduce(world, dt); break;
            default: {
                decisionReproTimer += dt;
                decideNextTask();
                executeTask(world, dt);
                edges(app);
                break;
            }
        }
    }

    abstract protected void displayNormal(PApplet app, World world);
    abstract protected void displayEat(PApplet app, World world);
    abstract protected void displayReproduce(PApplet app, World world);
    abstract protected void displayDie(PApplet app, World world);

    public void display(PApplet app, World world) {
        switch (currentTask) {            
            case EAT: {
                displayEat(app, world);
                break;
            }
            case REPRODUCE: {
                if (isMother) { displayReproduce(app, world); }
                break;
            }
            case DIE: {
                displayDie(app, world);
                break;
            }
            default: displayNormal(app, world);
        }
    }

    protected void edges(PApplet app) {
        if (position.x < 0) position.x = app.width;
        if (position.x > app.width) position.x = 0;
        if (position.y < 0) position.y = app.height;
        if (position.y > app.height) position.y = 0;
    }

    // GETTERS & SETTERS

    public float getSpeed() { return maxSpeed; }
    public PVector getPosition() { return position; }
    public int getAge() { return age; }
    public float getEnergy() { return energy; }
    public float getReproduceProb() { return reproduceProb; }
    public PVector getVelocity() { return velocity; }
    public AnimalTask getCurrentTask() { return currentTask; }
    public int getID() { return id; }

    public void setEnergy(float en) { energy = en; }
    public void setPosition(PVector pos) { position = pos; }
    public void setVelocity(PVector vel) { velocity = vel; }
    public void setCurrentTask(AnimalTask task) { currentTask = task; }
    public void setIsMother(Boolean isM) { isMother = isM; }
}


