# Count Cross

[Official USACO Silver problem](https://usaco.org/index.php?page=viewproblem2&cpid=716)

Read N, K and R from countcross.in. The grid is N by N with 2 ≤ N ≤ 100. K is 1 through min(100, N²). Read R distinct roads between adjacent fields, then K distinct cow positions. Coordinates are one-based row and column pairs. A road blocks movement in both directions. Cows may move to cardinal neighbors inside the grid. Count unordered cow pairs in different road-free components and write the count to countcross.out.

Flood-fill each unseen field without crossing roads. Count cows in that component. If earlier components contained S cows and this contains X, add S×X to the answer and advance S. This counts each cross-component pair exactly once. Queue discovery takes O(N²) time and space on this grid.

In the practice grid, both roads separate the left column from the right column. Two cows on the left and one on the right give 2 pairs. Reverse the endpoints in a road record and predict the same result. Try no roads, a road bypassed via a longer route, and cows in three distinct components.

Complete countDistantPairs in Main.java. An unfinished attempt exits 2 and preserves any existing answer.

Use JDK 17 or newer. Run from this directory:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror Main.java
    java Main

After a successful exit, compare countcross.out with sample.expected.
