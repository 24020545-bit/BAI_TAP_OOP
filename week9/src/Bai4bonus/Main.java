package Bai4bonus;

interface AudioPlayable {
    void playAudio(String file);
}

interface VideoPlayable {
    void playVideo(String file);
}

class AudioPlayer implements AudioPlayable {
    @Override
    public void playAudio(String file) {
        System.out.println("Playing audio: " + file);
    }
}

class VideoPlayer implements VideoPlayable {
    @Override
    public void playVideo(String file) {
        System.out.println("Playing video: " + file);
    }
}

class MediaPlayer {
    private final AudioPlayable audio;
    private final VideoPlayable video;

    public MediaPlayer(AudioPlayable audio, VideoPlayable video) {
        this.audio = audio;
        this.video = video;
    }

    public void playAudio(String file) {
        audio.playAudio(file);
    }

    public void playVideo(String file) {
        video.playVideo(file);
    }
}

public class Main {
    public static void main(String[] args) {
        AudioPlayable audio = new AudioPlayer();
        VideoPlayable video = new VideoPlayer();

        MediaPlayer media = new MediaPlayer(audio, video);

        media.playAudio("music.mp3");
        media.playVideo("movie.mp4");
    }
}