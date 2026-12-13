# Java Advanced Revision

A collection of standalone Core Java revision examples: hashing, prefix sums, sliding windows, backtracking, monotonic stacks, heaps, collections, streams, file I/O and Singleton/Builder patterns. No external dependencies.

## Run (JDK 17+)
From this folder, in Windows CMD:

```cmd
javac -d out algorithms\*.java collections\*.java streams\*.java filehandling\*.java designpatterns\*.java
java -cp out algorithms.TwoSum
java -cp out streams.AdvancedStreamOperations
java -cp out filehandling.FileAnalyzer
java -cp out designpatterns.Main
```

Other examples can be run using their package and class names. ConfigurationManager reads the properties file relative to this folder. The configuration example creates immutable settings, not real browser sessions. These are revision examples, not a production framework or a complete record of all 35 exercises.

