package galaxy;

import java.util.Random;

public class Planet {
    String name_planet;
    public int deup;
    public int ura_238p;
    public int poppl;
    public int x;
    public int y;

    public Planet(String name, int deupt, int ura_238pt, int pop, double x, double y) {
        Random rand = new Random();

        this.name_planet = name;
        this.deup = deupt; // rand.nextInt() * 900000000 + 100000
        this.ura_238p = ura_238pt; // rand.nextInt() * 500877000 + 10000
        this.poppl = pop;
    }
    public String get_name() {
        return name_planet;
    }

    public int get_deup() {
        return deup;
    }

    public int get_poppl() {
        return poppl;
    }

    public int get_ura238p() {
        return ura_238p;
    }

    public void deup_mine(int mined) {
        deup -= mined;
    }

    public void ura_238p_mine(int mined) {
        ura_238p -= mined;
    }

    public double distance(Planet thi, Planet other) {
        double dx = thi.x - other.x;
        double dy = thi.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return name_planet;
    }
}
