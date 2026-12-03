# Closest Cow Wins

[December 2021 USACO Silver, problem 1](https://usaco.org/index.php?page=viewproblem2&cpid=1158)

Read K patches, M rival cows and N cows to place. Each count is from 1 through 200,000. Read K position-value pairs and M rival positions. All patch and rival positions are distinct integers from 0 through 1,000,000,000, and values are nonnegative and at most 1,000,000,000. New cow positions may be fractional. A patch belongs to the closer side, with ties awarded to the rival. Print the maximum total value using 64-bit arithmetic.

Rival cows divide the line into independent gaps. One cow can claim the full value of an unbounded end gap. In a bounded gap of length L, a cow can win a contiguous block of patches whose span is strictly less than L/2. Use a sorted sliding window to find the best such block. Up to two placed cows can win the whole gap, so its two gains are the best one-cow value and the gap total minus that value. The first gain is at least the second, which makes taking the largest gains across the gaps feasible.

With rivals at 0 and 10 and patches at 2, 6 and 7 of values 7, 6 and 5, one cow can win the patches at 2 and 6 for 13. Winning the patches at 2 and 7 together would require beating a tie at exactly half the gap. With two cows all three can be won for 18. Trace the window when the right edge moves to 7 and compare tiny cases by enumerating candidate placements between the boundary points where ownership changes.

Use JDK 17 or newer from this directory:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror -d classes src/main/java/Main.java
    java -ea -Xmx256m -cp classes Main < sample.in

Check a successful run's standard output against sample.expected. In PowerShell, use cmd /c "java -ea -Xmx256m -cp classes Main < sample.in" for redirection.

The reference uses the algorithm described above. Compare your own trace and changed cases with its results.
