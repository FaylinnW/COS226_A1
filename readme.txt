Programming Assignment 1: Percolation


Answer these questions after you implement your solution.

/* *****************************************************************************
 *  What computer science and programming background do you have?
 *  Check all that apply.
 **************************************************************************** */
 [ ]  COS 126
 [x]  COS 217
 [ ]  COS 226 (started, but did not complete)
 [x]  ECE 115
 [ ]  AP Computer Science A
 [ ]  AP Computer Science Principles
 [ ]  Passed COS placement exam
 [ ]  Algorithms, Part I on Coursera
 [ ]  Algorithms, Part II on Coursera
 [ ]  Competed in programming contests


/* *****************************************************************************
 *  What Java programming environment are you using?
 *  Check all that apply.
 **************************************************************************** */
 [ ]  macOS
 [x]  Windows
 [ ]  Linux
 [x]  IntelliJ
 [ ]  Eclipse
 [ ]  Visual Studio
 [ ]  Other (please specify) __________________________________


/* *****************************************************************************
 *  Describe the data structures (i.e., instance variables) you used to
 *  implement the Percolation API.
 **************************************************************************** */
- I used a 2D boolean array called 'opened' to represent the grid, where each
element corresponds to the site's position (row, col) and tracks whether the
site is open or not.

- I used a WeightedQuickUnionUF object called 'uf' to manage the connectivity
between open sites

- Two integers called 'top' and 'bottom' represent the index of a virtual top
and bottom site in order to efficiently check for percolation

- An integer called 'size' represents dimension of the grid

- An integer called 'openSites' in order to count the number of open sites

/* *****************************************************************************
 *  Briefly describe the algorithms you used to implement the constructor
 *  and each method in the Percolation API.
 **************************************************************************** */

Percolation():
- Initializes an n-by-n grid with all sites initially blocked and sets up
instance variables.

open():
- Based on the site input (row, col), it checks if it is valid and if it is then it
marks site as open. Then it increments openSites by 1 and connects the site to
its open neighbors (up, down, left, right) in the uf. If the site is in top or
bottom row, it is connected to virtual top or bottom site.

isOpen():
- Checks if the site (row, col) is valid. If it is, then it returns true if
site is open by checking 'opened' array

isFull():
- Checks if site (row, col) is valid. If it is, then it returns true if site
is full. It does this by checking if site is open and if it is connected to
top site in uf.

numberOfOpenSites():
- Returns openSites counter which provides the number of open sites.

percolates():
- Returns true if virtual top and virtual bottom are connected in uf structure.

/* *****************************************************************************
 *  First, implement Percolation using QuickFindUF.
 *  What is the largest value of n that PercolationStats can handle in
 *  less than one minute on your computer when performing T = 100 trials?
 *
 *  Fill in the table below to show the values of n that you used and the
 *  corresponding running times. Use at least 5 different values of n.
 **************************************************************************** */

 T = 100

 n      time (seconds)
--------------------------
1000    130.467
900     87.538
450     68.014
425     57.984
435     62.606
434     61.367
433     59.603

The largest value of n is around 433

/* *****************************************************************************
 *  Describe the strategy you used for selecting the values of n.
 **************************************************************************** */
Picked a starting n number of 1000 and saw elasped time was too high. Decreased
n by 100 to n = 900, still too high. Halved it so n = 450 and got close to 60
seconds, so then I chose n = 425 since it is between 400 and 450 and as a result
got even closer to goal. Increased by 10 so n = 435 and decreased by one until
I got to an answer.


/* *****************************************************************************
 *  Next, implement Percolation using WeightedQuickUnionUF.
 *  What is the largest value of n that PercolationStats can handle in
 *  less than one minute on your computer when performing T = 100 trials?
 *
 *  Fill in the table below to show the values of n that you used and the
 *  corresponding running times. Use at least 5 different values of n.
 **************************************************************************** */

 T = 100

 n          time (seconds)
--------------------------
1000        81.088
900         55.414
910         56.724
920         66.302
915         60.383
914         59.545

 The largest value of n is around 914

/* *****************************************************************************
 *  Describe the strategy you used for selecting the values of n.
 *  If it's the same strategy as for QuickFindUF, just write "same".
 **************************************************************************** */
Picked a starting n number of 1000 and saw elasped time was too high. Decreased
n by 100 to n = 900, got pretty close to 60 seconds. Increased n by 10 each time
until got over 60 seconds. Then decreased n until I got to answer.


/* *****************************************************************************
 *  Known bugs / limitations.
 **************************************************************************** */
It's limitation is that it suffers from the backwash problem in which sites
connected to be virtual bottom may appear falsely full.

/* *****************************************************************************
 *  Describe any serious problems you encountered.
 **************************************************************************** */
Nothig in particular. I did struggle at the beginning figuring out the indexes
of the grid, but I figured it out in the end.


/* *****************************************************************************
 *  List any other comments here. Feel free to provide any feedback
 *  on how much you learned from doing the assignment, and whether
 *  you enjoyed doing it.
 **************************************************************************** */
:)
