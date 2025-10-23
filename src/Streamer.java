public class Streamer {
    protected String name;

    public final void goLive() {
        System.out.println("The streamer is now live!");
    }

    public Streamer(String name) {
        this.name = name;
    }
}
