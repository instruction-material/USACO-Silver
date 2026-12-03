# The Castle

[USACO Training Gateway](https://usaco.training/usacogate)

Read M columns and N rows from castle.in. Both dimensions are between 1 and 50. Each cell stores a sum of wall flags: west 1, north 2, east 4 and south 8. The outside is closed, and both cells touching an inside wall agree on whether it is present. There are at least two rooms.

Write four lines to castle.out: the room count, the largest current room, the largest room obtainable by removing an interior wall, and the wall's row, column and direction. Coordinates start at 1 at the upper left. Name a wall using its cell to the south or west and direction N or E. For equal areas, prefer the western column, the southern row within that column, then N before E.

Label every room once by following open sides. Neighboring cells with different labels must have a wall between them. Removing it joins exactly the two labeled rooms, so add their sizes. Visit walls in tie order and keep the first maximum.

A 2-by-2 grid of masks 15 has four one-cell rooms. Every interior wall gives an area of two. Cell (2,1) wins the column and row ties, and its north wall wins the direction tie. On a tiny map independently remove each eligible wall, flood-fill again and compare the winning area and wall address.

Use JDK 17 or newer from this directory:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror Main.java
    java -ea -Xmx256m Main

Check the exit status before comparing castle.out with sample.expected.

Flood-fill marks a cell before adding it to the queue, so a cycle never schedules a cell twice. The labels and BFS queue need O(MN) space, and both passes take O(MN) time.
