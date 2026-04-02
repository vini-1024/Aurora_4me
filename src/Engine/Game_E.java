package Engine;

public class Game_E {
    public long fire_at;
    public String type;
    Runnable what;

    public Game_E(int curr, long delay, Runnable what_to_do, String typ) {
        this.fire_at = delay + curr;
        this.type = typ;
        this.what = what_to_do;
    }

    public void execute() {
        what.run();
    }
}