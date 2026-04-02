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

            Planet Mer = new Planet("Mercury", rand.nextInt(1000000) + 100000,rand.nextInt(1000000) + 100000, 0);
            Planet Ven = new Planet("Venus", rand.nextInt(1000000) + 100000, rand.nextInt(1000000) + 100000, 0);
            Planet Ear = new Planet("Earth", 1032451200, 1121203230, 100);
            Planet Mar = new Planet("Mars", rand.nextInt(1000000) + 100000, rand.nextInt(1000000) + 100000, 0);
            Planet Jew = new Planet("Jupiter", rand.nextInt(1000000) + 100000, rand.nextInt(1000000) + 100000, 0);
            Planet Sat = new Planet("Saturn", rand.nextInt(1000000) + 100000, rand.nextInt(1000000) + 100000, 0);
            Planet Ura = new Planet("Uranus", rand.nextInt(1000000) + 100000, rand.nextInt(1000000) + 100000, 0);
            Planet Nep = new Planet("Neptune", rand.nextInt(1000000) + 100000, rand.nextInt(1000000) + 100000, 0);

            solar.planetList.add(Mer);
            solar.planetList.add(Ven);
            solar.planetList.add(Ear);
            solar.planetList.add(Mar);
            solar.planetList.add(Jew);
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
