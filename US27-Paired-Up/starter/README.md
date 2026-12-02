# Paired Up

[Official USACO Silver problem](https://usaco.org/index.php?page=viewproblem2&cpid=738)

Read N groups from pairup.in. Each pair x y describes x cows with milk output y. N is from 1 through 100,000, output y is from 1 through 1,000,000,000, and the total count is even and at most 1,000,000,000. Empty groups are ignored. If no cows are present the answer is zero. Otherwise pair all cows to minimize the largest sum of any pair. Write that minimum maximum to pairup.out.

Sort groups by output. Pair the lowest and highest remaining output, consuming the smaller remaining count on every step. If the two extremes were previously matched to different partners, pair the extremes and pair the two former partners together. Neither new sum exceeds the old sum involving the largest output. This permits the greedy choice. When the pointers meet, any remaining cows share the same output, so each of their pairs has twice that output. Work is O(N log N) time and O(N) space with no expansion of the groups.

In the practice input the expanded outputs would be 3,4,4,4,7,7. Pair 3 with 7, then 4 with 7, then the two remaining 4s. The largest sum is 11. Verify a tiny case by enumerating pairings. Include one group, repeated outputs, and a group whose count remains positive after its first pairing.

Complete minimumMaximum in Main.java. An unfinished attempt exits 2 and preserves any existing answer.

Use JDK 17 or newer. Run from this directory:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror Main.java
    java Main

After a successful exit, compare pairup.out with sample.expected.
