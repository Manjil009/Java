
/**
 * Write a description of class water_level_monitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class water_level_monitor
{
    public static void main(String[] argus)
    {
        int waterlevel=950;
        String alert=(waterlevel >=1000)?"Warning!!!! water level hs reached 1000L" : "Its normal";
        System.out.println(alert);
    }
}