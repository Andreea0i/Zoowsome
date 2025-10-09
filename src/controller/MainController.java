package controller;
import factory.AnimalFactory;
import factory.SpeciesFactory;
import model.*;


public class MainController {
    public static void main(String[] args) throws Exception {
        AnimalFactory abstractFactory = new AnimalFactory();

        //mammal
        SpeciesFactory mammalSpeciesFactory = abstractFactory.getSpeciesFactory(Constants.Species.MAMMALS);
        Animal cow = mammalSpeciesFactory.getAnimal(Constants.Animals.Mammal.TIGER);
        System.out.printf("Mammal: " + cow.getName() + " has " + cow.getNrOfLegs() + " legs\n");

        Mammal mammalCow = (Mammal) cow;
        System.out.println(" Body temperature: " + mammalCow.getNormalBodyTemp());

        //reptile
        SpeciesFactory reptileFactory=abstractFactory.getSpeciesFactory(Constants.Species.REPTILES);
        Animal crocodile= reptileFactory.getAnimal(Constants.Animals.Reptile.CROCODILE);
        System.out.printf("Reptile: " +crocodile.getName() + " has " + crocodile.getNrOfLegs() + " legs\n ");

        Reptile r= (Reptile) crocodile;
        System.out.println(" Lays eggs? "+ r.getLaysEggs());

        //bird
        SpeciesFactory birdFactory = abstractFactory.getSpeciesFactory(Constants.Species.BIRDS);
        Animal penguin= birdFactory.getAnimal(Constants.Animals.Bird.PENGUIN);
        System.out.printf("Bird: " + penguin.getName() +" has " + penguin.getNrOfLegs() + " legs\n ");

        Bird b= (Bird) penguin;
        System.out.println(" Does it migrate? " + b.getMigrates());

        // aquatic
        SpeciesFactory aquaticFactory = abstractFactory.getSpeciesFactory(Constants.Species.AQUATICS);
        Animal shark = aquaticFactory.getAnimal(Constants.Animals.Aquatic.SHARK);
        System.out.println("Aquatic: " + shark.getName() + " has " + shark.getNrOfLegs() + " legs\n");

        Aquatic a =(Aquatic) shark;
        System.out.println(" Average swim depth " + a.getAvgSwimDepth());

        // insect
        SpeciesFactory insectFactory = abstractFactory.getSpeciesFactory(Constants.Species.INSECTS);
        Animal spider = insectFactory.getAnimal(Constants.Animals.Insect.SPIDER);
        System.out.println("Insect: " + spider.getName() + " has " + spider.getNrOfLegs() + " legs.");

        Insect i = (Insect) spider;
        System.out.println(" Is dangerous? " + i.isDangerous());
    }
}