import java.util.ArrayList;
import java.util.Random;

public class MCTS {

    private int maxSimulations;
    private Random random = new Random();

    public MCTS(int simulations) {
        this.maxSimulations = simulations;
    }

    private class Node {
        int[][] board;
        int col;
        int player;
        Node parent;
        ArrayList<Node> children;
        ArrayList<Integer> untriedMoves;
        int visits;
        double wins;

        public Node(int[][] board, int col, int player, Node parent) {
            this.board = copyBoard(board);
            this.col = col;
            this.player = player;
            this.parent = parent;
            this.children = new ArrayList<>();
            this.untriedMoves = getValidMoves(this.board);
            this.visits = 0;
            this.wins = 0.0;
        }
    }

    public int chooseMove(ConnectFourGame game, int player) {
        if (game.checkWinner(1) || game.checkWinner(2) || game.isDraw()) {
            return -1;
        }

        int prevPlayer;
        if (player == 1) {
            prevPlayer = 2;
        } else {
            prevPlayer = 1;
        }

        Node root = new Node(game.board, -1, prevPlayer, null);

        for (int i = 0; i < maxSimulations; i++) {
            Node node = root;

            // 1. Selection
            while (node.untriedMoves.isEmpty() && !node.children.isEmpty()) {
                node = selectBestChild(node);
            }

            // 2. Expansion
            if (!node.untriedMoves.isEmpty() && !isTerminal(node.board)) {
                int index = random.nextInt(node.untriedMoves.size());
                int move = node.untriedMoves.remove(index);

                int nextPlayer;
                if (node.player == 1) {
                    nextPlayer = 2;
                } else {
                    nextPlayer = 1;
                }

                int[][] newBoard = copyBoard(node.board);
                makeMove(newBoard, move, nextPlayer);

                Node child = new Node(newBoard, move, nextPlayer, node);
                node.children.add(child);
                node = child;
            }

            // 3. Simulation
            int winner = simulate(node.board, node.player);

            // 4. Backpropagation
            while (node != null) {
                node.visits++;
                if (winner == node.player) {
                    node.wins += 1.0;
                } else if (winner == 0) {
                    node.wins += 0.5;
                }
                node = node.parent;
            }
        }

        int bestCol = -1;
        int mostVisits = -1;

        for (int i = 0; i < root.children.size(); i++) {
            Node child = root.children.get(i);
            if (child.visits > mostVisits) {
                mostVisits = child.visits;
                bestCol = child.col;
            }
        }

        return bestCol;
    }

    private Node selectBestChild(Node node) {
        Node bestChild = null;
        double bestValue = -999999.0;
        double c = Math.sqrt(2);

        for (int i = 0; i < node.children.size(); i++) {
            Node child = node.children.get(i);
            double uct = (child.wins / child.visits) + c * Math.sqrt(Math.log(node.visits) / child.visits);
            if (uct > bestValue) {
                bestValue = uct;
                bestChild = child;
            }
        }
        return bestChild;
    }

    private int simulate(int[][] board, int lastPlayer) {
        int[][] simBoard = copyBoard(board);
        int currentPlayer = lastPlayer;

        while (true) {
            if (checkWinner(simBoard, 1)) {
                return 1;
            }
            if (checkWinner(simBoard, 2)) {
                return 2;
            }

            ArrayList<Integer> validMoves = getValidMoves(simBoard);
            if (validMoves.isEmpty()) {
                return 0;
            }

            if (currentPlayer == 1) {
                currentPlayer = 2;
            } else {
                currentPlayer = 1;
            }

            int randomMove = validMoves.get(random.nextInt(validMoves.size()));
            makeMove(simBoard, randomMove, currentPlayer);
        }
    }

    private int[][] copyBoard(int[][] board) {
        int[][] copy = new int[6][7];
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                copy[row][col] = board[row][col];
            }
        }
        return copy;
    }

    private ArrayList<Integer> getValidMoves(int[][] board) {
        ArrayList<Integer> moves = new ArrayList<>();
        for (int col = 0; col < 7; col++) {
            if (board[0][col] == 0) {
                moves.add(col);
            }
        }
        return moves;
    }

    private void makeMove(int[][] board, int col, int player) {
        for (int row = 5; row >= 0; row--) {
            if (board[row][col] == 0) {
                board[row][col] = player;
                break;
            }
        }
    }

    private boolean isTerminal(int[][] board) {
        return checkWinner(board,1) || checkWinner(board, 2) || getValidMoves(board).isEmpty();
    }

    private boolean checkWinner(int[][] board, int player) {
        // Horizontal
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] == player && board[row][col + 1] == player &&
                    board[row][col + 2] == player && board[row][col + 3] == player) {
                    return true;
                }
            }
        }

        // Vertical
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 7; col++) {
                if (board[row][col] == player && board[row + 1][col] == player &&
                    board[row + 2][col] == player && board[row + 3][col] == player) {
                    return true;
                }
            }
        }

        // Diagonal down-right
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] == player && board[row + 1][col + 1] == player &&
                    board[row + 2][col + 2] == player && board[row + 3][col + 3] == player) {
                    return true;
                }
            }
        }

        // Diagonal up-right
        for (int row = 3; row < 6; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] == player && board[row - 1][col + 1] == player &&
                    board[row - 2][col + 2] == player && board[row - 3][col + 3] == player) {
                    return true;
                }
            }
        }

        return false;
    }
}
