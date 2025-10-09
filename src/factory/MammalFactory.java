package factory;

import model.*;
//import model.Constants.Animals.Mammals;

public class MammalFactory extends SpeciesFactory {

    @Override
    public Animal getAnimal(String type)throws Exception{
        if (Constants.Animals.Mammal.TIGER.equals(type)) {
            return new Tiger();
        }else if (Constants.Animals.Mammal.MONKEY.equals(type)) {
            return new Monkey();
        } else if (Constants.Animals.Mammal.COW.equals(type)) {
            return new Cow();
            }else{
            throw new Exception("Invalid animal exception!");
        }
    }
}
