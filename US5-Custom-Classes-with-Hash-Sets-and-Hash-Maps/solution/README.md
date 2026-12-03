# Custom Classes with HashSets and HashMaps

In this exercise a student's key is their first name and grade. Two student objects with that key are equal, even if their last names differ. Equal objects must have equal hash codes. The key fields are immutable while stored in a set or map.

Read Q (1 through 10,000) and then Q commands from standard input. A name or school is a single word, and grades are integers from 1 through 12.

- `ADD first last grade school` stores or updates the student's school. Print NEW when adding a new key and UPDATED otherwise.
- `LOOKUP first grade` prints the current school or UNKNOWN.
- `SIZE` prints the number of distinct keys.

Start with Mira Park in grade 8 at Brook. Adding Mira Reed in grade 8 at Vale keeps a single key and changes the lookup to Vale. Adding Mira in grade 9 creates a second key. Explain how one key can retrieve a value when the query supplies no last name. Use a short list searched by first name and grade as an independent check.

Use JDK 17 or newer from this directory:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror -d classes Main.java
    java -ea -Xmx256m -cp classes Main < sample.in

Check a successful run's standard output against sample.expected. In PowerShell, use cmd /c "java -ea -Xmx256m -cp classes Main < sample.in" for redirection.

The reference uses the algorithm described above. Compare your own trace and changed cases with its results.
