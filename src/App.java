public class App {

    static int fibonacci(int n){
            if(n<=1) return n;
            return fibonacci(n-1) + fibonacci(n-2);

        }
    public static void main(String[] args) throws Exception {
       int num = 5;

       for(int u = 0; u<num; u++){
            System.out.print(fibonacci(u)+" ");
       }
        
    }
   
        
    
}
