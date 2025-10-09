package factory;

import model.*;
import java.lang.Exception;

public class ReptileFactory extends SpeciesFactory {

    @Override
    public Animal getAnimal(String type) throws Exception {
        if (Constants.Animals.Reptile.SNAKE.equals(type)) {
            return new Snake();
        } else if (Constants.Animals.Reptile.TURTOISE.equals(type)) {
            return new Tortoise();
        } else if (Constants.Animals.Reptile.CROCODILE.equals(type)) {
            return new Crocodile();
        } else {
            throw new Exception("Invalid animal exception!");
        }
    }
}