public class MainLesson6 {
//    int x;
//    int y;
//
//    public static void main(String[] args) {
//        int z;
//
//        MainLesson6 obj1 = new MainLesson6();
//        obj1.x = 10;
//        obj1.y = 20;
//
//        System.out.println(obj1.x + obj1.y);
//    }

    static void printFirstName(String name){
        System.out.println("My name is " + name);
    }

    void printLastName(String lastName){
        System.out.println("My last name is "+ lastName);
    }

    public static void main(String[] args) {
        printFirstName("Ana");

        MainLesson6 personLastName = new MainLesson6();
        personLastName.printLastName("Geguchadze");

    }



}

