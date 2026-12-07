
import java.util.Scanner;

// Interface
interface MediaPlayer {
    void play();
    void pause();
    void stop();
}

// Audio Player
class AudioPlayer implements MediaPlayer {

    boolean isPlaying = false;
    boolean isPaused = false;

    public void play() {
        isPlaying = true;
        isPaused = false;
        System.out.println("Audio is playing...");
    }

    public void pause() {
        if (isPlaying) {
            isPlaying = false;
            isPaused = true;
            System.out.println("Audio is paused.");
        } else {
            System.out.println("Audio is not playing.");
        }
    }

    public void stop() {
        if (isPlaying || isPaused) {
            isPlaying = false;
            isPaused = false;
            System.out.println("Audio playback stopped.");
        } else {
            System.out.println("Audio is already stopped.");
        }
    }
}

// Video Player
class VideoPlayer implements MediaPlayer {

    boolean isPlaying = false;
    boolean isPaused = false;

    public void play() {
        isPlaying = true;
        isPaused = false;
        System.out.println("Video is playing...");
    }

    public void pause() {
        if (isPlaying) {
            isPlaying = false;
            isPaused = true;
            System.out.println("Video is paused.");
        } else {
            System.out.println("Video is not playing.");
        }
    }

    public void stop() {
        if (isPlaying || isPaused) {
            isPlaying = false;
            isPaused = false;
            System.out.println("Video playback stopped.");
        } else {
            System.out.println("Video is already stopped.");
        }
    }
}

// Online Streaming Player
class OnlineStreamingPlayer implements MediaPlayer {

    boolean isPlaying = false;
    boolean isPaused = false;

    public void play() {
        isPlaying = true;
        isPaused = false;
        System.out.println("Online streaming started...");
    }

    public void pause() {
        if (isPlaying) {
            isPlaying = false;
            isPaused = true;
            System.out.println("Online streaming paused.");
        } else {
            System.out.println("Streaming is not playing.");
        }
    }

    public void stop() {
        if (isPlaying || isPaused) {
            isPlaying = false;
            isPaused = false;
            System.out.println("Online streaming stopped.");
        } else {
            System.out.println("Streaming is already stopped.");
        }
    }
}

// Main Class
public class MediaPlayerApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MediaPlayer player = null;

        System.out.println("===== MEDIA PLAYER APPLICATION =====");
        System.out.println("1. Audio Player");
        System.out.println("2. Video Player");
        System.out.println("3. Online Streaming Player");

        System.out.print("Select Player: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                player = new AudioPlayer();
                break;

            case 2:
                player = new VideoPlayer();
                break;

            case 3:
                player = new OnlineStreamingPlayer();
                break;

            default:
                System.out.println("Invalid Player Selection.");
                sc.close();
                return;
        }

        int option;

        do {
            System.out.println("\n===== PLAYBACK MENU =====");
            System.out.println("1. Play");
            System.out.println("2. Pause");
            System.out.println("3. Stop");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            option = sc.nextInt();

            switch (option) {
                case 1:
                    player.play();
                    break;

                case 2:
                    player.pause();
                    break;

                case 3:
                    player.stop();
                    break;

                case 4:
                    System.out.println("Exiting Media Player...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (option != 4);

        sc.close();
    }
}
