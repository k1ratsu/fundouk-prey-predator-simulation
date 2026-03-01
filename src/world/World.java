package world;

// Java
import java.util.ArrayList;
import java.util.HashMap;

// Processing
import processing.core.PImage;
import processing.core.PApplet;
import processing.core.PVector;

// Fundouk
import animals.Animal;
import animals.Food;
import animals.Predator;
import animals.Prey;




// ================================ //
//           WORLD CLASS            //
// ================================ //



public class World {
    // HUD parameters
    private final float DISTANCE_CLICK = 20;

    // World stats
    private int preysAlive = 0;
    private int predatorsAlive = 0;

    // Animals
    private ArrayList<Animal> animalsList;
    private ArrayList<Food> foodList;
    private ArrayList<Animal> animalsToAdd;
    private ArrayList<Animal> animalsToRemove;
    private ArrayList<Food> foodToRemove;

    // Sprites
    private HashMap<String, PImage> sprites = new HashMap<>();

    // CONSTRUCTOR 

    public World() {
        animalsList = new ArrayList<>();
        foodList = new ArrayList<>();
        animalsToAdd = new ArrayList<>();
        animalsToRemove = new ArrayList<>();
        foodToRemove = new ArrayList<>();
    }

    // HANDLE ASSETS

    public void loadAssets(PApplet app) {
        // World
        sprites.put("full-grass", app.loadImage("assets/sprites/background/full-grass.png"));
        sprites.put("minerals", app.loadImage("assets/sprites/food/minerals.png"));

        // Predator
        sprites.put("moving-rabbit", app.loadImage("assets/sprites/predator/moving-rabbit.png"));
        sprites.put("eating-rabbit", app.loadImage("assets/sprites/predator/eating-rabbit.png"));
        sprites.put("reproducing-rabbit", app.loadImage("assets/sprites/predator/reproducing-rabbit.png"));
        sprites.put("dying-rabbit", app.loadImage("assets/sprites/predator/dying-rabbit.png"));

        // Prey
        sprites.put("moving-carrot", app.loadImage("assets/sprites/prey/moving-carrot.png"));
        sprites.put("eating-carrot", app.loadImage("assets/sprites/prey/eating-carrot.png"));
        sprites.put("reproducing-carrot", app.loadImage("assets/sprites/prey/reproducing-carrot.png"));
        sprites.put("dying-carrot", app.loadImage("assets/sprites/prey/dying-carrot.png"));

        // Hud
        sprites.put("logo-rabbit", app.loadImage("assets/hud/logo-rabbit.png"));
        sprites.put("logo-carrot", app.loadImage("assets/hud/logo-carrot.png"));
        sprites.put("logo-help", app.loadImage("assets/hud/tuto.png"));
        sprites.put("bubble", app.loadImage("assets/hud/bubble.png"));
    }

    public PImage getSprite(String name) {
        return sprites.get(name);
    }

    // MANAGE ENTITIES

    public void createPrey(PVector pos) {
        animalsToAdd.add(new Prey(pos));
    }

    public void createPredator(PVector pos) {
        animalsToAdd.add(new Predator(pos));
    }

    public void spawn(Animal a) {
        if (a instanceof Prey) createPrey(a.getPosition().copy());
        else if (a instanceof Predator) createPredator(a.getPosition().copy());
    }

    public void addFood(Food f) { foodList.add(f); }

    public Animal getAnimalAt(float x, float y) {
        PVector click = new PVector(x, y);
        float minDist = Float.MAX_VALUE;
        Animal animalSelected = null;

        for (Animal a : animalsList) {
            float dist = PVector.dist(click, a.getPosition());
            if (dist < DISTANCE_CLICK && dist < minDist) {
                minDist = dist;
                animalSelected = a;
            }
        }

        return animalSelected;
    }

    public void eat(Animal a) { animalsToRemove.add(a); }
    public void eat(Food f) { foodToRemove.add(f); }

    // UPDATE

    private void updateStats() {
        preysAlive = 0;
        predatorsAlive = 0;
        for (Animal a : animalsList) {
            if (a instanceof Prey) preysAlive++;
            else if (a instanceof Predator) predatorsAlive++;
        }
    }

    public void update(PApplet app, float dt) {
        // Maintain food quota
        if (foodList.size() < 20) {
            PVector randomPos = new PVector(app.random(app.width), app.random(app.height));
            addFood(new Food(randomPos));
        }

        // Display food
        for (Food f : foodList) {
            f.display(app, this);
        }

        // Update and display animals
        for (Animal a : animalsList) {
            a.update(app, this, dt);
            a.display(app, this);
        }
    
        // Update lists
        if (!animalsToAdd.isEmpty()) {
            animalsList.addAll(animalsToAdd);
            animalsToAdd.clear();
        }
        if (!animalsToRemove.isEmpty()) {
            animalsList.removeAll(animalsToRemove);
            animalsToRemove.clear();
        }
        if (!foodToRemove.isEmpty()) {
            foodList.removeAll(foodToRemove);
            foodToRemove.clear();
        }

        // Update animals stats
        updateStats();
    }

    // GETTERS

    public ArrayList<Animal> getAnimals() { return animalsList; }
    public ArrayList<Food> getFood() { return foodList; }
    public int getPreysAlive() { return preysAlive; }
    public int getPredatorsAlive() { return predatorsAlive; }

}
