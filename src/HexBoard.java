/****************************************************************************
 *  This class manages an N-by-N hex game board .
 ****************************************************************************/
public class HexBoard {
    int N;
    int[][] board;
    int[][] uniqueId;
    int[] log;
    int unsetTiles;

    //create uf objects
    WeightedQuickUnionUF uf1;
    WeightedQuickUnionUF uf2;

    //QuickFindUF quf;
    //QuickFindUF quf2;

    int rowcolto1D(int row, int col){
        return col + (row * N);
    }
    public HexBoard(int N) {
        if (N < 2){
            throw new ArithmeticException("Board size has to be N >= 2");
        }else{
            this.N = N;
            this.board = new int[N][N];
            this.uniqueId = new int[N][N];
            this.unsetTiles = N * N;

            this.uf1 = new WeightedQuickUnionUF((N*N)+4);
            this.uf2 = new WeightedQuickUnionUF((N*N));

            //quf = new QuickFindUF((N*N) + 4);
            //quf2 = new QuickFindUF((N*N));
        }
    }
    public int getPlayer(int row, int col) {
        return board[row][col];
    }

    public boolean isSet(int row, int col) {
        return board[row][col] != 0;
    }
    public boolean isOnWinningPath(int row, int col) {
        return uf2.connected(rowcolto1D(log[0], log[1]), rowcolto1D(row, col));
    }
    public void setTile(int row, int col, int player) {
        board[row][col] = 0;
        if (board[row][col]!=player){
            board[row][col] = player;
            uniqueId[row][col] = rowcolto1D(row, col);
            log = new int[]{row,col};
        }

        unsetTiles--;

        int tileAbove  = row - 1;
        int tileBelow = row + 1;
        int tileLeft = col + 1;
        int tileRight = col -1;

        if (tileAbove >= 0 && board[tileAbove][col] == board[row][col]) {
            uf1.union(uniqueId[tileAbove][col], uniqueId[row][col]);
            uf2.union(uniqueId[tileAbove][col], uniqueId[row][col]);
            //quf.union(uniqueId[tileAbove][col], uniqueId[row][col]);
        }
        if (tileAbove >= 0 && tileLeft < N && board[tileAbove][tileLeft] == board[row][col]) {
            uf1.union(uniqueId[row][col], uniqueId[tileAbove][tileLeft]);
            uf2.union(uniqueId[row][col], uniqueId[tileAbove][tileLeft]);
            //quf.union(uniqueId[row][col], uniqueId[tileAbove][tileLeft]);
        }
        if (tileRight >= 0 && board[row][tileRight] == board[row][col]) {
            uf1.union(uniqueId[row][tileRight], uniqueId[row][col]);
            uf2.union(uniqueId[row][tileRight], uniqueId[row][col]);
            //quf.union(uniqueId[row][tileRight], uniqueId[row][col]);
        }
        if (tileBelow < N && board[row][col] == board[tileBelow][col]) {
            uf1.union(uniqueId[row][col], uniqueId[tileBelow][col]);
            uf2.union(uniqueId[row][col], uniqueId[tileBelow][col]);
            //quf.union(uniqueId[row][col], uniqueId[tileBelow][col]);
        }
        if (tileBelow < N && tileRight >=0 && board[row][col] == board[tileBelow][tileRight]) {
            uf1.union(uniqueId[row][col], uniqueId[tileBelow][tileRight]);
            uf2.union(uniqueId[row][col], uniqueId[tileBelow][tileRight]);
            //quf.union(uniqueId[row][col], uniqueId[tileBelow][tileRight]);
        }
        if (tileLeft < N && board[row][col] == board[row][tileLeft]) {
            uf1.union(uniqueId[row][col], uniqueId[row][tileLeft]);
            uf2.union(uniqueId[row][col], uniqueId[row][tileLeft]);
            //quf.union(uniqueId[row][col], uniqueId[row][tileLeft]);
        }
        if (row == 0 && board[row][col] == 2) {
            uf1.union(uniqueId[row][col], (N*N) + 2); // top virtual node for player 2
        }
        if (row == N - 1 && board[row][col] == 2) {
            uf1.union(uniqueId[row][col], (N*N) + 3); // bottom virtual node for player 2
        }
        if (col == 0 && board[row][col] == 1) {
            uf1.union(uniqueId[row][col], (N*N));
            //quf.union(uniqueId[row][col], (N*N));
        }
        if (col == N - 1 && board[row][col] == 1) {
            uf1.union(uniqueId[row][col], (N*N) + 1);
            //quf.union(uniqueId[row][col], (N*N) + 1);
        }


    }
    public boolean hasPlayer1Won() {
        return uf1.connected((N*N), (N*N)+1);
        //return quf.connected((N*N), (N*N)+1);

    }
    public boolean hasPlayer2Won() {
        return uf1.connected((N*N) + 2, (N*N) + 3);
        //return quf.connected((N*N) + 2, (N*N)+3);
    }
    public int numberOfUnsetTiles() {
        return unsetTiles;
    }
}
