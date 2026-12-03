# Stuck in a Rut

[December 2020 USACO Silver, problem 3](https://usaco.org/index.php?page=viewproblem2&cpid=1064)

Read N (1 through 1,000), then the direction N or E and the starting x and y of each cow. Coordinates are from 0 through 1,000,000,000. No two cows share an x-coordinate or a y-coordinate. Each walks one cell per hour until reaching grass already eaten. Two cows arriving together both continue. Print each cow's total number of direct and indirect stops, one count per line in input order.

For a crossing ahead of both cows, compare the two travel times. Unequal times make one possible stop. Process these possibilities by the later arrival time. Accept a stop only if the victim is still moving and the earlier cow reached and ate the crossing before its own stop. Each cow has at most one direct blocker. Count descendants for each cow by propagating totals from the leaves to their blockers.

Try E at (2,3), N at (3,0) and E at (0,2). The first eastbound cow stops the northbound cow at (3,3). The northbound cow has already eaten the cell (3,2) before the other eastbound cow arrives, so the counts are 2, 1 and 0. Trace that earlier visit even though the blocker has stopped by the time it matters. Compare a small version with a simultaneous hour-by-hour simulation.

Each Java 17 folder has a practice input and its exact expected result. Complete a learner attempt and check a changed case before consulting the reference.
