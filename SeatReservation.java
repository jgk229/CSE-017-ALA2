/**
 * A class SeatReservation to model seat reservation
 * @author: John Karakulak
 */
import java.util.Scanner;
import java.util.InputMismatchException;
public class SeatReservation
{
    /**
     * a main method
     */
    public static void main(String[] args)
    {
        //data members
        Scanner keyboard = new Scanner(System.in);
        int operation = 0;
        Airplane myAirplane = new Airplane("seatsmap.txt");
        do{
        System.out.println(myAirplane);
        System.out.println("Select an operation:");
        System.out.println("1: reserve a seat");
        System.out.println("2: select a seat");
        System.out.println("3: quit");
        try{
        operation = keyboard.nextInt();
        String SeatNumber;
        switch(operation)
        {
            case 1: //reserve
            System.out.println("Enter a seat number");
            SeatNumber = keyboard.next();
            if(myAirplane.reserveSeat(SeatNumber))
            {
                System.out.println(SeatNumber + " successfully reserved.");
            }
            else //already reserved
            {
                System.out.println(SeatNumber + " already reserved.");
            }
                break;
            case 2: //free 
             System.out.println("Enter a seat number");
            SeatNumber = keyboard.next();
            if(myAirplane.freeSeat(SeatNumber))
            {
                System.out.println(SeatNumber + " successfully freed.");
            }
            else //already free
            {
                System.out.println(SeatNumber + " already free.");
            }
                break;
            case 3: //quit
                myAirplane.saveMap("seatsmap.txt");
                break;
            default:
                System.out.println("Invalid Operation (1 to 3)");
        }
        }
        catch(InvalidSeatException e)
        {
            System.out.println(e.getMessage());
        }
        catch(InputMismatchException e)
        {
            System.out.println("Invalid input operation");
            keyboard.next();
        }
    } while(operation !=3);
    }
}