public class TestClass extends MainLesson7 {
    MainLesson7 test1 = new MainLesson7() {
        @Override
        void printLastName() {
            System.out.println("My Last Name is Geguchadze");
        }
    };

    @Override
    void printLastName() {
        System.out.println("My Last Name is Geguchadze");
    }

    public static void main(String[] args) {
        TestClass test2 = new TestClass();
        test2.test1.printName();
        test2.printLastName();
    }

}
