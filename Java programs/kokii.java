import java.util.Scanner;
public class kokii{
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("Enter Operator");
        String operation =input.nextLine();
        System.out.println("Enter The First Operand");
        int num1 = input.nextInt();
        System.out.println("Enter the second Operand");
        int num2 = input.nextInt();

        System.out.println("The result is as: ");
        switch (operation) {
            case "+":
            System.out.println(num1+"+"+num2+"="+num1+num2);
                
                break;

            case "/":
                System.out.println(num1+"/"+num2+"="+num1/num2);
                    
                    break;

                case "*":
                    System.out.println(num1+"*"+num2+"="+num1*num2);
                        
                    break;


                
        
            default:
                break;
        }



    }
}