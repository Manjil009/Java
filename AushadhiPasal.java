import java.util.Scanner;
public class AushadhiPasal
{
    public static void main(String[] argus) {
        Scanner scanner = new Scanner(System.in);
         System.out.println("Enter medicine name: ");
        String name=scanner.nextLine();
        scanner.close();
        String m1="paracetamol"; String m2="synax"; String m3="strepsils";
        double p1=2.5; double p2=3.5;  double p3=4.5;
        int s1=150; int s2=20; int s3=35;
        String pre1="yes"; String pre2="No"; String pre3="No";
        System.out.println("---------------------------------------");
        System.out.println("     AUSHADI PASAL INVENTORY REPORT    ");
        System.out.println("---------------------------------------");
        System.out.println("Medicine | Price | Stock | Prescription ");
        if(name.equalsIgnoreCase("paracetamol"))
        {
        System.out.println(m1+ " | " +p1+ " | " +s1+ " | " +pre1 );
    }
    else if(name.equalsIgnoreCase("synax"))  
    {
        System.out.println(m2+ " | " +p2+ " | " +s2+ " | " +pre2 );
    }
    else if (name.equalsIgnoreCase("strepsils")) 
    {
        System.out.println(m3+ " | " +p3+ " | " +s3+ " | " +pre3 );
    }
        System.out.println("---------------------------------------");
        System.out.println("Note:Check expiry before selling!!!"); 
    }}