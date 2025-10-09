package factory;

import model.*;
import java.lang.Exception;

public class InsectFactory extends SpeciesFactory {

    @Override
    public Animal getAnimal(String type) throws Exception {
        if (Constants.Animals.Insect.BUTTERFLY.equals(type)) {
            return new Butterfly();
        } else if (Constants.Animals.Insect.SPIDER.equals(type)) {
            return new Spider();
        } else if (Constants.Animals.Insect.COCKROACH.equals(type)) {
            return new Cockroach();
        } else {
            throw new Exception("Invalid animal exception!");
        }
    }
}