import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //1.Write a program to find all of the longest word in a given dictionary.
        System.out.println("Find all of the longest word in a dictionary");
        String[] strArr = {"cat", "dog", "red", "is", "am"};
        System.out.println("The dictionary: " + Arrays.toString(strArr));
        System.out.println("The longest words: " + longWords(strArr));
        System.out.println("--------------------------------------------------");

        //2. Write a program that displays the number of occurrences of an element in the array.
        System.out.println("Number of occurrences of an element in an array, enter \"End\" to stop:");
        int[] intArr = {1, 1, 1, 3, 3, 5};
        boolean stop = false;
        do {
            System.out.print("Enter a number: ");
            String inp = input.next();
            if (inp.equalsIgnoreCase("end")){
                stop = true;
            }
            else if (isDigit(inp)){
                int num = Integer.parseInt(inp);
                int occur = numOfOccurrence(intArr, num);
                if (occur <= 1){System.out.println(num + " occurs " + occur + " time");}
                else {System.out.println(num + " occurs " + occur + " times");}
            }
            else {
                System.out.println("Invalid input. Try again!");
            }
        } while(!stop);
        System.out.println("--------------------------------------------------");

        //3.Write a program to find the k largest elements in a given array. Elements in the array can be in
        //any order.
        System.out.println("Largest k elements in an array");
        int[] intArr2 = {1, 4, 17, 7, 25, 3, 100};
        //System.out.println("The array: " + Arrays.toString(intArr2));
        ArrayList<Integer> intArrLst = arrToArrLst(intArr2);
        int k;
        do {
            System.out.print("Enter value of k: ");
            k = input.nextInt();
            if (k < 0 || k > intArr2.length){
                System.out.println("Invalid input. Try again!");
            }
            else {break;}
        }while (k != 0);
        for (int i = 0; i < k; i++) {
            int largest = intArrLst.get(0);
            for (int x: intArrLst){
                if (x > largest){largest = x;}
            }
            intArrLst.remove((Integer) largest);
            System.out.print(largest + " ");
        }
        System.out.println("\n--------------------------------------------------");

        //4. Create a method to reverse an array of integers. Implement the method without creating a new
        //array.
        System.out.println("Reverse an array");
        int[] intArr3 = {6, 5, 4, 3, 2, 1};
        System.out.println("Original array: " + Arrays.toString(intArr3));
        revIntArr(intArr3);
        System.out.println("Array after reverse: " + Arrays.toString(intArr3));
        System.out.println("--------------------------------------------------");

        //5. Write a menu-driven Java program with following option:
        //entered by the user.
        System.out.println("Create and manage your own array of integers\nTO START:");
        ArrayList<Integer> intLst = new ArrayList<Integer>();
        int ch;
        do{
            System.out.println("___________________" +
                    "\nEnter your choice: " +
                    "\n1. Accept elements of an array.\n" +
                    "2. Display elements of an array.\n" +
                    "3. Search the element within array.\n" +
                    "4. Sort the array.\n" +
                    "5. To Stop.");
            ch = input.nextInt();
            switch (ch){
                case 1:
                    System.out.print("Enter the size of the array: ");
                    int size = input.nextInt();
                    for (int i=0; i < size; i++){
                        System.out.print(i+1 + " number: ");
                        intLst.add(input.nextInt());
                    }
                    break;
                case 2:
                    System.out.println("Elements: " + intLst);
                    break;
                case 3:
                    System.out.print("Enter the element: ");
                    int search = input.nextInt();
                    if (searchIntArrLst(intLst, search)){
                        System.out.println("Element found at index " + intLst.indexOf(search));
                    }
                    else {
                        System.out.println("Element not found!");
                    }
                    break;
                case 4:
                    sortIntArrayList(intLst);
                    System.out.println("Array after sort: " + intLst);
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Invalid input, try again!");
            }
        }while (ch != 5);
        System.out.println("--------------------------------------------------");

        //6. Create a method that generates a random number within a given range.
        System.out.println("Random number within a range");
        System.out.print("Enter the minimum value of the range: ");
        int minRng = input.nextInt();
        System.out.print("Enter the maximum value of the range: ");
        int maxRng = input.nextInt();
        System.out.print("Enter the number of random numbers to generate: ");
        int ran = input.nextInt();
        System.out.print(randomNumInRng(minRng, maxRng));
        for (int i=0; i <= ran - 1 ; i++){
            System.out.print(" - ");
            System.out.print(randomNumInRng(minRng, maxRng));
        }
        System.out.println("\n--------------------------------------------------");

        //7. Write a program that checks the strength of a password.
        System.out.println("Rate strength of a password");
        System.out.print("Enter a password: ");
        String pass = input.next();
        int totalScore = checkLength(pass) + checkSpecialCharacters(pass) + checkUpperCaseLowerCase(pass);
        //strong (8 or more), moderately strong (5 or more), or weak based on the totalScore.
        if (totalScore >= 8) {
            System.out.println("Password is strong.");
        } else if(totalScore >= 5) {
            System.out.println("Password is moderately strong.");
        } else {
            System.out.println("Password is weak.");
        }
        System.out.println("--------------------------------------------------");

        //8. Create a method that generates the Fibonacci sequence up to a specified number of terms.
        System.out.println("Fibonacci sequence up to a specified number of terms");
        System.out.print("Enter the number of Fibonacci terms to generate: ");
        int termsNum = input.nextInt();
        System.out.println("Fibonacci sequence with" + termsNum + " terms: ");
        FibonacciSequenceUpToNum(termsNum);
        System.out.println("\n--------------------------------------------------");

    }

    static void sortIntArrayList(ArrayList<Integer> arr) {
        for (int i=0; i <= arr.size() - 1; i++){
            int smallest = arr.get(i);
            for (int j=i+1; j <= arr.size() - 1; j++){
                if (arr.get(j) < arr.get(i)){
                    int temp = arr.get(i);
                    arr.set(i, arr.get(j));
                    arr.set(j, temp);
                }
            }

        }
    }

    static ArrayList<String> longWords(String[] arr){
        ArrayList<String> longWords = new ArrayList<>();
        int longLen = arr[0].length();
        for (String str: arr){
            if (str.length() > longLen){
                longLen = str.length();
            }
        }
        for (String str: arr){
            if (str.length() == longLen){
                longWords.add(str);
            }
        }
        return longWords;
    }
    static int numOfOccurrence(int[] arr, int y){
        int counter = 0;
        for (int x: arr){
            if (x == y){counter++;}
        }
        return counter;
    }
    static ArrayList<Integer> arrToArrLst (int[] arr){
        ArrayList<Integer> arrLst = new ArrayList<Integer>();
        for (int x: arr){
            arrLst.add(x);
        }
        return arrLst;
    }
    static void revIntArr (int[] arr){
        int j = arr.length - 1;
        for (int i=0; i <= j; i++){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            j--;
        }
    }
    static boolean searchIntArrLst(ArrayList<Integer> arr, int y){
        for (int x: arr){
            if (x == y){
                return true;
            }
        }
        return false;
    }
    static boolean isDigit(String str){
        for (int i=0; i < str.length(); i++){
            if (!Character.isDigit(str.charAt(i))){
                return isNegative(str);
            }
        }
        return true;
    }
    static boolean isNegative(String str){
        if (str.charAt(0) != '-'){
            return false;
        }
        else {
            for (int i = 1; i < str.length(); i++){
                if (!Character.isDigit(str.charAt(i))){return false;}
            }
        }
        return true;
    }
    //Length: 0-5 characters (0 points), 6-7 characters (2 points), 8 or more characters
    //(3 points).
    static int checkLength(String password){
        int length = password.length();
        if (length >= 8){
            return 3;
        }
        if (length == 6 || length == 7){
            return 2;
        }
        else{
            return 0;
        }
    }
    //Special characters: Absence (0 points), Presence (2 points).
    static int checkSpecialCharacters(String str){
        for (int i=0; i < str.length(); i++){
            if (!Character.isLetterOrDigit(str.charAt(i))){
                return 2;
            }
        }
        return 0;
    }
    //Uppercase and lowercase letters: Absence of both (0 points), presence of both (3
    //points).
    static int checkUpperCaseLowerCase(String str){
        int lowCnt = 0; // lower case counter
        int uppCnt = 0; // upper case counter
        for (int i=0; i < str.length(); i++){
            if (Character.isLetter(str.charAt(i))){
                if (Character.isUpperCase(str.charAt(i))){
                    uppCnt++;
                }
                else {
                    lowCnt++;
                }
            }
        }
        return lowCnt > 0 && uppCnt > 0 ? 3 : 0;
    }
    static int randomNumInRng(int minRng, int maxRng){
        Random r = new Random();
        return r.nextInt(maxRng - minRng + 1) + minRng;
    }
    static void FibonacciSequenceUpToNum(int y) {
        int sum1 = 0;
        int sum2 = 1;
        for (int i = 0; i < y; i++){
            if (i % 2 == 0){
                System.out.print(sum1 + " ");
                sum1 = sum1 + sum2;
            }
            else {
                System.out.print(sum2 + " ");
                sum2 = sum1 + sum2;
            }
        }
    }

}
