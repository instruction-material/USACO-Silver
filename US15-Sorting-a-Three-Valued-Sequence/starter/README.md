# Sorting a Three-Valued Sequence

[USACO Training Gateway](https://usaco.training/)

Read N from sort3.in, followed by N integers drawn from 1, 2 and 3. N is 1 through 1,000. Any two positions may be exchanged in one step. Write the fewest exchanges needed to put the values in nondecreasing order as one integer and a newline to sort3.out.

Count values to locate the three target blocks. Record how many entries of each current value are in each target block. First swap misplacements that need each other's blocks. Each such swap fixes two positions, and there is an optimal plan that takes these two-cycles directly. The remaining balanced misplacements can only form three-cycles. Each three-cycle costs two swaps. The count table takes constant space beyond the input and the algorithm takes O(N) time.

For 2,3,1,2,1,3, swap positions 1 and 3, then positions 2 and 5. The two swaps fix four misplaced positions. Test an already sorted array and the pure three-cycle 2,3,1. On short arrays, compare with the first sorted state reached by searching all exchanges in breadth-first order.

Complete minimumSwaps in Main.java. An unfinished attempt exits 2 and preserves any existing output.

Use JDK 17 or newer. Run from this directory:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror Main.java
    java Main

After a successful exit, compare sort3.out with sample.expected.
