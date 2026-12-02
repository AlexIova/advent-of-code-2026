package org.alexiova.day02;

import org.apache.commons.lang3.Strings;
import org.apache.commons.lang3.tuple.Pair;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

import static org.alexiova.Constants.classloader;

public class MainDay02b {

    private static final char[] FIELD = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv".toCharArray();

    static void main() throws IOException, URISyntaxException {
        Path path = Paths.get(Objects.requireNonNull(classloader.getResource("day02/input02.txt")).toURI());
        String inputChallenge = Files.readString(path);

        String maxDistanceProgram = findMaxDistanceProgram(inputChallenge);
        System.out.println("Maximum distance program is: " + maxDistanceProgram);

        int currentCharFieldPos = 0;
        long currentTravel;
        long totalTravel = 0;
        boolean found;
        for (char c : maxDistanceProgram.toCharArray()) {
            found = false;
            currentTravel = 0;
            while (!found) {
                currentTravel++;
                currentCharFieldPos = (currentCharFieldPos + 1) % FIELD.length;
                if (FIELD[currentCharFieldPos] == c) {
                    found = true;
                    totalTravel += currentTravel;
                }
            }
        }

        System.out.println("Solution: " + totalTravel);
    }

    private static String findMaxDistanceProgram(String program) {
        int lunghezzaProgramma = program.length();
        StringBuilder optProgBuilder = new StringBuilder();
        int currentFieldIdx = 0;

        for (int i = 0; i < lunghezzaProgramma; i++) {
            List<Pair<String, Integer>> distanze = new ArrayList<>();

            for (char chP : program.toCharArray()) {
                distanze.add(Pair.of(String.valueOf(chP), calcolaDistanzaPerLettera(chP, currentFieldIdx)));
            }

            Pair<String, Integer> maxDistanceLetter = distanze.stream().max(
                    Comparator.comparingInt(Pair::getRight)
            ).orElseThrow();

            program = program.replaceFirst(maxDistanceLetter.getLeft(), "");

            currentFieldIdx = ( currentFieldIdx + maxDistanceLetter.getRight() ) % FIELD.length;

            optProgBuilder.append(maxDistanceLetter.getLeft());
        }

        return optProgBuilder.toString();
    }

    private static int calcolaDistanzaPerLettera(char chP, int currIndxField) {
        int i = 0;
        while(true) {
            i++;
            currIndxField = (currIndxField+1) % FIELD.length;
            if (chP == FIELD[currIndxField]) {
                return i;
            }
        }
    }
}
