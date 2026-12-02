package org.alexiova.day01;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.alexiova.Constants.classloader;

public class MainDay01a {

    static void main() throws IOException, URISyntaxException {
        Path path = Paths.get(Objects.requireNonNull(classloader.getResource("day01/input01.txt")).toURI());

        Stream<String> lines = Files.lines(path);

        Map<String, Long> occurences = lines.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        // for part 1
        List<Entry<String, Long>> sorted = occurences.entrySet().stream().sorted(Entry.comparingByValue()).toList().reversed();

        Long sum = 1L;
        for (int i = 0; i < 3; i++) {
            sum *= Long.parseLong(sorted.get(i).getKey());
        }

        System.out.println(sum);
    }

}
