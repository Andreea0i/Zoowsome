package factory;

import model.*;
import java.lang.Exception;

public class AquaticFactory extends SpeciesFactory {

    @Override
    public Animal getAnimal(String type) throws Exception {
        if (Constants.Animals.Aquatic.TUNA.equals(type)) {
            return new Tuna();
        } else if (Constants.Animals.Aquatic.SHARK.equals(type)) {
            return new Shark();
        } else if (Constants.Animals.Aquatic.GOLDFISH.equals(type)) {
            return new Goldfish();
        } else {
            throw new Exception("Invalid animal exception!");
        }
    }
}