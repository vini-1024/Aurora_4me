package Game;

import galaxy.Planet;

public class Rocket {
    public Planet arri_planet;
    public Planet origin_planet;
    public int astronauts;
    public double distance;
    public Techs engine;
    public int nece_fuel;

    public Rocket(Planet arri, Planet origin, int austro, Techs engine) {
        this.arri_planet = arri;
        this.origin_planet = origin;
        this.astronauts = austro;
        this.distance = origin_planet.distance(origin_planet, arri_planet);
        this.nece_fuel = (int) (distance * distance/10);
        this.engine = engine;
    }

    public void arriving() {
        new Colony(0, 0, arri_planet, 0, 0, 1000);
        arri_planet.poppl += astronauts;
    }
}
