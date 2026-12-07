package Day12;

interface MediaPlayer {

    void play();

    void pause();

    void stop();
}

class AudioPlayer implements MediaPlayer {

    String status = "Stopped";

    public void play() {
        status = "Playing";
        System.out.println("Audio Player: Music Playing");
    }

    public void pause() {
        status = "Paused";
        System.out.println("Audio Player: Music Paused");
    }

    public void stop() {
        status = "Stopped";
        System.out.println("Audio Player: Music Stopped");
    }
}

class VideoPlayer implements MediaPlayer {

    String status = "Stopped";

    public void play() {
        status = "Playing";
        System.out.println("Video Player: Video Playing");
    }

    public void pause() {
        status = "Paused";
        System.out.println("Video Player: Video Paused");
    }

    public void stop() {
        status = "Stopped";
        System.out.println("Video Player: Video Stopped");
    }
}

class OnlineStreamingPlayer implements MediaPlayer {

    String status = "Stopped";

    public void play() {
        status = "Playing";
        System.out.println("Streaming Player: Stream Started");
    }

    public void pause() {
        status = "Paused";
        System.out.println("Streaming Player: Stream Paused");
    }

    public void stop() {
        status = "Stopped";
        System.out.println("Streaming Player: Stream Ended");
    }
}

public class D12T27 {

    public static void main(String[] args) {

        MediaPlayer m1 = new AudioPlayer();
        MediaPlayer m2 = new VideoPlayer();
        MediaPlayer m3 = new OnlineStreamingPlayer();

        m1.play();
        m1.pause();
        m1.stop();

        System.out.println();

        m2.play();
        m2.pause();
        m2.stop();

        System.out.println();

        m3.play();
        m3.pause();
        m3.stop();
    }
}