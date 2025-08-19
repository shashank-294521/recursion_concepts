public class c02_print1morethanorequal0_prefixrule {
    public static void generate(int n,int ones, int zeros, String output){
        if(ones+zeros==n){
            System.out.println(output);
            return;
        }
        if(ones<n){
            generate(n,ones+1,zeros,output+"1");
        }
        if(ones>zeros){
            generate(n,ones,zeros+1,output+"0");
        }
    }
    public static void main(String[] args) {
        int n=3; 
        generate(n,0,0,"");
    }
}
