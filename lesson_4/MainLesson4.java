//import java.util.*;
//
//public class MainLesson4 {
//    public static void main(String[] args) {
//        int [] numbers = {56,85,47,63,2,98,102};
//        Arrays.sort(numbers);
//        System.out.println(Arrays.toString(numbers));
//
//        int [] list1 = {4,62,8,3} ;
//        int [] list2 = {4,62,8,3};
//        System.out.println(Arrays.equals(list1, list2));
//
//        int [] numbers = {5,84,21,0,36,5};
//        for(int number : numbers){
//            System.out.println(number);
//        }
//
//        String [] names = {"Ana", "John", "David"};
//        for (String name : names){
//            System.out.println(name);
//        }
//
//        ArrayList<String> studentsName = new ArrayList<>();
//        studentsName.add("Ana");
//        studentsName.add("David");
//        studentsName.add("John");
//        for (int i = 0; i < studentsName.size(); i++){
//            System.out.println(studentsName.get(i));
//        }
//
//        for (String studentname : studentsName){
//            System.out.println(studentname);
//        }
//
//        ArrayList<Object> studentsData = new ArrayList<>();
//        studentsData.add("Ana");
//        studentsData.add(31);
//        studentsData.add('A');
//        for (int i = 0; i < studentsData.size(); i++){
//            System.out.println(studentsData.get(i));
//        }
//
//        Map<String, Integer> dataList = new HashMap<>();
//        dataList.put("Ana", 31);
//        dataList.put("David", 28);
//        dataList.put("John", 35);
//        for (Map.Entry<String, Integer> data : dataList.entrySet()){
//            System.out.println(data.getKey()+ "  " + data.getValue());
//        }
//
//        Map<String, Integer> studentsInfo = Map.of(
//                "Ana", 31,
//                "David", 20,
//                "Mariam", 30
//        );
//        System.out.println(studentsInfo.get("Ana"));
//
//        Map<String, Integer> studentInfo = new HashMap<>();
//
//        studentInfo.put("Lela", 100);
//        studentInfo.put("Salome", 85);
//        studentInfo.put("Levani", 70);
//        System.out.println(studentInfo);
//
//        Map<String, Integer> studentInfo = new LinkedHashMap<>();
//        studentInfo.put("Lela", 100);
//        studentInfo.put("Salome", 85);
//        studentInfo.put("Levani", 70);
//        System.out.println(studentInfo);
//
//        Map<String, String> citiesAndCountries = new TreeMap<>();
//
//        citiesAndCountries.put("Tbilisi", "Georgia");
//        citiesAndCountries.put("Batumi", "Georgia");
//        citiesAndCountries.put("London", "UK");
//        System.out.println(citiesAndCountries);
//
//        int number = 5;
//        do {
//            System.out.println("Number is: " + number);}
//        while (number != 5); // დაბრუნდა false, შესაბამისად ციკლი დასრულდა
//        System.out.println("Loop finished!");
//
//        int number1 = 5;
//        while (number1 != 5) {
//            System.out.println(number1);}
//
//
//    }
//}
