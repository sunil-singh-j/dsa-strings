public class ModifyStringToFirstLetterCase {

    public static void main(String[] args) {
        String s="DFDFGecar";

        System.out.println(modify(s));//DFDFGECAR

        System.out.println(modify("sdfdfdfERER"));//sdfdfdferer

    }
    static String modify(String s) {
        String str="";

        for(int i=0;i<s.length();i++){
            if(s.charAt(0)>='a'&&s.charAt(0)<='z'){
                if(s.charAt(i)>='a'&&s.charAt(i)<='z'){
                    str=str+s.charAt(i);

                }else{
                    str=str+(char)(s.charAt(i)+32);
                }

            }
            if(s.charAt(0)>='A'&&s.charAt(0)<='Z'){
                if(s.charAt(i)>='A'&&s.charAt(i)<='Z'){
                    str=str+s.charAt(i);

                }else{
                    str=str+(char)(s.charAt(i)-32);
                }
            }
        }
        return str;
    }
}
