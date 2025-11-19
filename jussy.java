import java.util.Scanner;
/**
 * Write a description of class jussy here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jussy
{
public static void main(String[] argus)
{
    Scanner input= new Scanner(System.in);
    System.out.println("Enter first Number:");
    int firstNum=input.nextInt();
    System.out.println(firstNum);
    
    //ternery Operator
    int age = 18;
    //()--> conditional
    String isValid= (age <=18)?"Driving is allowed" : "Driving is not allowed";
    System.out.println(isValid);
}
}