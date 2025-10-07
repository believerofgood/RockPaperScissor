import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String playerA = "";
        String playerB = "";
        String playAgain = "Y";
        boolean done = false;
        boolean done2 = false;



        do {

               done = false;
               done2 = false;


            while (!done) {
                System.out.println("Enter move for Player A (R/P/S):");
                playerA = in.nextLine();
                if (playerA.equalsIgnoreCase("R") || playerA.equalsIgnoreCase("P") || playerA.equalsIgnoreCase("S")) {
                    done = true;
                }
            }


            while (!done2) {
                System.out.println("Enter move for Player B (R/P/S):");
                playerB = in.nextLine();
                if (playerB.equalsIgnoreCase("R") || playerB.equalsIgnoreCase("P") || playerB.equalsIgnoreCase("S")) {
                    done2 = true;
                }
            }

            // Compare moves and print result
            if (playerA.equalsIgnoreCase("R") && playerB.equalsIgnoreCase("S")) {
                System.out.println("Rock breaks Scissors – Player A wins");

            } else if (playerA.equalsIgnoreCase("P") && playerB.equalsIgnoreCase("R")) {
                System.out.println("Paper covers Rock – Player A wins");

            } else if (playerA.equalsIgnoreCase("S") && playerB.equalsIgnoreCase("P")) {
                System.out.println("Scissors cuts Paper – Player A wins");

            } else if (playerB.equalsIgnoreCase("R") && playerA.equalsIgnoreCase("S")) {
                System.out.println("Rock breaks Scissors – Player B wins");

            } else if (playerB.equalsIgnoreCase("P") && playerA.equalsIgnoreCase("R")) {
                System.out.println("Paper covers Rock – Player B wins");

            } else if (playerB.equalsIgnoreCase("S") && playerA.equalsIgnoreCase("P")) {
                System.out.println("Scissors cuts Paper – Player B wins");
            } else if (playerA.equalsIgnoreCase(playerB)) {



            } else if (playerA.equalsIgnoreCase("S") && playerB.equalsIgnoreCase("S")) {
                System.out.println("Scissors vs Scissors it's a Tie!");
            }

             else if (playerA.equalsIgnoreCase("P") && playerB.equalsIgnoreCase("P")) {
            System.out.println("Papers vs Paper it's a Tie!");
            }

         else if (playerA.equalsIgnoreCase("R") && playerB.equalsIgnoreCase("R")) {
            System.out.println("Rocks vs Rocks it's a Tie!");
        }

            System.out.println("Would you like to continue playing? [Y/N]");
            playAgain = in.nextLine();

        } while (playAgain.equalsIgnoreCase("Y"));





































    }}
