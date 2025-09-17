public class App {

    static int fibonacci(int n){
            if(n<=1) return n;
            return fibonacci(n-1) + fibonacci(n-2);

        }
    public static void main(String[] args) throws Exception {
       

       for(int u = 0; u<5; u++){
            System.out.print(fibonacci(u)+" ");
       }
        
    }
   
        
    
}
