import java.util.Scanner;

public class tuktuk
{
    public static void main(String[]args){
        
        Scanner sc =new Scanner(System.in);
        
        System.out.println("Enter the distance in km");
        double distance= sc.nextDouble();
        
        sc.nextLine();
        
        System.out.println("Enter the time you want the ride for in minutes");
        double time= sc.nextDouble();
        
        sc.nextLine();
        
        System.out.println("Enter if you are local or not ,(y/n)");
        String passanger= sc.nextLine();
        
        System.out.println("Is this night time travel? ,(y/n)");
        String nighttime= sc.nextLine();
        
        sc.nextLine();
        
        // Fares
        int basefare=50;    
        int perkm=20;
        int permin=2;
        
        double total= basefare + (distance*perkm)+ (time*permin);
        if (passanger.equalsIgnoreCase("y"));{
            total =total-(total*0.10);
        }
        if (nighttime.equalsIgnoreCase("y"));{
            total =total-(total*0.20);
        }
        System.out.println("Final fare: Rs. "+ total);
        }
}