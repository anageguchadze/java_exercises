public class Customer {
    private String name;
    private int age;
    private double salary;

    public void setAge(int age) {
        if (age >= 20 && age <= 65) {
            this.age = age;
            System.out.println("You are " + age + " years old. You can take a credit.");
        } else {
            System.out.println("You are " + age + " years old. You can not take a credit.");
        }
    }

    public static void main(String[] args) {
        Customer customer = new Customer();
        customer.setAge(30);
        customer.setAge(18);
    }
}