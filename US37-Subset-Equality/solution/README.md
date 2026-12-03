# Subset Equality

[2022 US Open USACO Silver, problem 2](https://usaco.org/index.php?page=viewproblem2&cpid=1231)

Read two strings of up to 100,000 letters from a through r, then Q from 1 through 100,000, followed by Q distinct nonempty queries. Each query lists selected letters in strictly increasing order. For each query, delete unselected letters from both strings without changing the order of the retained letters. Print Y if the resulting strings match and N otherwise, with all answers on one line.

Precompute equality for each single letter and each pair. A difference in length after projection implies a mismatch in at least one letter's count. If two projections first disagree at letters a and b, keeping only those two letters preserves that disagreement. Thus a query matches exactly when every singleton and pair it contains matches.

For abac and baad, the query a keeps aa in both strings. The query ab keeps aba and baa, so it fails. The query cd keeps c and d, so it fails. The query e keeps empty strings on both sides, so it passes. Predict the four answers, then trace the first mismatch for ab. For tiny strings, compare against an independent implementation that builds both query projections directly.

Use JDK 17 or newer from this directory:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror -d classes src/main/java/Main.java
    java -ea -Xmx256m -cp classes Main < sample.in

Check the exit code and compare standard output with sample.expected. In PowerShell, use cmd /c "java -ea -Xmx256m -cp classes Main < sample.in" for redirection.

The reference advances both pointers past unselected characters without building extra strings. For alphabet size A, preprocessing takes O(A² × (|s| + |t|)), and checking a subset of k letters takes O(k²).
