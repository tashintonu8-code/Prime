public class Primenumber{
   public static void main(String[] args){
    int n = 17;
   boolean Prime = true;
  if(n<=1){ 
     Prime = false;
}else{
    for(int i = 2; i <= n/2 ; i++){

   if(n % i == 0){
    Prime = false;
     break;
   }
  }
}
if(Prime){
  System.out.println(n + "is Prime number");
 } else {
  System.out.println(n + "is not Prime number");
 }
}
}