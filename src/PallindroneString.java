public class PallindroneString {
    //dad naman,mom racecar

    public static void main(String[] args) {
        String s="racecar";
//        String s1="";
//        for (int i=s.length()-1;i>=0;i--){
//            s1=s1+s.charAt(i);
//        }
//
//        if(s1.equals(s)){
//            System.out.println("pallindrone");
//        }else{
//            System.out.println("not pallindrone");
//        }
//
        //method 2  two pointer approch

        int i=0,j=s.length()-1;
        boolean flag=true;
        while(i<j){
            if(s.charAt(i)==s.charAt(j)){
                i++;
                j--;
            }else{
                flag=false;
                break;
            }
        }
        if(flag){
            System.out.println("pallindrone");
        }else{
            System.out.println("not pallindrone");
        }


    }
}
