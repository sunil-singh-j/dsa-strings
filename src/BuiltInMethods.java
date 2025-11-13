import java.util.Scanner;

public class BuiltInMethods {
    public static void main(String args[]){
        String s="Racecar";
        System.out.println(s.toUpperCase());//RACECAR but s will remain the same
        System.out.println(s);//Racecar
        System.out.println(s.toLowerCase());
        System.out.println(s.toUpperCase());

        String s1="odi3";

        System.out.println(s.concat(s1));//Racecarodi3

        System.out.println(s.startsWith("race"));//false
        System.out.println(s.endsWith("car"));//true

        System.out.println(s.contains("ar"));//true

        System.out.println(s.indexOf("a"));//1 will give first occurece
        System.out.println(s.lastIndexOf("z"));//if not there it will give -1
        System.out.println(s.lastIndexOf("a"));//5


        String s2="manoj";
        String s3="bhumika";

        System.out.println(s2.compareTo(s3));//11 will give diffrence of ackai value  m-b=11
        System.out.println(s3.compareTo(s2));//-11

    }
}
