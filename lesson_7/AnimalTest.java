abstract public class AnimalTest {
    void eat(){
        System.out.println("All animals need food.");
    }
    abstract void makeSound();

    public static void main(String[] args) {
        CatTest cat1 = new CatTest();
        cat1.makeSound();
        cat1.eat();
    }


}
