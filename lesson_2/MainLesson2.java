public class MainLesson2 {
    public static void main(String[] args) {
        String name = "Ana";
        String lastName = " Geguchadze";
        String fullName = name + lastName;
        System.out.println(name.concat(lastName));
        System.out.println(name + lastName);
        System.out.println(fullName);
        System.out.println("Ana");
        int length = fullName.length();
        System.out.println(length);
        System.out.println(fullName.toLowerCase());
        System.out.println(fullName.toUpperCase());
        System.out.println(fullName.indexOf("c"));

        String a = "lesson";
        String b = "example";
        System.out.println(a.equals(b));
        String b1 = "lesson";
        System.out.println(a.equals(b1));
        System.out.println(a == b1);

        String l = "30";
        int p = 14;
        String q = "20";
        System.out.println(l + p);
        System.out.println(l + q);

        System.out.println("I am \nSoftware Tester");

        int num = 12;
        int num2 = 24;
        int result = Math.max(num, num2);
        int minResult = Math.min(num, num2);
        System.out.println(result);
        System.out.println(minResult);

        // ამოცანა: სესხის აღება შესაძლებელია მინიმუმ 20 წლიდან,
        // შესაბამისად სესხის გაცემამდე უნდა მოხდეს მომხმარებლის ასაკის შემოწმება
        int minAge = 20;
        int currentAge = 18;

        if (currentAge < minAge) {
            System.out.println("No credit");
        } else {
            System.out.println("Take credit");
        }

        // ამოცანა:
        // თუ მომხარებლის ასაკი არის 6 - 18 ჩათვლით, შეუძლია აიღოს სკოლის მოსწავლის ბარათი
        // თუ მომხარებლის ასაკი არის 19 - 24 ჩათვლით, შეუძლია აიღოს სტუდენტის ბარათი
        // თუ მომხარებლის ასაკი არის 25 - 64 ჩათვლით, შეუძლია აიღოს ბიზნეს ბარათი
        // თუ მომხარებლის ასაკი არის > 64 შეუძლია აიღოს საპენსიო ბარათი
        // თუ მომხმარებელი არის 6 წლამდე ასაკის, მაშინ ვერ გახსნის ბარათს
        int customerAge = 5;

        if (customerAge >= 6 && customerAge <= 18) {
            System.out.println("School card");
        } else if (customerAge >= 19 && customerAge <= 24) {
            System.out.println("Students card");
        } else if (customerAge >= 25 && customerAge <= 64) {
            System.out.println("Business card");
        } else if (customerAge > 64) {
            System.out.println("Senior card");
        } else {
            System.out.println("No card");
        }

        // ამოცანა:
        // თუ სტუდენტი აიღებს მინიმუმ 70 ქულას, მას გადაეცემა C დონის სერთიფიკატი
        // თუ სტუდენტი აიღებს მინიმუმ 80 ქულას, მას გადაეცემა B დონის სერთიფიკატი
        // თუ სტუდენტი აიღებს მინიმუმ 90 ქულას, მას გადაეცემა A დონის სერთიფიკატი
        // თუ სტუდენტი აიღებს 70 ქულაზე ნაკლებს, მას არ გადაეცემა სერთიფიკატი
        int point = 100;

        if (point >= 70 && point < 80) {
            System.out.println("Certificate C");
        } else if (point >= 80 && point < 90) {
            System.out.println("Certificate B");
        } else if (point >= 90 && point <= 100) {
            System.out.println("Certificate A");
        } else if (point > 100) {
            System.out.println("Wrong input");
        } else {
            System.out.println("Your score is " + point + " points. You will not receive a certificate");
        }

        int legalAge = 18;
        int licenseAge = 17;

        String example = (licenseAge < legalAge) ? "No Driving License" : "Driving License";
        System.out.println(example);

        // switch statement
        char grade = 'a';

        switch (Character.toUpperCase(grade)) {
            case 'A':
                System.out.println("The best result");
                break;
            case 'B':
                System.out.println("An Average Result");
                break;
            case 'C':
                System.out.println("Low Result");
                break;
            default:
                System.out.println("The result is not satisfactory");
        }
    }
}