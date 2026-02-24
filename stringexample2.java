import java.util.Scanner;

public class stringexample2 {

    public static void main (String[] args){
// 1st way
        String name = "Rama";

// 2nd way
        String newname = new String("Gopal");

// 3rd way
        char st[] = {'a','b','c'};
        String str = new String(st);

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first string:");
        String str1 = sc.nextLine();

        System.out.println("Enter second string:");
        String str2 = sc.nextLine();

        System.out.println("Enter a character:");
        char ch = sc.next().charAt(0);

// Calling methods
        changeCase(str1);
        System.out.println("Reverse without function: " + reverseString(str1));
        System.out.println("Reverse using function: " + revString(str1));
        compareStrings(str1,str2);
        System.out.println("After insertion: " + insertString(str1,str2,2));
        convertCase(str1);
        checkCharacter(str1,ch);
        checkPalindrome(str1);
        countElements(str1);

        sc.close();
    }

    // i) Change the case of the string
    static String changeCase(String str){
        String result = null;
        result = str.toUpperCase();
        System.out.println("the changed string is "+result);
        return result;
    }

    // ii) Reverse the string without using any function
    static String reverseString(String str){
        String result = "";
        for(int i = str.length()-1; i >= 0; i--){
            result += str.charAt(i);
        }
        return result;
    }

    // ii) Reverse the string using a function
    static String revString(String str){
        String result = null;
        StringBuffer sb = new StringBuffer(str);
        result = sb.reverse().toString();
        return result;
    }

    // iii) Compare two strings
    static void compareStrings(String s1,String s2){
        if(s1.equals(s2))
            System.out.println("Strings are equal");
        else
            System.out.println("Strings are not equal");
    }

    // iv) Insert one string into another string
    static String insertString(String s1,String s2,int pos){
        StringBuffer sb = new StringBuffer(s1);
        sb.insert(pos,s2);
        return sb.toString();
    }

    // v) Convert string to upper case and lower case
    static void convertCase(String str){
        System.out.println("Upper case: "+str.toUpperCase());
        System.out.println("Lower case: "+str.toLowerCase());
    }

    // vi) Check whether character is present and at which position
    static void checkCharacter(String str,char ch){
        int index = str.indexOf(ch);
        if(index != -1)
            System.out.println("Character found at position: "+(index+1));
        else
            System.out.println("Character not found");
    }

    // vii) Check whether string is palindrome or not
    static void checkPalindrome(String str){
        String rev = reverseString(str);
        if(str.equalsIgnoreCase(rev))
            System.out.println("String is Palindrome");
        else
            System.out.println("String is not Palindrome");
    }

    // viii) Check number of words, vowels and consonants
    static void countElements(String str){
        int vowels=0, consonants=0;
        String lower = str.toLowerCase();

        for(int i=0;i<lower.length();i++){
            char c = lower.charAt(i);
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
                vowels++;
            else if(c>='a' && c<='z')
                consonants++;
        }

        String words[] = str.trim().split("\\s+");

        System.out.println("Number of words: "+words.length);
        System.out.println("Number of vowels: "+vowels);
        System.out.println("Number of consonants: "+consonants);
    }

}