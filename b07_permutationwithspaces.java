public class b07_permutationwithspaces {

    public static void prermutationwithspaces(String input, String output){
        if(input.length()==0){
            System.out.println(output);
            return;
        }
        char ch=input.charAt(0);
        String remainingpart=input.substring(1 );

        // without space 
        prermutationwithspaces(remainingpart, output+ch);
        // with spaces and we apply the condtion to prevent the leading spaces like _ABC
        if(!output.isEmpty()){
            prermutationwithspaces(remainingpart, output+"_"+ch);
        }

    }
    public static void main(String[] args) {
        String str="ABC";
        String output =""+str.charAt(0);
        String input=str.substring(1);

        prermutationwithspaces(input, output);
    }
}
