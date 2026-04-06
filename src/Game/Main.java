package Game;

import Engine.EventsHandleing;
import Engine.Game_E;
import UI.Main_window_game;
import galaxy.Star_System;

public class Main {
    public static int current_t = 0;
    public static int tick_rate = 10;
    public static Colony colony_pl = new Colony(1000, 1000, Star_System.solar_system().getPlanetList().get(2), 1000, 100, 10000);

    public static void main(String[] args) {
        new Main_window_game();
        Star_System.solar_system();
    }
    public static void passtime10() {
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
            Game_E mine = new Game_E(current_t, 100, () -> colony_pl.mining(), "mining");
            EventsHandleing.events.add(mine);
        }
        if (!alreadyQueued_fuel && colony_pl.factory_fuel >= 1 && colony_pl.ura_235 >= 100) {
            Game_E fuel = new Game_E(current_t, 40, () -> colony_pl.fuel_making(), "fuel_making");
            EventsHandleing.events.add(fuel);
        }
        if (!alreadyQueued_research_points) {
            Game_E research = new Game_E(current_t, 20, () -> colony_pl.research_points_making(), "research_making");
            EventsHandleing.events.add(research);
        }
        Main.colony_pl.money();
    }
}