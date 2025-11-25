import java.util.*;


/**
 * Write a description of class GradeEvaluator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GradeEvaluator
{
    public static void main (String[] args){
        Scanner Grade=new Scanner(System.in);
        System.out.println("Enter your grade");
        int a = Grade.nextInt();
        if(a>=40){
            System.out.println("Pass");
        }
        else{
            System.out.println("Fail");
        }
        System.out.println("\n Note:Grade of 40 or higher is pass if not fail.");
    }
}