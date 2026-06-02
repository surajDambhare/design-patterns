package DesignPatterns.StructuralDesignPattern.decoratordesignpattern;
// Component Interface: defines a common interface for Mario and all power-up decorators.
interface Character{
    String getAbilities();
}

// Concrete Component: Basic Mario character with no power-ups.
class Mario implements Character{

    @Override
    public String getAbilities() {
        return "Mario";
    }
}


// Abstract Decorator: CharacterDecorator "is-a" Character and "has-a" Character.
abstract class CharacterDecorator implements Character{
    protected Character character;

    public CharacterDecorator(Character character){
        this.character = character;
    }
}


// Concrete Decorator: Height-Increasing Power-Up.
class HeightUp extends CharacterDecorator{

    public HeightUp(Character character) {
        super(character);
    }

    @Override
    public String getAbilities() {
        return character.getAbilities() + " with HeightUp!";
    }
}

// Concrete Decorator: Gun Shooting Power-Up.
class GunPowerUp extends CharacterDecorator{

    public GunPowerUp(Character character) {
        super(character);
    }

    @Override
    public String getAbilities() {
        return character.getAbilities() + " with Gun!";
    }
}

// Concrete Decorator: Star Power-Up (temporary ability).
class StartPowerUp extends CharacterDecorator{

    public StartPowerUp(Character character) {
        super(character);
    }

    @Override
    public String getAbilities() {
        return character.getAbilities() + " with Start Power (Limited Time)!";
    }
}
public class DecoratorDesignPattern {

    public static void main(String[] args) {
        // Create a basic Mario character.
         Character mario = new Mario();
         System.out.println("Basic Character : " + mario.getAbilities());

        // Decorate Mario with a HeightUp power-up.
          mario = new HeightUp(mario);
          System.out.println("After HeightUp : " + mario.getAbilities());

        // Decorate Mario further with a GunPowerUp.
          mario = new GunPowerUp(mario);
          System.out.println("After GunPowerUp : " + mario.getAbilities() );

        // Finally, add a StarPowerUp decoration.
          mario = new StartPowerUp(mario);
        System.out.println("After StartPowerUp : " + mario.getAbilities());
    }
}
