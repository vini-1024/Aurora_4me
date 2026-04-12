package Game;

import galaxy.Planet;

public class Rocket {
    public static Planet arri_planet;
    public Planet origin_planet;
    public static int astronauts;
    public double distance;
    public Techs engine;
    public int nece_fuel;
    public Techs tank;
    public int mine_deu_take;
    public int mine_ura_take;
    public int mine_coal_take;
    public int centri_ini_take;
    public int money_take;


    public Rocket(Planet arri, Planet origin, Techs engine, Techs tank, int austro,
                  int mine_deu_take, int mine_ura_take, int mine_coal_take, int centri_ini_take, int money_take) {
        this.arri_planet = arri;
        this.origin_planet = origin;
        this.astronauts = austro;
        this.distance = origin_planet.distance(origin_planet, arri_planet);
        this.nece_fuel = (int) (distance * distance/10);
        this.engine = engine;
        this.tank = tank;
        this.mine_deu_take = mine_deu_take;
        this.mine_ura_take = mine_ura_take;
        this.mine_coal_take = mine_coal_take;
        this.centri_ini_take = centri_ini_take;
        this.money_take = money_take;
    }

    public static void arriving(int deu, int ura, int coal, int centri, int money) {
        Main.createColony(arri_planet, deu, ura, coal, centri, money);
        arri_planet.poppl += astronauts;
    }
}