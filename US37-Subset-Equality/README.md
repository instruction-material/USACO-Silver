# Subset Equality

[2022 US Open USACO Silver, problem 2](https://usaco.org/index.php?page=viewproblem2&cpid=1231)

Read two strings of up to 100,000 letters from a through r, then Q from 1 through 100,000, followed by Q distinct nonempty queries. Each query lists selected letters in strictly increasing order. For each query, delete unselected letters from both strings without changing the order of the retained letters. Print Y if the resulting strings match and N otherwise, with all answers on one line.

Precompute equality for each single letter and each pair. A difference in length after projection implies a mismatch in at least one letter's count. If two projections first disagree at letters a and b, keeping only those two letters preserves that disagreement. Thus a query matches exactly when every singleton and pair it contains matches.

For abac and baad, the query a keeps aa in both strings. The query ab keeps aba and baa, so it fails. The query cd keeps c and d, so it fails. The query e keeps empty strings on both sides, so it passes. Predict the four answers, then trace the first mismatch for ab. For tiny strings, compare against an independent implementation that builds both query projections directly.

Each Java 17 role includes a practice input and expected output. Make and check a learner attempt before consulting the reference.
