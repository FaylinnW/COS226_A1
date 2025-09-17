import edu.princeton.cs.algs4.QuickUnionUF;

public class Percolation {
    // boolean array to store state (opened or closed) of each site
    private boolean[][] opened;

    // union find data structure to manage connected sites
    // private WeightedQuickUnionUF uf;
    private QuickUnionUF qf;

    // virtual top
    private int top;

    // virtual bottom
    private int bottom;

    // size of grid
    private int size;

    // keep track of open sites
    private int openSites;

    // creates n-by-n grid, with all sites initially blocked
    public Percolation(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n bust be greater than 0");
        }
        size = n;
        openSites = 0;
        top = size * size;
        bottom = size * size + 1;
        opened = new boolean[size][size];
        // uf = new WeightedQuickUnionUF(size * size + 2);
        qf = new QuickUnionUF(size * size + 2);

    }

    // opens the site (row, col) if it is not open already
    public void open(int row, int col) {
        isValid(row, col);
        if (isOpen(row, col)) {
            return;
        }
        opened[row][col] = true;
        openSites++;
        int current = oneDindex(row, col);
        if (row == 0) {
            // uf.union(current, top);
            qf.union(current, top);

        }
        if (row == size - 1) {
            // uf.union(current, bottom);
            qf.union(current, bottom);

        }
        if (row > 0 && isOpen(row - 1, col)) {
            // uf.union(current, oneDindex(row - 1, col));
            qf.union(current, oneDindex(row - 1, col));

        }
        if (col > 0 && isOpen(row, col - 1)) {
            // uf.union(current, oneDindex(row, col - 1));
            qf.union(current, oneDindex(row, col - 1));

        }
        if (row < size - 1 && isOpen(row + 1, col)) {
            // uf.union(current, oneDindex(row + 1, col));
            qf.union(current, oneDindex(row + 1, col));

        }
        if (col < size - 1 && isOpen(row, col + 1)) {
            // uf.union(current, oneDindex(row, col + 1));
            qf.union(current, oneDindex(row, col + 1));

        }
    }

    // is the site (row, col) open?
    public boolean isOpen(int row, int col) {
        isValid(row, col);
        return opened[row][col];
    }

    // is the site (row, col) full?
    public boolean isFull(int row, int col) {
        isValid(row, col);
        // return isOpen(row, col) && (uf.find(top) == uf.find(oneDindex(row, col)));
        return isOpen(row, col) && (qf.find(top) == qf.find(oneDindex(row, col)));

    }

    // returns the number of open sites
    public int numberOfOpenSites() {
        return openSites;
    }

    // does the system percolate?
    public boolean percolates() {
        // return uf.find(top) == uf.find(bottom);
        return qf.find(top) == qf.find(bottom);

    }

    // convert 2D index to 1D index
    private int oneDindex(int row, int col) {
        return row * size + col;
    }

    // check if row and col are at valid indices
    private void isValid(int row, int col) {
        if (row >= size || row < 0 || col >= size || col < 0) {
            throw new IllegalArgumentException("Indices out of Bounds");
        }
    }

    public static void main(String[] args) {
        Percolation percolation = new Percolation(2);
        percolation.open(0, 1);
        percolation.open(1, 1);
        System.out.println(percolation.percolates());
    }
}
