package factory;

import model.*;
import java.lang.Exception;

public class BirdFactory extends SpeciesFactory {

    @Override
    public Animal getAnimal(String type) throws Exception {
        if (Constants.Animals.Bird.PENGUIN.equals(type)) {
            return new Penguin();
        } else if (Constants.Animals.Bird.CRAW.equals(type)) {
            return new Crow();
        } else if (Constants.Animals.Bird.FLAMINGO.equals(type)) {
            return new Flamingo();
        } else {
            throw new Exception("Invalid animal exception!");
        }
    }
}