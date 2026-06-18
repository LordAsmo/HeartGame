package com.perisic.heart.engine;

import java.awt.image.BufferedImage;

public class GameEngine {
    private String thePlayer;
    private String difficulty;
    private int lives = 0;
    private int multiplier = 1;         // Difficulty multiplier (1, 2, 3)
    private int gamesPlayed = 0;
    private final int maxGames = 5;
    private int timeLimit = 0;          // in seconds

    private int score = 0;
    private GameServer theGames = new GameServer();
    private Game current = null;

    private int consecutiveCorrects = 0;
    private float streakMultiplier = 1.0f;

    public GameEngine(String player, String difficulty) {
        thePlayer = player;
        this.difficulty = difficulty;

        if ("easy".equals(difficulty)) {
            lives = -1;        // infinite
            multiplier = 1;
            timeLimit = 10;
        } else if ("medium".equals(difficulty)) {
            lives = 3;
            multiplier = 2;
            timeLimit = 7;
        } else if ("hard".equals(difficulty)) {
            lives = 1;
            multiplier = 3;
            timeLimit = 4;
        }
    }

    public BufferedImage nextGame() {
        if (isGameOver()) {
            return null;
        }
        current = theGames.getRandomGame();
        gamesPlayed++;
        return current.getImage();
    }

    public int checkSolution(int guess, int timeUsedSec) {
        if (current == null) return 0;

        int sol = current.getSolution();
        int diff = Math.abs(guess - sol);

        // Accuracy Points
        int accuracyPoints = 0;
        if (diff == 0)      accuracyPoints = 10;
        else if (diff == 1) accuracyPoints = 7;
        else if (diff == 2) accuracyPoints = 4;

        // Time Bonus (max 5 points)
        int timeBonus = Math.max(0, (timeLimit - timeUsedSec) * 1); // 1 point per second saved
        timeBonus = Math.min(timeBonus, 5); // cap at 5

        // Streak Multiplier
        if (accuracyPoints > 0) {
            consecutiveCorrects++;
            streakMultiplier = Math.min(1.0f + (consecutiveCorrects * 0.5f), 3.0f); // max 3x
        } else {
            consecutiveCorrects = 0;
            streakMultiplier = 1.0f;
        }

        // Final points
        int basePoints = accuracyPoints + timeBonus;
        int totalPoints = (int) (basePoints * streakMultiplier * multiplier);

        score += totalPoints;

        // Wrong answer -> lose life (only if not exact/off-by-1/off-by-2)
        if (accuracyPoints == 0 && lives >= 0) {
            lives--;
        }

        return totalPoints;
    }

    // // Old method kept for compatibility (optional)
    // public int checkSolution(int guess) {
    //     return checkSolution(guess, timeLimit); // assume full time used
    // }

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }

    public void decrementLives() {
        if (lives >= 0) lives--;
    }

    public boolean isGameOver() {
        boolean over = (lives >= 0 && lives <= 0) || gamesPlayed >= maxGames;

        // Add completion bonus when player finishes all 5 games
        if (over && gamesPlayed >= maxGames && !hasAlreadyAddedCompletionBonus()) {
            score += 50;
            gamesPlayed = maxGames + 1;
        }
        return over;
    }

    // To prevent double bonus
    private boolean hasAlreadyAddedCompletionBonus() {
        return gamesPlayed > maxGames;
    }

    public boolean hasInfiniteLives() {
        return lives < 0;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public int getMaxGames() {
        return maxGames;
    }

    public int getTimeLimit() {
        return timeLimit;
    }

    public int getConsecutiveCorrects() {
        return consecutiveCorrects;
    }

    public float getStreakMultiplier() {
        return streakMultiplier;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public String getPlayerName() {
        return thePlayer;
    }
}