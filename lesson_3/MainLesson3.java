//import java.util.Scanner;
//
////public class MainLesson3 {
////    public static void main(String[] args) {
////        String name = "Ana";
////        for (int i=0; i < name.length(); i++){
////            System.out.println(name.charAt(i));
////        }
////
////        for(int i = 0; i <= 5; i++){
////            System.out.println(i);
////        }
////
////        for(int i = 0; i <= 100; i++){
////            if(i % 2 == 0){
////                System.out.println(i);
////            }
////        }
//
////        int i = 0;
////        for (; i <= 10; i++){
////            System.out.println(i);
////        }
////        System.out.println(i);
//
////        int i;
////        for (i = 2; i <= 10; i = i + 2) {
////            System.out.println(i);
////        }
////        System.out.println(i);
//
////          for (int i = 10; i >= 0; i--) {
////            System.out.println(i);
////          }
//        //პირველი ციკლი მინდა დატრიალდეს 3 ჯერ, შიგნით არსებული მეორე ციკლი კი 5 ჯერ.
//
////        for (int i = 1; i <= 3; i++){
////            System.out.println("i = " + i);
////            for (int j = 1; j <= 5; j++){
////                System.out.println("  j = " + j);
////            }
////        }
//        //მაგალითად, როდესაც i -ს მნიშვნელობა უნაშთოდ გაიყოფა 3 ზეც და 5 ზეც, შეწყდეს ციკლი
////        for (int i = 1; i <= 20; i++){
////            if(i % 3 == 0 && i % 5 == 0)
////                break; System.out.println(i);
////
////        }
//
////        როდესაც მნიშვნელობა გახდება 3 -ის ტოლი ციკლი გაგრძელდეს ანუ გადავიდეს მომდევნო იტერაციაზე.
//
////        for (int i = 0; i <= 10; i++){
////            if (i == 3) continue;
////            System.out.println(i);
////        }
//
////        String txt = "I Love Testing";
////        for (int i = 0; i < txt.length(); i++){
////            System.out.println(i + " Position - Character - " + txt.charAt(i));
////        }
//
////        int i = 0;
////        while (i < 5){
////            System.out.println(i);
////            i++;
////        }
////        თუ i უნაშდოთ იყოფა 3 -ზე, მაშინ შეწყდეს ციკლი
//
////        int i = 1;
////        while (i <= 10){
////            if(i % 3 == 0) break;
////            System.out.println(i);
////            i++;
////        }
//
////        თუ i უნაშდოთ იყოფა 3 -ზე, მაშინ გაგრძელდეს ციკლი
//
////        int i = 0;
////        while (i <= 10){
////            if(i != 0 && i % 3 == 0){
////                i ++;
////                continue; }
////            System.out.println(i);
////            i ++;
////        }
//
////        int i = 0;
////        int j = 7;
////        while (i < 5 && j >= 4){
////            System.out.println( i + j);
////            i ++;
////            j = j - 2;
////        }
////      7, 6,
//
////        int j = 3;
////        for (int i = 0; i < 10 && j <= 5; i ++){
////            System.out.println(i + j);
////            j ++; }
//
////      0 3 =3 i=1, j=4 - 1 4 = 5, i = 2, j = 5,= 7,
////        3, 5, 7
//
////        String name = "Ana Geguchadze";
////        int i = 0;
////        while (i < name.length()){
////            System.out.println(name.charAt(i));
////            i++;
////        }
//
////        სანამ მომხმარებელი არ შეიყვანს 0 -ს, იქამდე გაგრძელდეს პროცესი.
//
////        System.out.println("Enter number. If your number is 0, the process will finish. ");
////        Scanner scanner = new Scanner(System.in);
////        int num = scanner.nextInt();
////        while (num != 0){
////            System.out.println("Your number is: " +num);
////            num = scanner.nextInt();}
////        System.out.println("Your number is: " +num + "\nThe process has finished.");
////        scanner.close();
////
//
////        System.out.println("Enter number. \nIf your number is 0, the process will finish.");
////        Scanner scanner = new Scanner(System.in);
////        int num;
////        for(num = scanner.nextInt(); num != 0; num = scanner.nextInt()){
////            System.out.println("Your number is: " +num);
////        }
////        System.out.println("Your number is: " + num + "\nThe process has finished.");
////        scanner.close();
//
////        int [] array = {5, 8, 65, 24, 15, 44};
////        String [] names = {"Ana", "David", "John"};
////        System.out.println(array.length);
////        System.out.println(array[4]);
////        array[4] = 20;
////        System.out.println(array[4]);
////        System.out.println(names[0]);
////        names[0]= "Mariam";
////        System.out.println(names[0]);
////        int [] array2 = new int[5];
////        for(int i =0; i < array2.length; i++){
////            System.out.println(i);
////        }
////        array2[2]= 5;
////        System.out.println(array2[2]);
//
////        შექმენით მასივი რიცხვითი მნიშვნელობებით და დათვალეთ ამ მასივის ელემენტების
////ჯამი for -ით.
//
////        int [] numbers = {65,87,23,41,47,55,63,2,25,6};
////        int sum =0;
////        for(int i = 0; i < numbers.length; i ++){
////            sum = sum + numbers[i];
////        }
////        System.out.println(sum);
//
////        შექმენით მასივი რიცხვითი მნიშვნელობებით და თუ მასივში გვაქვს ლუწი რიცხვები
////დაბეჭდოს მათი რაოდენობა for -ით და while -ით.
//
////        int [] numbers2 = {54,89,63,21,77,54,82,10};
////        int count = 0;
////        for(int i = 0; i < numbers2.length; i++){
////            if(numbers2[i] % 2 ==0){
////                count ++;}}
////        System.out.println(count);
////
////        for (int i = numbers2.length -1; i > 0; i--){
////            System.out.println(numbers2[i]);
////        }
////
////        String txt = "Apple";
////        String txt2 = "Banana";
////        String txt3 = new String("Apple");
////        System.out.println(txt==txt2);
////        System.out.println(txt==txt3);
////        System.out.println(txt.equals(txt3));
////        System.out.println(txt.compareTo(txt2));
////        System.out.println(txt2.compareTo(txt3));
////        System.out.println(txt.compareTo(txt3));
////    }
////}
