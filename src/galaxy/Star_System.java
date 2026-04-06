package galaxy;

import java.util.ArrayList;
import java.util.Random;

public class Star_System {
    public Random rand = new Random();
    private static  Star_System solar = null;
    String system_name;
    int planets;
    int star;
    public ArrayList<Planet> planetList = new ArrayList<>();

    public Star_System(String name, int planet_count) {
        this.star = 1;
        this.planets = planet_count;
        this.system_name = name;
    }
    public static Star_System solar_system() {
        if (solar == null) {
            solar = new Star_System("Solar System", 7);
            Random rand = new Random();

            Planet Mer = new Planet("Mercury", rand.nextInt(1000000) + 100000,rand.nextInt(1000000) + 100000, 0, 0.120, 0.368);
            Planet Ven = new Planet("Venus", rand.nextInt(1000000) + 100000, rand.nextInt(1000000) + 100000, 0, 0.592, 0.415);
            Planet Ear = new Planet("Earth", 1032451200, 1121203230, 100, 1, 0);
            Planet Mar = new Planet("Mars", rand.nextInt(1000000) + 100000, rand.nextInt(1000000) + 100000, 0, 1.15, 1.039);
            Planet Jup = new Planet("Jupiter", rand.nextInt(1000000) + 100000, rand.nextInt(1000000) + 100000, 0, 3.481, 3.867);
            Planet Sat = new Planet("Saturn", rand.nextInt(1000000) + 100000, rand.nextInt(1000000) + 100000, 0, 9.212, 2.468);
            Planet Ura = new Planet("Uranus", rand.nextInt(1000000) + 100000, rand.nextInt(1000000) + 100000, 0, 11.007, 15.720);
            Planet Nep = new Planet("Neptune", rand.nextInt(1000000) + 100000, rand.nextInt(1000000) + 100000, 0, 10.285, 28.257);

            solar.planetList.add(Mer);
            solar.planetList.add(Ven);
            solar.planetList.add(Ear);
            solar.planetList.add(Mar);
            solar.planetList.add(Jup);
            solar.planetList.add(Sat);
            solar.planetList.add(Ura);
            solar.planetList.add(Nep);
        }
        return solar;
    }
    public ArrayList<Planet> getPlanetList() {
        return planetList;
    }
}
