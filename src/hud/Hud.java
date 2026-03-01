package hud;

// Processing
import processing.core.PImage;
import processing.core.PApplet;

// Fundouk
import world.World;
import animals.Animal;


// ================================ //
//                HUD               //
// ================================ //


public class Hud {
    World world;
    int width;

    // Icons
    private PImage rabbitIcon;
    private PImage carrotIcon;
    private PImage helpIcon;
    private PImage bubble;

    // Coordinates
    int startX1 = 25;
    int size = 25;
    int offsetText = 15;
    int spaceBetweenIcons = 50;
    int startX2 = startX1 + size + spaceBetweenIcons;
    int startY = 25;

    int helpButtonPosX;
    int helpButtonPosY = 25;
    int helpButtonSize = 20;

    // Events and timers
    private Boolean displayHelpBubble = false;
    private Boolean isAnimalSelected = false;
    private Animal animalSelected = null;
    private float infoBubbleTimer = 0.0f;
    private final float INFO_BUBBLE_DURATION = 5.0f;

    // CONSTRUCTOR

    public Hud(World world, int width) {
        this.world = world;
        this.width = width;
        this.helpButtonPosX = this.width - 75;

        rabbitIcon = world.getSprite("logo-rabbit");
        carrotIcon = world.getSprite("logo-carrot");
        helpIcon = world.getSprite("logo-help");
        bubble = world.getSprite("bubble");
    }

    // EVENTS

    public Boolean isMouseOverHelpButton(float x, float y) {
        float half = size / 2;
        return (x > helpButtonPosX - half && x < helpButtonPosX + half && y > helpButtonPosY - half && y < helpButtonPosY + half);
    }

    public void newAnimalSelected() { 
        isAnimalSelected = true;
        infoBubbleTimer = 0.0f;
    }
    
    // DISPLAY

    // --- Population

    private void displayPopulation(PApplet app) {
        app.image(rabbitIcon, startX1, startY, size, size);
        app.text(world.getPredatorsAlive(), startX1 + size + offsetText, startY + 20);
        app.image(carrotIcon, startX2, startY, size, size);
        app.text(world.getPreysAlive(), startX2 + size + offsetText, startY + 20);
    }

    // --- Help button

    private void displayHelpBubble(PApplet app) {
        app.push();
        app.imageMode(PApplet.CENTER);
        app.translate(helpButtonPosX, helpButtonPosY + 60);

        app.pushMatrix();
        app.scale(1, -1);
        app.image(bubble, 0, 0, 125, 90);
        app.popMatrix();

        app.fill(46, 19, 8);
        app.textSize(10);
        app.text("Left-click: Predator", -50, 0);
        app.text("Right-click: Prey", -50, 15);
        app.pop();
    }

    private void displayHelpButton(PApplet app) {
        app.pushStyle();
        app.imageMode(PApplet.CENTER);
        app.image(helpIcon, helpButtonPosX, helpButtonPosY, helpButtonSize, helpButtonSize);
        if (displayHelpBubble) displayHelpBubble(app);
        app.popStyle();
    }

    // --- Animal info

    private void handleInfoBubble(float dt) {
        infoBubbleTimer+=dt;
        if (infoBubbleTimer > INFO_BUBBLE_DURATION) {
            infoBubbleTimer = 0;
            isAnimalSelected = false;
            return;
        }
    }

    public void displayInfoBubble(PApplet app, float dt) {
        handleInfoBubble(dt);

        float bubbleX = animalSelected.getPosition().x;
        float bubbleY = animalSelected.getPosition().y - 100;
        float spaceBetweenInfo = 20;
        float idTextX = bubbleX - 70;
        float idTextY = bubbleY - 40;
        float ageTextY = idTextY + spaceBetweenInfo;
        float energyTextY = ageTextY + spaceBetweenInfo;
        float taskTextY = energyTextY + spaceBetweenInfo;
    
        app.push();
        app.imageMode(PApplet.CENTER);
        app.image(bubble, bubbleX, bubbleY, 200, 150);
        app.fill(46, 19, 8);
        app.textSize(10);
        app.text("ID : " + animalSelected.getID(), idTextX, idTextY);
        app.text("Age : " + animalSelected.getAge(), idTextX, ageTextY);
        app.text("Energy : " + animalSelected.getEnergy(), idTextX, energyTextY);
        app.text("Task : " + animalSelected.getCurrentTask(), idTextX, taskTextY);
        app.pop();
    }
    
    // --- Final display

    public void display(PApplet app, float dt) {
        displayPopulation(app);
        displayHelpButton(app);
        if (isAnimalSelected && animalSelected != null) displayInfoBubble(app, dt);
    }

    // SWITCHERS & SETTERS

    public void switchHelpBubble() { displayHelpBubble = !displayHelpBubble; }

    public void setAnimalSelected(Animal a) { animalSelected = a; }
}
