# Superprime Rib

[USACO Training Gateway](https://usaco.training/)

Read N, a digit count from 1 through 8, from sprime.in. A qualifying positive integer has exactly N decimal digits and every nonempty left prefix is prime. Write all qualifying integers in increasing order, one per line, to sprime.out.

Begin with 2, 3, 5 and 7. Extend a surviving prefix with 1, 3, 7 or 9, and test the new number for primality before recurring. Every multi-digit prime ends in one of those four digits. A composite prefix rules out every extension of that prefix. Visit digits in increasing order to emit fixed-length values in numerical order. Test divisors through the square root of each candidate. Recursion uses O(N) stack space, excluding the result list. Its work is proportional to the number of attempted extensions times their trial-division cost.

For N=2, trace why 23 and 29 survive while 21 and 27 are cut at their own prefix. Check the complete list in sample.expected. For small N, enumerate every N-digit integer and use a sieve to check all prefixes independently. Include N=1, where the output begins with 2.

Complete superprimes in Main.java. An unfinished attempt exits 2 and preserves any existing output.

Use JDK 17 or newer. Run from this directory:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror Main.java
    java Main

After a successful exit, compare sprime.out with sample.expected.
