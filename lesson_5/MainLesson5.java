import java.util.Scanner;

public class MainLesson5 {
    public static void main(String[] args) {
        printTheThirdNumber();


    }

    static void printFirstName(){
        String name = "Ana";
        System.out.println("Hello " + name);
        printLastName();

    }

    static void printLastName(){
        String lastName = "Geguchadze";
        System.out.println(lastName);
    }

    static void printFirstName(String firstName){
        System.out.println("My name is " + firstName);
    }

    static void printAge(int age){
        System.out.println("I am " + age + " Years old.");
    }

    static void printNameAndAge(String name2, int age2){
        System.out.println("My name is " + name2 + " and I am " + age2 + " years old.");
    }

    static int printSum(int x, int y){
        return x + y;
    }

    static void takeLoan(int age){
        if (age < 20){
            System.out.println("You can't take loan. Min. age is 20. You are " + age + " years old.");
        }
        else if (age >= 20 && age <= 65){
            System.out.println("You can take loan.");
        }
        else {
            System.out.println("You can't take loan. Max. age is 65. You are " + age + " years old.");
        }
    }

    static String takeLoan2 (int age2){
        String result;
        if (age2 < 20){
            result = "You can't take loan. Min. age is 20. You are " + age2 + " years old.";
        }
        else if (age2 >= 20 && age2 <= 65){
            result = "You can take loan.";
        }
        else {
            result = "You can't take loan. Max. age is 65. You are " + age2 + " years old.";
        }
        return result;
    }

//    შევქმნათ void -იანი მეთოდი, რომელიც for -ით დაბეჭდავს ტექსტში არსებულ ყველა ასოს გარდა მეხუთე პოზიციაზე მდგომი
//ასოსი. მეთოდს დაარქვით skipTheFifthSymbol();

    static void skipTheFifthSymbol(String  symbol){
        for (int i = 0; i < symbol.length(); i++){
            if (i == 4){
                continue;
            }
            System.out.println(symbol.charAt(i));
        }
    }

//    შევქმნათ void -იანი მეთოდი, რომელიც while -ით დაბეჭდავს ყოველ მესამე ციფრს 0 დან 10 მდე.
// მეთოდს დაარქვით printTheThirdNumber()

    static void printTheThirdNumber(){
        int i = 0;
        while (i <= 10){
            System.out.println(i);
            i = i + 3;
        }
    }

}
