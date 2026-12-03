# Hoof, Paper, Scissors

[January 2017 USACO Silver, problem 2](https://usaco.org/index.php?page=viewproblem2&cpid=691)

Read N (1 through 100,000) from hps.in, followed by the N opponent gestures H, P or S. Hoof beats scissors, scissors beats paper, and paper beats hoof. A tie earns zero wins. Choose a gesture for each round with at most one change. Write the maximum number of wins to hps.out.

A split after k rounds divides the game into the first k rounds and the rest. For either segment, playing the gesture that beats the opponent's most frequent choice wins exactly that frequency. Add the two largest counts to score the split. Include a split with an empty segment to allow playing the same gesture throughout.

For H, H, P, P, S, split after the second round. Play paper against the two hoof gestures, then scissors against the two paper gestures. This wins four rounds. Trace the counts when the split moves from two rounds to three and compare the score. Test a single round, all identical gestures and a case with tied counts. On a short input, independently try each of the nine gesture pairs at every split and compare the best score.

Use JDK 17 or newer from this folder:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror Main.java
    java -ea -Xmx256m Main

After a successful exit, compare hps.out with sample.expected.

Before each split, the two arrays count exactly the gestures on each side. Moving a gesture increments its left count and decrements its right count. The scan takes O(N) time and O(1) extra space beyond the input.
