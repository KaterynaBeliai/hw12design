package application;
import graph.Digraph;
import graph.Topological;
import java.nio.file.*;
import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Path input = Paths.get(args.length > 0 ? args[0] : "input.txt");
        Path output = Paths.get(args.length > 1 ? args[1] : "output.txt");
        List<String> lines = Files.readAllLines(input);
        Map<String, Integer> ids = new LinkedHashMap<>();
        List<String> courses = new ArrayList<>();
        for (String line : lines) {
            if (line.trim().isEmpty()) continue;
            String course = line.split(";", -1)[0].trim();
            if (course.isEmpty() || ids.containsKey(course))
                throw new IllegalArgumentException("Invalid or duplicate course: " + course);
            ids.put(course, courses.size());
            courses.add(course);
        }
        Digraph G = new Digraph(courses.size());
        for (String line : lines) {
            if (line.trim().isEmpty()) continue;
            String[] parts = line.split(";", -1);
            int course = ids.get(parts[0].trim());
            for (int i = 1; i < parts.length; i++) {
                String prerequisite = parts[i].trim();
                if (!ids.containsKey(prerequisite))
                    throw new IllegalArgumentException("Unknown prerequisite: " + prerequisite);
                G.addEdge(ids.get(prerequisite), course);
            }
        }
        Topological topological = new Topological(G);
        List<String> result = new ArrayList<>();
        if (topological.hasOrder()) {
            for (int v : topological.order()) result.add(courses.get(v));
        } else result.add("No valid course order: graph contains a cycle.");
        Files.write(output, result);
        result.forEach(System.out::println);
    }
}
