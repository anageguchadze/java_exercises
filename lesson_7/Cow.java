public class Cow {
    String name;
    int age;
    int legs;

    public Cow(){
        legs = 4;
    }

    public static void main(String[] args) {
        Cow cow1 = new Cow();
        cow1.name = "Daisy";
        cow1.age = 3;
        System.out.println("The cow name is " + cow1.name + ". " + cow1.name + " is " + cow1.age + " years old. "
        + cow1.name + " has " + cow1.legs + " legs.");

        Cow cow2 = new Cow();
        cow2.name = "Clarabelle";
        cow2.age = 1;
        cow2.legs = 3;
        System.out.println("The cow name is " + cow2.name + ". " + cow2.name + " is " + cow2.age + " years old. "
                + cow2.name + " has " + cow2.legs + " legs.");
    }
}
