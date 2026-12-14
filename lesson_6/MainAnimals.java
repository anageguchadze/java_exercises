public class MainAnimals {
    public static void main(String[] args) {
        Creature example1 = new Creature();
        example1.name = "Jelly Fish";
        example1.age = 6;

        Animal example2 = new Animal();
        example2.voice = "Meow";
        example2.legs = 4;

        Dog example3 = new Dog();
        example3.breed = "Beagle";
        example3.legs = 4;
        example3.voice = "Woof woof";

        System.out.println("Creature: " + example1.name + ". Age: " + example1.age + " \n" +
                "Dog breed: " + example3.breed + ". Dog says: " + example3.voice);
    }
}
