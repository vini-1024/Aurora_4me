package Game;

import Engine.EventsHandleing;
import Engine.Game_E;
import UI.Main_window_game;
import galaxy.Planet;
import galaxy.Star_System;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static int current_t = 0;
    public static int tick_rate = 10;
    public static List<Colony> colonies = new ArrayList<>();

    public static void main(String[] args) {
        createColony(Star_System.solar_system().getPlanetList().get(2), 1000, 1000, 1000, 100, 1000);
        Star_System.solar_system();
        // Main.createColony(Star_System.solar_system().getPlanetList().get(0), 0, 0, 0, 0, 100000);
    }

    public static void createColony(Planet planet, int mine_deu, int mine_ura, int mine_coal, int centri_ini, int money) {
        Colony colony = new Colony(mine_deu, mine_ura, planet, mine_coal, centri_ini, money);
        Main_window_game window = new Main_window_game(colony);
        colony.window = window;
        colonies.add(colony);
        window.setVisible(true);
    }

    public static void passtime10(Colony sta_colony) {
        current_t += tick_rate;
        EventsHandleing.update(current_t);

        boolean alreadyQueued_mine = false;
        boolean alreadyQueued_fuel = false;
        boolean alreadyQueued_research_points = false;

        for (Game_E e : EventsHandleing.events) {
            if (e.type.equals("mining")) alreadyQueued_mine = true;
            if (e.type.equals("fuel_making")) alreadyQueued_fuel = true;
            if (e.type.equals("research_making")) alreadyQueued_research_points = true;
            if (alreadyQueued_mine && alreadyQueued_fuel && alreadyQueued_research_points) break;
        }

        if (!alreadyQueued_mine) {
            Game_E mine = new Game_E(current_t, 100, () -> sta_colony.mining(), "mining");
            EventsHandleing.events.add(mine);
        }
        if (!alreadyQueued_fuel && sta_colony.factory_fuel >= 1 && sta_colony.ura_235 >= 100) {
            Game_E fuel = new Game_E(current_t, 40, () -> sta_colony.fuel_making(), "fuel_making");
            EventsHandleing.events.add(fuel);
        }
        if (!alreadyQueued_research_points) {
            Game_E research = new Game_E(current_t, 20, () -> sta_colony.research_points_making(), "research_making");
            EventsHandleing.events.add(research);
        }
        sta_colony.money();
    }
}