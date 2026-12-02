# Bovine Genomics

[Official USACO Silver problem](https://usaco.org/index.php?page=viewproblem2&cpid=739)

Read N and M from cownomics.in, followed by N spotted rows and N plain rows. N is from 1 through 500 and M is from 3 through 50. Each row contains M letters from A, C, G and T. Choose three distinct columns in increasing order and compare the three-letter patterns in the two groups. Count the column triples whose spotted and plain pattern sets are disjoint. Write the count to cownomics.out.

There are 4³ = 64 possible patterns. Encode the letters as 0 through 3 and combine three values into one base-four index. Use one bit of a 64-bit mask for each spotted pattern. If a plain pattern has a set bit, it collides and its column triple cannot distinguish the groups. Enumerate each increasing triple exactly once. Work is O(N M³) time and there is constant auxiliary space beyond the input.

Only column 4 differs between the practice rows AAAA and AAAT. Exactly three triples contain that final column, so the answer is 3. Compare with literal three-letter strings on tiny inputs, and try identical full rows, all four letters and a pattern with index 63.

Complete distinguishingTriples in Main.java. An unfinished attempt exits 2 and preserves any existing answer.

Use JDK 17 or newer. Run from this directory:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror Main.java
    java Main

After a successful exit, compare cownomics.out with sample.expected.
