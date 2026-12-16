public class NewDogClass extends NewAnimalClass{
    public void printText(){
        super.printText();
        System.out.println("I am a dog.");
    }

    public static void main(String[] args) {
        NewDogClass newdog1 = new NewDogClass();
        newdog1.printText();
    }
}
