package org.alexiova.day02;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;

import static org.alexiova.Constants.classloader;

public class MainDay02a {

    static void main() throws IOException, URISyntaxException {
        char[] field = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv".toCharArray();

        Path path = Paths.get(Objects.requireNonNull(classloader.getResource("day02/input02.txt")).toURI());
        String inputChallenge = Files.readString(path);
        char[] programma = inputChallenge.toCharArray();

        int currentCharFieldPos = 0;
        long currentTravel;
        long totalTravel = 0;
        boolean found;
        for (char c : programma) {
            found = false;
            currentTravel = 0;
            while (!found) {
                currentTravel++;
                currentCharFieldPos = (currentCharFieldPos + 1) % field.length;
                if (field[currentCharFieldPos] == c) {
                    found = true;
                    totalTravel += currentTravel;
                }
            }
        }

        System.out.println(totalTravel);
    }

}
