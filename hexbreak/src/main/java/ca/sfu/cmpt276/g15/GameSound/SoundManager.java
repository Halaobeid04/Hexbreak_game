package ca.sfu.cmpt276.g15.GameSound;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * Handles loading and playing all game sounds:
 * background music, menu music, win and lose effects.
 */
public class SoundManager {

    private static MediaPlayer menuPlayer;
    private static MediaPlayer bgPlayer;
    private static MediaPlayer winPlayer;
    private static MediaPlayer losePlayer;

    /**
     * Loads a sound file from the resources directory.
     */
    private static MediaPlayer load(String fileName) {
        var url = SoundManager.class.getResource(
                "/ca/sfu/cmpt276/g15/resources/GameSound/" + fileName
        );

        if (url == null) {
            System.err.println("⚠ Could not find sound file: " + fileName);
            return null;
        }

        try {
            System.out.println("✅ Loading sound: " + url);
            Media media = new Media(url.toExternalForm());
            return new MediaPlayer(media);
        } catch (Exception e) {
            System.err.println("⚠ Failed to load sound: " + fileName);
            e.printStackTrace();
            return null;
        }
    }

    /** Plays looping menu music. */
    public static void playMenuMusic() {
        stopAll();
        menuPlayer = load("menu.wav");
        if (menuPlayer == null) return;
        menuPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        menuPlayer.setVolume(0.5);
        menuPlayer.play();
        System.out.println("▶ Menu music playing");
    }

    /** Plays looping background music. */
    public static void playBackgroundMusic() {
        stopAll();
        bgPlayer = load("background.wav");
        if (bgPlayer == null) return;
        bgPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        bgPlayer.setVolume(0.5);
        bgPlayer.play();
        System.out.println("▶ Background music playing");
        
    }

    /** Plays win sound once. */
    public static void playWinSound() {
        if (bgPlayer != null) bgPlayer.stop();  // stop background
        winPlayer = load("win.wav");
        if (winPlayer == null) return;
        winPlayer.setVolume(0.7);
        winPlayer.play();
        System.out.println("▶ Win sound");
        
    }

    /** Plays lose sound once. */
    public static void playLoseSound() {
        if (bgPlayer != null) bgPlayer.stop();  // stop background
        losePlayer = load("lose.wav");
        if (losePlayer == null) return;
        losePlayer.setVolume(0.7);
        losePlayer.play();
        System.out.println("▶ Lose sound");
    }

    /** Stops all currently playing music/sounds. */
    public static void stopAll() {
        if (menuPlayer != null) menuPlayer.stop();
        if (bgPlayer != null) bgPlayer.stop();
        if (winPlayer != null) winPlayer.stop();
        if (losePlayer != null) losePlayer.stop();
    }
    
}
