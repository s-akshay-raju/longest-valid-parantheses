import java.util.*;

public class Main {

    public static void main(String[] args){

        // Paste the String here to get the result
        
        String example = ")()())";
        int result = longestValidParenthesis(example);
        System.out.println(result);
    }


    public static int longestValidParenthesis(String s) {
        Stack<Integer> indices = new Stack<>();
        Stack<String> paranthesis = new Stack<>();

        List<Integer> breaks = new ArrayList<>();


        //Step 1: I am looking to identify the breaks which acts as a barrier between valid parantheses. i will find those breaks and replace it with ".";

        for (int i=0;i<s.length();i++){
            if (s.charAt(i) == ')'){
                if (paranthesis.isEmpty()){
                    breaks.add(i);
                }

                else{
                    paranthesis.pop();
                    indices.pop();
                }
            }

            else{
                paranthesis.push("(");
                indices.push(i);
            }
        }

        for (Integer b : indices){
            breaks.add(b);
        }

        breaks.sort(null);


        String[] finalStr = new String[s.length()];

        for (Integer i : breaks){
            finalStr[i] = ".";
        }

        for (int j=0;j<s.length();j++){
            if (finalStr[j] == null){

                finalStr[j] = String.valueOf(s.charAt(j));
            }
        }

        String str = String.join("",finalStr);


        //Step 2: Now as i have the String with breaks, i will add all the valid parantheses to the list named (validParanthesis)

        List<String> validParanthesis = new ArrayList<>();

        List<String> result = new ArrayList<>();
        for (int i=0;i<str.length();i++){

            if (str.charAt(i) == '.'){
                validParanthesis.add(String.join("",result));
                result.clear();
            }

            else{
                result.add(String.valueOf(str.charAt(i)));

                if (i == str.length()-1){
                    validParanthesis.add(String.join("",result));
                    result.clear();
                }
            }
        }

        //Final Step: I will loop through the list validParathesis and find the longest paranthesis of all and will save it in a variable called "longestParanthesis";

        int longestParanthesis = 0;

        for (String j : validParanthesis){
            if (j.length() > longestParanthesis){
                longestParanthesis = j.length();
            }
        }

        return longestParanthesis;
    }
}
