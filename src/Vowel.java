import java.util.Scanner;

public class Vowel {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a word or sentence: ");
        String word = input.nextLine().toLowerCase();
       /* int count = 0;


       for (int i = 0; i < word.length(); i++){
            if (word.charAt(i) == 'e'){
                count +=1;
            } else if (word.charAt(i) == 'o') {
                count +=1;
            } else if (word.charAt(i) == 'i') {
                count +=1;
            } else if (word.charAt(i) == 'u') {
                count +=1;
            } else if (word.charAt(i) == 'a') {
                count +=1; */

       int count = 0;


       for (int i = 0; i < word.length(); i++){
           if (word.charAt(i) == 'e' || word.charAt(i) == 'a' || word.charAt(i) == 'o' || word.charAt(i) == 'u' || word.charAt(i) == 'i'){
                        count +=1;
            }
       }
        System.out.println("The expression " + word + " has " + count + " vowels");


    }
}