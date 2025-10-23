import java.util.ArrayList;

public class Main {
    static ArrayList<Streamer> streamers = new ArrayList<>();

    public static void main(String[] args) {
        fillStreamers();
        for (Streamer streamer : streamers) {
            if (streamer instanceof IRLStreamer){
                ((IRLStreamer) streamer).printName();
            } else if (streamer instanceof GamerStreamer) {
                ((GamerStreamer) streamer).printName();
            } else {
                System.out.println("This is a regular streamer!");
            }
            streamer.goLive();
            System.out.println();
        }
    }

    private static void fillStreamers() {
        streamers.add(new GamerStreamer("PewDiePie"));
        streamers.add(new IRLStreamer("Kai Cenat"));
    }
}
