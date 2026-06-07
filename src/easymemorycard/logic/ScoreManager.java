package easymemorycard.logic;

import java.io.*;
import java.util.ArrayList;
import model.Player;

public class ScoreManager {

    private String fileName;

    public ScoreManager() {
        fileName = "scores.txt";
    }

    public void saveScore(Player player) {

        ArrayList<String> scores = new ArrayList<>();
        boolean playerFound = false;

        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));

            String line;

            while ((line = reader.readLine()) != null) {

                String name = getName(line);
                int oldScore = getScore(line);

                if (name.equals(player.getName())) {

                    playerFound = true;

                    if (player.getScore() > oldScore) {
                        scores.add(player.getName() + " " + player.getScore());
                    } else {
                        scores.add(line);
                    }

                } else {
                    scores.add(line);
                }
            }

            reader.close();

        } catch (IOException e) {
            // Dosya yoksa sorun değil, aşağıda yeni oluşturacağız.
        }

        if (!playerFound) {
            scores.add(player.getName() + " " + player.getScore());
        }

        try {
            PrintWriter writer = new PrintWriter(new FileWriter(fileName));

            for (String scoreLine : scores) {
                writer.println(scoreLine);
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Skor kaydedilemedi.");
        }
    }

    private String getName(String line) {
        String[] parts = line.split(" ");
        return parts[0];
    }

    private int getScore(String line) {
        String[] parts = line.split(" ");

        for (int i = parts.length - 1; i >= 0; i--) {
            try {
                return Integer.parseInt(parts[i]);
            } catch (Exception e) {
                // sayı değilse geç
            }
        }

        return 0;
    }
}