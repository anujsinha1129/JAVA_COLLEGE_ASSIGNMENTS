public class que3a {
  public static void main(String[] args) {
    System.out.println("enter 3 numbers:");
    int n1= Integer.parseInt(args[0]);
    int n2= Integer.parseInt(args[1]);
    int n3= Integer.parseInt(args[2]);
    if(n1<=n2*n3 && n2<=n1*n3 && n3<=n1*n2){
      System.out.println("true");
    }
    else{
      System.out.println("false");
    }
    
    
  }
  
}
