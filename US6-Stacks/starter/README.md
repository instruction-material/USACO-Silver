# Stack operations

Read a count (0 to 30,000) followed by that many commands. PUSH takes one signed integer. POP returns and removes an item, PEEK returns the next item without changing the collection, SIZE reports its length, and EMPTY reports true or false. Print one result line per command other than PUSH. An empty POP or PEEK reports EMPTY. Duplicates and negative integers are valid.

Complete runStack in Main.java.

Keep a deque with insertion at the back. Draw it after each operation and identify the most recently added item that is still present. Access the correct end when reading or removing an item. The work takes O(commands) time and space including the buffered input and output.

Trace the sample first. Then check no commands, repeated POP on an empty collection, two equal values, a negative value, and a PEEK followed by SIZE.

Use JDK 17 or later. Compile with javac --release 17 Main.java. Run java Main < sample.in and compare the result with sample.expected. An unfinished learner attempt exits 2 and writes a diagnostic to standard error.
