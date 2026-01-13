public class swaping {
    public static void main(String args[]){
      int a = 10, b = 5;
      System.out.println("Before swapping" );

      int temp = a;
      a = b;
      b = temp;

      System.err.println("Afrer swap: a=" + a +",b = " + b);
    


// without using temprory variable
       int c = 60, d = 90;

       System.out.println("Before swaping c=" +c+ ", d = " + d );

       c = c + d;
       d = c - d;
       c = c - d;
      
       System.out.println("After swaping c=" +c+ ", d = " + d );
   
    }
}
