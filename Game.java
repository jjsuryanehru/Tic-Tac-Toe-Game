                // Tic-Tac-Toe Game in Java

import java.util.*;

public class Game 
{
    public static String[] board ; // Board 

    public static String turn ; // Turn 

    // To Check Winner or Not
    public static String toCheckWinner(){
        
        for(int i = 0 ; i < 9 ; i ++)
        {
            String line = null ; // line to check any of the row or column to display the "X" | "O"

            switch(i)
            {
                // Row of the Board 
                case 1:
                    line = board[0] + board[1] + board[2] ;
                    break ;
                case 2:
                    line = board[3] + board[4] + board[5] ;
                    break ;
                case 3:
                    line = board[6] + board[7] + board[8] ;
                    break ;

                // Column of the Board 
                case 4:
                    line = board[0] + board[3] + board[6] ;
                    break ;
                case 5:
                    line = board[1] + board[4] + board[7] ;
                    break ;
                case 6:
                    line = board[2] + board[5] + board[8] ;
                    break ;

                // Diagonal of the Board 
                case 7:
                    line = board[0] + board[4] + board[8] ;
                    break ;
                case 8:
                    line = board[6] + board[4] + board[2] ;
                    break ;
                
            }

            // For X in Winner
            if("XXX".equals(line))
                return "X" ;
            
            // For O in Winner
            else if("OOO".equals(line))
                return "O" ;
        }

        // Not Matched to "X" | "O" (Draw Match)
        for(int i = 1 ; i < 10 ; i ++)
        {
            boolean res = false ;
            for(String b : board)
            {
                if(String.valueOf(i).equals(b))
                {
                    res = true ;
                    break ;
                }
            }
            if(res)
                break ;
            else if( i == 9)
                return "Draw" ;
        }

        // check remaing number in borad is true 
        System.out.println(turn + "'s turn; enter a slot number to place " + turn + " in:");
        return null;
    } 

   

    // Print Board 
    public static void toPrintBoard()
    {
        System.out.println(" | --- | --- | --- |");
        System.out.println(" |  " + board[0] + "  |  " + board[1] + "  |  " + board[2] + "  |");
        System.out.println(" |  " + board[3] + "  |  " + board[4] + "  |  " + board[5] + "  |");
        System.out.println(" |  " + board[6] + "  |  " + board[7] + "  |  " + board[8] + "  |");
        System.out.println(" | --- | --- | --- |");

    }

    // Main Method
    public static void main(String[] args)
    {
        // Scanner class to create object scan
        Scanner scan = new Scanner(System.in) ;

        board = new String[9] ; // Board size declare 

        turn = "X" ;  // Turn Declare first

        String winner = null ; 

        for(int i = 0 ; i < 9 ; i ++)
            board[i] = String.valueOf(i + 1) ;
        
        System.out.println("\n\n\t Welcome to Tic-Tac-Toe Game \n") ; // Greating

        toPrintBoard() ;  // Display the Board

        System.out.println("\n X will play first. Enter a slot number to place X in : "); // First start the X player


        // winner is null to run the repeatly and winner to announce to stop
        while(winner == null) 
        {
            int userInput ; // User Input variable
            try{
                userInput = scan.nextInt() ; // user get input 

                if( ! ( userInput > 0 && userInput < 10 ) )
                {
                    System.out.println("Invalid Input, Re-Enter a slot number : ") ;
                    continue ; 
                }

                // board to matched 

                if( board[userInput - 1].equals(String.valueOf(userInput)))
                {
                    board[userInput - 1] = turn ;

                    turn = turn.equals("X") ? "O" : "X" ; // turn alternative to perform

                    toPrintBoard() ;  // Display the Board

                    winner = toCheckWinner() ;
                }

                // board to not matched then to store ("X" | "O")
                else
                    System.out.println("Slot already taken, Re-Enter a slot number : ") ;
                    
            }
            catch (InputMismatchException e) // Invalid input to error not through ("String") 
            {
                System.out.println("Invalid input; re-enter slot number:");
                scan.nextLine(); // Clear the Invalid Input
            }
        }

        // Result :
        if(winner.equals("Draw"))
            System.out.println("It's Draw! Thanks for Playing.");
        else 
            System.out.println("Congratulation! " + winner + "'s have Won! Thanks for Playing.");

    }
}