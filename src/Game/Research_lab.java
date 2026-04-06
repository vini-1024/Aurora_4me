package Game;

import UI.Main_window_game;


public class Research_lab {
    public static void research(Techs sele) {
            sele.researched = true;
    }
    public static boolean research_cons(Techs sele, Colony sta_colony) {
        if (sele != null && sta_colony.research_points >= sele.cost) {
            sta_colony.research_points -= sele.cost;
            sta_colony.window.update_passtime();
            return true;
        } else {
            return false;
        }
    }
}
