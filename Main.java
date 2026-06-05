import java.util.Scanner;
class Main{
    public static void main(String[]args){
     Scanner sc=new Scanner(System.in);
     System.out.print("Enter Two Number : ");
     int a=sc.nextInt();
     int b=sc.nextInt();
     System.out.print("Select Operation : \n1.Addition\n2.Subtraction\n3.Multiplication\n4.Division\n5.Modulus\n");
        int op=sc.nextInt();
        switch(op){
            case 1:
                System.out.println("Addition : "+(a+b));
                break;
            case 2:
                System.out.println("Subtraction : "+(a-b));
                break;
            case 3:
                System.out.println("Multiplication : "+(a*b));
                break;
            case 4:
                if(b!=0){
                    System.out.println("Division : "+(a/b));
                }else{
                    System.out.println("Cannot divide by zero");
                }
                break;
            case 5:
                if(b!=0){
                    System.out.println("Modulus : "+(a%b));
                }else{
                    System.out.println("Cannot modulus by zero");
                }
                break;
            default:
                System.out.println("Invalid Operation");
        }
    }
}