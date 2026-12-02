# Help Cross

[Official USACO Silver problem](https://usaco.org/index.php?page=viewproblem2&cpid=714)

Read C and N (1 through 20,000 each) from helpcross.in, followed by C chicken times and N cow windows as pairs A B. Times range from 0 through 1,000,000,000, A ≤ B, and equal times are valid. A chicken can match one cow whose window contains its time, including the endpoints. A cow can match one chicken. Write the maximum number of pairs to helpcross.out.

Sort chicken times and cow windows by their start. At each time, add windows with start ≤ time to a min-heap of end times. Discard ends strictly before that time. Match the available cow that ends earliest. If an optimal matching used another available cow at this point and the earliest-ending cow later, exchanging the assignments remains feasible because the other cow ends at least as late. If the earliest-ending cow was unmatched, it can take the current slot without lowering the number of pairs. Sorting and the heap take O((C + N) log(C + N)) time.

At times 1, 1 and 4, the windows [1,1], [0,4] and [4,4] allow three pairs. Trace the heap after each chicken, then test equal times and expiration at an endpoint. For small cases enumerate all legal pairings.

Complete maximumPairs in Main.java. An unfinished attempt exits 2 and preserves any existing answer.

Use JDK 17 or newer. Run from this directory:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror Main.java
    java Main

After a successful exit, compare helpcross.out with sample.expected.
