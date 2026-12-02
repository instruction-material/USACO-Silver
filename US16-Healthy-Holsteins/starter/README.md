# Healthy Holsteins

[USACO Training Gateway](https://usaco.training/)

Read V from holstein.in, then V positive daily requirements, followed by G and G rows of V feed amounts. V is 1 through 25 and G is 1 through 15. Requirements are at most 1,000. Each feed amount is from 0 through 1,000. Choose each numbered feed at most once and meet or exceed every requirement. A valid contest input has an adequate set. Output the smallest set size followed by its increasing one-based indices on one line in holstein.out. Between equally small adequate sets, choose the lexicographically smallest index list.

Try sizes in increasing order. For a fixed size, choose indices in increasing order, track accumulated vitamins and backtrack by subtracting exactly what was added. Stop at the first adequate combination. A branch with too few remaining feeds cannot fill its remaining slots. The work is O(V × 2^G), with O(V + G) auxiliary space. This enumeration is small enough at G=15.

In the sample, feeds 1 and 2 meet both requirements, as do feeds 3 and 4. Each single feed misses a requirement. The answer is 2 1 2 because [1,2] precedes [3,4]. Check a case requiring every feed and one with zero contributions in some columns. For tiny inputs, enumerate bit masks and sort adequate sets by size and their index lists.

Complete minimumFeedSet in Main.java. An unfinished attempt exits 2 and preserves any existing output.

Use JDK 17 or newer. Run from this directory:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror Main.java
    java Main

After a successful exit, compare holstein.out with sample.expected.
