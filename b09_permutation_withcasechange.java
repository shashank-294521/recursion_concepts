public class b09_permutation_withcasechange {

    public static void permute(String input, String output,int index){
        if(index==input.length()){
            System.out.println(output);
            return ;
        }
        char ch=input.charAt(index);
        // if ch is letter the change it to lower and upper case 
        if(Character.isLetter(ch)){
            permute(input,output+Character.toLowerCase(ch),index+1);
            permute(input,output+Character.toUpperCase(ch),index+1);
        }
        // if digit the execute as it 
        else{
            permute(input,output+ch,index+1);
        }
    }
    public static void main(String[] args) {
        String str="ab";  //take also "a1b"  ,"a1B2"  both can handle 
        permute(str,"",0);
    }
}
