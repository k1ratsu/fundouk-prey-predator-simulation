package animals;

// Processing
import processing.core.PVector;


// ================================ //
//       TARGETABLE INTERFACE       //
// ================================ //


public interface Targetable {
    PVector getPosition();
    float getEnergy();
}
