import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;
import edu.princeton.cs.algs4.StdStats;
import edu.princeton.cs.algs4.Stopwatch;


public class PercolationStats {
    // double array to hold percolation threshold fractions for each trial
    private double[] fractions;

    // number of trials
    private int experimentCount;

    // perform independent trials on an n-by-n grid
    public PercolationStats(int n, int trials) {
        if (n <= 0 || trials <= 0) {
            throw new IllegalArgumentException("n and trials bust be greater than 0");
        }
        experimentCount = trials;
        fractions = new double[trials];
        for (int i = 0; i < experimentCount; i++) {
            Percolation pr = new Percolation(n);
            int openSites = 0;

            while (!pr.percolates()) {
                int row = StdRandom.uniformInt(n);
                int col = StdRandom.uniformInt(n);
                if (!pr.isOpen(row, col)) {
                    pr.open(row, col);
                    openSites++;
                }
            }
            double fraction = (double) openSites / (n * n);
            fractions[i] = fraction;
        }
    }

    // sample mean of percolation threshold
    public double mean() {
        return StdStats.mean(fractions);
    }

    // sample standard deviation of percolation threshold
    public double stddev() {
        return StdStats.stddev(fractions);
    }

    // low endpoint of 95% confidence interval
    public double confidenceLow() {
        return mean() - ((1.96 * stddev()) / Math.sqrt(experimentCount));
    }

    // high endpoint of 95% confidence interval
    public double confidenceHigh() {
        return mean() + ((1.96 * stddev()) / Math.sqrt(experimentCount));
    }

    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        int trials = Integer.parseInt(args[1]);
        Stopwatch stopwatch = new Stopwatch();

        PercolationStats percolationStats = new PercolationStats(n, trials);

        StdOut.println("mean() = " + percolationStats.mean());
        StdOut.println("stddev() = " + percolationStats.stddev());
        StdOut.println("confidenceLow() = " + percolationStats.confidenceLow());
        StdOut.println("confidenceHigh() = " + percolationStats.confidenceHigh());
        StdOut.println("elapsed time = " + stopwatch.elapsedTime());
    }
}
