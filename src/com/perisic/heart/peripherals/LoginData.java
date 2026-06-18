package com.perisic.heart.peripherals;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class LoginData {
    public Map<String, String> users = new HashMap<>();
    private Map<String, Integer> highScores = new HashMap<>();

    private static final String DATA_FOLDER = "data";
    private static final String USERS_FILE = DATA_FOLDER + "/users.txt";
    private static final String SCORES_FILE = DATA_FOLDER + "/scores.txt";

    public LoginData() {
    try {
        Files.createDirectories(Paths.get(DATA_FOLDER));
    } catch (Exception ignored) {}
    loadUsers();
    loadScores();
}

    private void loadUsers() {
        try (BufferedReader br = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    users.put(parts[0], parts[1]);
                }
            }
        } catch (Exception e) {
            // File not found or error, start empty
        }
    }

    private void loadScores() {
        try (BufferedReader br = new BufferedReader(new FileReader(SCORES_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    highScores.put(parts[0], Integer.parseInt(parts[1]));
                }
            }
        } catch (Exception e) {
            // File not found or error, start empty
        }
    }

    private void saveUsers() {
        try (PrintWriter pw = new PrintWriter(USERS_FILE)) {
            for (Entry<String, String> entry : users.entrySet()) {
                pw.println(entry.getKey() + ":" + entry.getValue());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveScores() {
        try (PrintWriter pw = new PrintWriter(SCORES_FILE)) {
            for (Entry<String, Integer> entry : highScores.entrySet()) {
                pw.println(entry.getKey() + ":" + entry.getValue());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    boolean checkPassword(String username, String passwd) {
        return users.containsKey(username) && users.get(username).equals(passwd);
    }

    void signup(String username, String passwd) {
        if (!users.containsKey(username)) {
            users.put(username, passwd);
            highScores.put(username, 0);
            saveUsers();
            saveScores();
        }
    }

    int getHighScore(String username) {
        return highScores.getOrDefault(username, 0);
    }

    void updateHighScore(String username, int newScore) {
        int old = getHighScore(username);
        if (newScore > old) {
            highScores.put(username, newScore);
            saveScores();
        }
    }

    List<Entry<String, Integer>> getLeaderboard() {
        List<Entry<String, Integer>> list = new ArrayList<>(highScores.entrySet());
        list.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        return list.subList(0, Math.min(5, list.size()));
    }
}