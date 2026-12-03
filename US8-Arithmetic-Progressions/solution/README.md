# Arithmetic Progressions

[USACO Training Gateway](https://usaco.training/)

Read the length N (3 through 25) and bound M (1 through 250) from ariprog.in. A bisquare has form p² + q², where p and q are integers from 0 through M. Find every sequence of N bisquares starting at a and increasing by the same positive difference b. Write a and b to ariprog.out, one pair per line. Sort by b and then by a. Write NONE if no sequence exists.

Mark membership in a boolean table from 0 to 2M². Generate a sorted list of the marked values to avoid testing other starts. For a given difference b, the largest legal start is 2M² − (N − 1)b. Check the endpoint first, then check every interior term. Testing b in order and visiting the starts in order produces the required ordering without a separate sort.

For N = 3 and M = 2, the bisquares are 0, 1, 2, 4, 5 and 8. The first output pair is 0 1 because 0, 1 and 2 are all present. The line 0 4 is also valid because 0, 4 and 8 are present. Trace why 1 1 fails even though 1 and 2 are bisquares. Compare N = 4 and M = 1, which has no solution. For small bounds, check the result by enumerating pairs of distinct bisquares as the first and second terms.

Use JDK 17 or newer in this folder:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror Main.java
    java -ea -Xmx256m Main

After the command succeeds, compare ariprog.out with sample.expected.

Each pair is visited once. An endpoint above the table cannot be valid, so skipping such a pair preserves completeness. The boolean table and the list of starts require O(M²) space. Pairs stream to a temporary file, which replaces the previous answer after a successful run.
