/****************************************************************************
 *  Command: HexBoardStats N0 N1 T
 *
 *  This program takes the board sizes N0,N1 and game count T as a command-line
 *  arguments. Then, the program runs T games for each board size N where
 *  N0 <= N <= N1 and where each play randomly chooses an unset tile to set in
 *  order to estimate the probability that player 1 will win.
 ****************************************************************************/

public class HexBoardStats {
    private int N0, N1, T;
    private double[] p1WinProb;
    private double[] p2WinProb;

    // Constructor runs the simulations
    public HexBoardStats(int N0, int N1, int T) {
        this.N0 = N0;
        this.N1 = N1;
        this.T = T;
        int size = N1 - N0 + 1;
        p1WinProb = new double[size];
        p2WinProb = new double[size];
        for (int i = 0; i < size; i++) {
            int N = N0 + i;
            int p1Wins = 0;
            int p2Wins = 0;
            for (int t = 0; t < T; t++) {
                HexBoard board = new HexBoard(N);
                int totalTiles = N * N;
                int[] rows = new int[totalTiles];
                int[] cols = new int[totalTiles];
                int idx = 0;
                for (int r = 0; r < N; r++) {
                    for (int c = 0; c < N; c++) {
                        rows[idx] = r;
                        cols[idx] = c;
                        idx++;
                    }
                }
                int remaining = totalTiles;
                int player = 1;
                while (remaining > 0) {
                    int move = StdRandom.uniform(remaining);
                    int row = rows[move];
                    int col = cols[move];
                    // Remove tile from list
                    rows[move] = rows[remaining - 1];
                    cols[move] = cols[remaining - 1];
                    remaining--;
                    board.setTile(row, col, player);
                    if (board.hasPlayer1Won()) {
                        p1Wins++;
                        break;
                    }
                    if (board.hasPlayer2Won()) {
                        p2Wins++;
                        break;
                    }
                    if (player == 1) {
                        player = 2;
                    } else {
                        player = 1;
                    }
                }
            }
            p1WinProb[i] = (double)p1Wins / T;
            p2WinProb[i] = (double)p2Wins / T;
        }
    }

    public int getN0() {
        return N0;
    }
    public int getN1() {
        return N1;
    }
    public int getT() {
        return T;
    }
    public double getP1WinProbabilityEstimate(int N) {
        int i = N - N0;
        if (i >= 0 && i < p1WinProb.length) {
            return p1WinProb[i];
        }
        return -1.0;
    }
    public double getP2WinProbabilityEstimate(int N) {
        int i = N - N0;
        if (i >= 0 && i < p2WinProb.length) {
            return p2WinProb[i];
        }
        return -1.0;
    }
    public static void main(String[] args) {
        // Check for correct number of arguments
        if (args.length != 3) {
            System.out.println("Usage: HexBoardStats N0 N1 T");
            return;
        }
        int N0 = Integer.parseInt(args[0]);
        int N1 = Integer.parseInt(args[1]);
        int T = Integer.parseInt(args[2]);
        HexBoardStats stats = new HexBoardStats(N0, N1, T);
        for (int N = N0; N <= N1; N++) {
            System.out.println("Board size " + N + ": P1 win=" + stats.getP1WinProbabilityEstimate(N) + ", P2 win=" + stats.getP2WinProbabilityEstimate(N));
        }
    }
}
