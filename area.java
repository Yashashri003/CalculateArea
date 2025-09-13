import java.util.Scanner;

public class area {
     
     public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        System.out.println("Area:");
        System.out.println("Choose the object whose area you want.");
        System.out.println(" 1.Square\n 2.Rectangle\n 3.Triangle\n 4.Parallelogram\n 5.Trapezium\n 6.Rhombus\n 7.Circle\t ");
        int op = sc.nextInt();
        switch(op){
            case 1: 
                System.out.println("Enter the side of the square:");
                int side = sc.nextInt();
                System.out.println("The area of the square is " + squareArea(side));
                break;
            case 2: 
                System.out.println("Enter the sides of the rectangle:");
                int len = sc.nextInt();
                int bre = sc.nextInt();
                System.out.println("The area of the rectangle is " + rectangleArea(len,bre));
                break;
             case 3: 
                System.out.println("Enter the height  of the triangle:");
                int h = sc.nextInt();
                 System.out.println("Enter the base of the triangle:");
                int b = sc.nextInt();
                System.out.println("The area of the triangle is " + triangleArea(b,h));
                break;
            case 4: 
                System.out.println("Enter the size of base of the Parallelogram:");
                int ba = sc.nextInt();
                System.out.println("Enter the height of the Parallelogram:");
                int ha = sc.nextInt();
                System.out.println("The area of the Parallelogram is " + parallelogramArea(ba,ha));
                break;
            case 5: 
                System.out.println("Enter the sides of the Trapezium:");
                int a = sc.nextInt();
                 int bi = sc.nextInt();
                System.out.println("Enter the height of the Trapezium:");
                int he = sc.nextInt();
                System.out.println("The area of the Trapezium is " + trapeziumArea(a,bi,he));
                break;
            case 6: 
                System.out.println("Enter the length of the rhombus:");
                int l = sc.nextInt();
                System.out.println("Enter the height of the rhombus:");
                int hi = sc.nextInt();
                System.out.println("The area of the rhombus is " + rhombusArea(l,hi));
                break;
           case 7: 
                System.out.println("Enter the radius of the circle:");
                int r = sc.nextInt();
                System.out.println("The area of the circle is " + circleArea(r));
                break;
            default: 
                System.out.println("Invalid Input");
               
        }
      sc.close();
    }

    public static int squareArea(int side){
        return (side*side);
        }
         public static double circleArea(int radius){
        return (3.14*radius*radius);
        }
          public static int rectangleArea(int len,int width){
        return (len*width);
        }
          public static double triangleArea(int base,int height){
        return (0.5*base*height);
        }
          public static int parallelogramArea(int base,int height){
        return (base*height);
        }
         public static int trapeziumArea(int a,int b,int height){
            int res = ((a+b)*height)/2;
        return (res);
        }
         public static int rhombusArea(int len,int height){
            int res = (len*height)/2;
        return (res);
        }
}

