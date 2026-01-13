import java.util.Scanner;

public class avg {
    public static void main(String[] args) {
        Scanner sc = new Scanner((System.in));

        // System.out.println("enter thw value of a:");
        // int a = sc.nextInt();

        // System.out.println("enter thw value of b:");
        // int b = sc.nextInt();

        // System.out.println("enter thw value of c:");
        // int c = sc.nextInt();
        
        // int avg = (a+b+c)/3;
        // System.out.println(avg);

        //side of square (area)
       
        // System.out.println("enter thw value of h:");
        // int h = sc.nextInt();

        // System.out.println("enter thw value of w:");
        // int w = sc.nextInt();
        // int area = h*w;
        // System.out.println(area);

        //cost price code

       System.out.println("enter the price of pencil:");
       int pencil = sc.nextInt();

       System.out.println("enter the price of pen:");
       int pen = sc.nextInt();

       System.out.println("enter the price of eraser:");
       int eraser = sc.nextInt();

       int bill = pencil + pen + eraser;
       System.out.println("Total cost (without GST) = $" + bill);

       float gst = bill * 0.18f;
       float totalWithGst = bill + gst;

       System.out.println(totalWithGst);

    }
}
