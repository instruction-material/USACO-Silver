# Berry Picking

[January 2020 USACO Silver, problem 1](https://usaco.org/index.php?page=viewproblem2&cpid=990)

Read N, even K, and the N tree yields from berries.in. N, K and each yield are at most 1,000. Each of the K baskets can contain berries from one tree, and some baskets may be empty. Elsie receives the largest K/2 baskets. Maximize the total in the remaining K/2 baskets and write that number to berries.out.

Try each positive size b for the smallest basket that Elsie receives. A tree with x berries can supply x divided by b whole baskets, with x modulo b berries left. Reserve half the baskets for Elsie. Fill the remaining slots with as many size-b baskets as possible, then take the largest remainders. Empty slots contribute zero. Once the total number of size-b baskets falls below K/2, larger sizes are also infeasible.

For the practice input [6, 4] with four baskets, try b = 3. There are three whole baskets and one remainder of 1. Two whole baskets go to Elsie, and Bessie keeps 3 + 1 = 4. Compare with b = 2 and explain why b = 4 earns fewer. Check one tree with more baskets than berries. For a tiny case, enumerate the ways of splitting each tree and retain the best sum of the lower half.

Use JDK 17 or newer from this directory:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror Main.java
    java -ea -Xmx256m Main

Check the exit status before comparing berries.out with sample.expected.

If an allocation has smallest Elsie basket b, each retained basket has at most b berries. Replacing smaller retained baskets with available full baskets can only improve that allocation. Counts by remainder give the largest leftover baskets without sorting. If B is the largest yield, the scan takes O(NB + B²) time and O(B) auxiliary space.
