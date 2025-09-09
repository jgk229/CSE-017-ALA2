/**
 * A class InvalidSeatException for InvalidSeatExceptions when using seat reservation
 * @author: John Karakulak
 */
public class InvalidSeatException extends Exception{
   /**
    * default constructor
    */
    public InvalidSeatException(){
        super("Invalid Seat Number");
    }
    /**
     * constructor with 1 parameter
     * @param message for an InvalidSeatException
     */
    public InvalidSeatException(String message){
        super(message);
    }
}