import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String s="sunil";
        String s2="singh";
        System.out.println(s+s2);
        Scanner sc=new Scanner(System.in);
        String s1=sc.next();//this will take only one word util there is space
        sc.nextLine();
        String s3=sc.nextLine();
        System.out.println(s1);
        System.out.println(s3);


    }
}