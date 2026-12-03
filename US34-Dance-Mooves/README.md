# Dance Mooves

[January 2021 USACO Silver, problem 1](https://usaco.org/index.php?page=viewproblem2&cpid=1086)

Read N positions (2 through 100,000), K swaps (1 through 200,000), then K pairs of positions a < b, numbered from 1. Cow i starts at i. Repeat the same list of swaps indefinitely. Print each cow's number of distinct visited positions on its own line, including its starting position.

Watch one whole round. Record the positions each cow visits and where it ends. The end positions form a permutation of the round's starting positions. If a cow ends where another cow began, its next round follows that starting position's recorded path. Walk each permutation cycle and union its recorded paths. Every cow in the cycle reaches the same union.

With four cows and swaps (1,2), (2,3), the first three cows are in one end-position cycle and each sees three positions. Cow 4 sees only its start. Trace two rounds and explain why the within-round visits matter even when a swap is undone before the round ends. On tiny cases, repeat the full swap list until the whole arrangement repeats and compare all counts.

Each Java 17 folder has a practice input and its exact expected result. Complete a learner attempt and check a changed case before consulting the reference.
