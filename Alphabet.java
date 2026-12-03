import java.util.*;
class Alphabet{
    public static void main(String[] args){
        System.out.println("Enetr an  Alphabet:");
        Scanner sc=new Scanner(System.in);
        char ch=sc.next().charAt(0);
        if
            (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='I'||ch=='O'||ch=='E'||ch=='U'){
            System.out.println("vowel");
        }
        else{
            System.out.println("consonant");
        }
    }

}    