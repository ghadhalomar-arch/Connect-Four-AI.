import java.util.Scanner;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== CONNECT FOUR =====");
        System.out.println("1. Human vs Human");
        System.out.println("2. Human vs AI");
        System.out.println("3. AI vs AI");
        System.out.print("Choose a game mode: ");

        int choice = input.nextInt();

        if (choice == 1) {

            SwingUtilities.invokeLater(() -> new ConnectFourGUI_HvH());

        } else if (choice == 2) {

            SwingUtilities.invokeLater(() -> new ConnectFourGUI_HvA());

        } else if (choice == 3) {

            System.out.println("\n===== AI VS AI =====");
            System.out.println("1. Alpha-Beta vs Alpha-Beta");
            System.out.println("2. MCTS vs MCTS");
            System.out.println("3. Best Alpha-Beta vs Best MCTS");
            System.out.print("Choose an experiment: ");

            int experiment = input.nextInt();

            if (experiment == 1) {

                System.out.print("Enter Max depth (2, 6, 10): ");
                int maxDepth = input.nextInt();

                System.out.print("Enter Min depth (2, 6, 10): ");
                int minDepth = input.nextInt();

                Experiments.alphaBetaVsAlphaBeta(maxDepth, minDepth);

            } else if (experiment == 2) {

                System.out.print("Enter Max simulations (100, 1000, 2000): ");
                int maxSimulations = input.nextInt();

                System.out.print("Enter Min simulations (100, 1000, 2000): ");
                int minSimulations = input.nextInt();

                Experiments.mctsVsMcts(maxSimulations, minSimulations);

            } else if (experiment == 3) {

            	System.out.print("Enter best MCTS simulations (100, 1000, 2000): ");
                int simulations = input.nextInt();

                System.out.println("1. Alpha-Beta starts");
                System.out.println("2. MCTS starts");
                System.out.print("Choose which agent starts: ");

                int first = input.nextInt();

                if (first == 1) {
                    Experiments.alphaBetaVsMcts(6, simulations, true);
                } else if (first == 2) {
                    Experiments.alphaBetaVsMcts(6, simulations, false);
                } else {
                    System.out.println("Invalid choice.");
                }

            } else {

                System.out.println("Invalid experiment.");
            }

        } else {

            System.out.println("Invalid choice.");
        }

        input.close();
    }
}
