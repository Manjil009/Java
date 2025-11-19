
/**
 * Write a description of class tuto here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class tuto
{
    public static void main(String[] args){
        int age=18;
        int q=8;
        
        //Tmpact Typecasting --> Widening CAsting
        
        int h=10;
        double k=h;
        
        System.out.println(k);
        
        // Explicit Typecasting --> Narrowing Casting
        double nh= 10.05;
        int kh=(int)nh;   //defining this double to go in int
        
        System.out.println(kh);
        
        //Exceptions in arithematic operations
        
        short st=10;
        short sr=9;
        short sum= (short)(st + sr);
        
        // Lets check max,min and size of values 
        
        //for byte
        
        System.out.println(Byte.MAX_VALUE);
        System.out.println(Byte.MIN_VALUE);
        System.out.println(Byte.SIZE);
        System.out.println(Byte.BYTES);
        
        //Escape Sequence
        System.out.println("Hello/nWorld");
        System.out.println("Hamro/tNepal");
        System.out.println("He said \" Hi \" ");
    }
}