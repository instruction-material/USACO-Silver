# Dance Mooves

[January 2021 USACO Silver, problem 1](https://usaco.org/index.php?page=viewproblem2&cpid=1086)

Read N positions (2 through 100,000), K swaps (1 through 200,000), then K pairs of positions a < b, numbered from 1. Cow i starts at i. Repeat the same list of swaps indefinitely. Print each cow's number of distinct visited positions on its own line, including its starting position.

Watch one whole round. Record the positions each cow visits and where it ends. The end positions form a permutation of the round's starting positions. If a cow ends where another cow began, its next round follows that starting position's recorded path. Walk each permutation cycle and union its recorded paths. Every cow in the cycle reaches the same union.

With four cows and swaps (1,2), (2,3), the first three cows are in one end-position cycle and each sees three positions. Cow 4 sees only its start. Trace two rounds and explain why the within-round visits matter even when a swap is undone before the round ends. On tiny cases, repeat the full swap list until the whole arrangement repeats and compare all counts.

Use JDK 17 or newer from this directory:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror -d classes src/main/java/Main.java
    java -ea -Xmx256m -cp classes Main < sample.in

Check a successful run's standard output against sample.expected. In PowerShell, use cmd /c "java -ea -Xmx256m -cp classes Main < sample.in" for redirection.

The reference uses the algorithm described above. Compare your own trace and changed cases with its results.
