package app.base;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class AudioManager {
    private static AudioManager audioManager;
    private MediaPlayer mediaPlayer;

    public static AudioManager getAudioManager(){
        if (audioManager == null){audioManager = new AudioManager();}
        return audioManager;
    }

    public void playAudio(){
        try {
            String path = getClass().getResource("/audios/background-music.mp3").toExternalForm();
            Media media = new Media(path);

            mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE); // Грати по колу
            mediaPlayer.setVolume(0.4);
            mediaPlayer.play();

        } catch (Exception e) {
            System.out.println("Помилка завантаження музики: " + e.getMessage());
        }
    }

    public void stopAudio() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }

}
