# Homework 12 - Directed Graphs
Java implementation of DFS-based topological sorting following the class structure of Sedgewick and Wayne, Algorithms, 4th edition, section 4.2. Standard Java collections replace textbook collection classes. The course names and prerequisites are illustrative and must be verified against the AUK curriculum before submission.

Input: one course per line, followed by its prerequisites separated by semicolons. Edges point from prerequisite to dependent course. Output: one valid course order, or a cycle error.

Run from the project root:

```
javac -d out src/graph/*.java src/application/*.java
java -cp out application.Main
```

Graph sorting takes O(V + E) time and O(V) auxiliary space, excluding the graph itself.

Reference: https://algs4.cs.princeton.edu/42digraph/
