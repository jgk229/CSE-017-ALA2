/**
 * A class Airplane to model an Airplane
 * @author: John Karakulak
 */
import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
public class Airplane{
    //data members
    private char[][] seatMap;

    /**
     * Default Constructor
     */
    public Airplane(){
        seatMap = new char[9][8];
        for(int i = 0; i < seatMap.length; i++){
            for(int j = 0; j <seatMap[i].length; j++){
                seatMap[i][j] = '.';
            }
        }
     }
     /**
     * Constructor with 1 parameter
     * @param filename file to be passed in readMap method
     */
        public Airplane(String filename){
            seatMap = new char[9][8];
            readMap(filename);
    }

    /**
     * Reads the data from the file filename to the array seatMap. 
     * @param filename file to be read
     */
    private void readMap(String filename){ 
        File file = new File(filename); //create file obj
        try{
           Scanner readFile = new Scanner(file); 
           
           for(int i = 0; i < seatMap.length; i++){
            for(int j = 0; j < seatMap.length; j++){
                    seatMap[i][j] = readFile.next().charAt(0);
            }
           }
           readFile.close();
        }
        catch(FileNotFoundException e){
            for(int i = 0; i < seatMap.length; i++){
                for(int j = 0; j <seatMap[i].length; j++){
                    seatMap[i][j] = '.';
                }
            }
        }
        
    }

    /**
     * Returns true if seatNumber is valid, otherwise it throws an exception of type InvalidSeatException
     * @param seatNumber number of the seat to be checked
     */
    private boolean checkSeatNumber(String seatNumber)
    throws InvalidSeatException{
            if(seatNumber.matches("[1-9][A-H]")){
                return true;
            }throw new InvalidSeatException("Invalid seat number (row[1-9]column[A-H]). Please try again.");
    }

    /**
     * Returns true if seatNumber is reserved successfully, false if the seat is already occupied
     * @param seatNumber number of the seat to be checked
     */
    public boolean reserveSeat(String seatNumber)
        throws InvalidSeatException{
          if(checkSeatNumber(seatNumber)){
            //if true seat number is valid
              int row = seatNumber.charAt(0) - '1';
            int col = seatNumber.charAt(1) - 'A';
            if(seatMap[row][col] == '.'){
                //this seat is free
                seatMap[row][col] = 'X';
                return true;
            }//if the seat is already reserved
            else{
               return false; 
            }
            
          }
          return false;
    }

    /**
     * Returns true if seatNumber is freed successfully, false if the seat is already free
     * @param seatNumber number of the seat to be checked
     */
     public boolean freeSeat(String seatNumber)
        throws InvalidSeatException{
          if(checkSeatNumber(seatNumber)){
            //if true seat number is valid
              int row = seatNumber.charAt(0) - '1';
            int col = seatNumber.charAt(1) - 'A';
            if(seatMap[row][col] == 'X'){
                //this seat is reserved
                seatMap[row][col] = '.';
                return true;
            }//if the seat is already reserved
            else{
               return false; 
            }
            
          }
          return false;
    }

    /**
     * writes the contents of the array seatMap to the file filename.
     * @param filename takes contents written from array seatMap 
     */
    public void saveMap(String filename){
        File file = new File(filename);
        try{
            PrintWriter writeFile = new PrintWriter(file);
            for(int i = 0; i < seatMap.length; i++){
                for(int j = 0; j <seatMap[i].length; j++){
                    writeFile.print(seatMap[i][j] + " ");
                }
                writeFile.println();
            }
            writeFile.close();
        }
        catch(FileNotFoundException e){
            System.out.println("Error in writing to file.");
        }
    }

    /**
     * toString method
     * @return a formatted string with all the rows, columns, and seats
     */
    public String toString(){
        String out = "\tA\tB\tC\tD\tE\tF\tG\tH\n";
         for(int i = 0; i < seatMap.length; i++){
                out += i+1 + "\t";
                for(int j = 0; j <seatMap[i].length; j++){
                    out += seatMap[i][j] + "\t";
                }
                out += "\n";
            }
            return out;
    }
}