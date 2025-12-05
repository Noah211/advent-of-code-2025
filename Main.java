import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Main {

    // Day 1 Part 1: https://adventofcode.com/2025/day/1
    public static void main(String[] args) {
        try {
            Path path = Paths.get("day1-input.txt");
            List<String> linesList = Files.readAllLines(path);
            int dialPointer = 50;
            int password = 0;

            for (int i = 0; i < linesList.size(); i++) {
                String rotation = linesList.get(i);
                char direction = rotation.charAt(0);
                int totalDistance = Integer.parseInt(rotation.substring(1));
                int distance = totalDistance % 100;
                System.out.println("Dial: " + dialPointer);
                System.out.println("Rotation: " + rotation);

                // Left
                if (direction == 'L') {
                    dialPointer -= distance;

                    if (dialPointer < 0) {
                        dialPointer = 100 + dialPointer;
                    }
                    // Right
                } else {
                    dialPointer += distance;
                }
                dialPointer = Math.abs(dialPointer) % 100;

                if (dialPointer == 0) {
                    password++;
                }
            }
            System.out.println("Password: " + password);
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}