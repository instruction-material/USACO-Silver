# Hamming Codes

[USACO Training Gateway](https://usaco.training/usacogate)

Read N, B and D from hamming.in. Select N integers from 0 through 2ᴮ−1 (N from 1 through 64, B from 1 through 8, D from 1 through 7). Every pair of codewords must disagree in at least D bit positions. Find the lexicographically first increasing list. Write its codewords to hamming.out with ten per line, except for a shorter last line.

XOR gives a 1 where two bits differ, and a bit count gives their Hamming distance. Model each possible codeword as a vertex, connecting compatible pairs. Build a list in increasing order. For each candidate, keep only later codewords that are compatible with it and every earlier choice. If a prefix cannot fill the remaining slots, backtrack. The first complete list is lexicographically smallest because the search tries smaller choices first.

For N=4, B=3 and D=2, the answer is 0 3 5 6. Verify the six pairs. Try a perfect complement pair at D=B. For tiny bit widths, independently enumerate combinations and compare both the distances and the first matching list. A candidate-count bound can prune impossible prefixes. The reference also groups mutually incompatible candidates to bound how many more words any prefix can gain.

Use JDK 17 or newer from this directory:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror -d classes Main.java
    java -ea -Xmx256m -cp classes Main

Check a successful run's hamming.out against sample.expected.

The reference uses the algorithm described above. Compare your own trace and changed cases with its results.
