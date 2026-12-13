public class MainClass {
    public static void main(String[] args) {
        Manual student1 = new Manual();
        student1.firstName = "Ana";
        student1.lastName = "Geguchadze";
        student1.age = 31;

        String name = student1.firstName;
        String lastName = student1.lastName;
        int age = student1.age;
        String finalScore = student1.finalScore();
        System.out.println("Student: " + name  + " " + lastName + ". \nStudent is " + age + " years old. \n" +
                "Final score: " + finalScore);

        Automation student2 = new Automation();
        student2.firstName = "John";
        student2.lastName = "Doe";
        student2.age = 28;

        String name2 = student2.firstName;
        String lastName2 = student2.lastName;
        int age2 = student2.age;
        String finalScore2 = student2.finalScore();
        System.out.println("\nStudent: " + name2  + " " + lastName2 + ". \nStudent is " + age2 + " years old. \n" +
                "Final score: " + finalScore2);
    }
}
