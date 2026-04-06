package Game;

import Engine.Game_E;
import UI.Main_window_game;
import UI.Research_window;

public class Research_lab {
    public static void research(Techs sele) {
            sele.researched = true;
    }
    public static boolean research_cons(Techs sele) {
        if (sele != null && Main.colony_pl.research_points >= sele.cost) {
            Main.colony_pl.research_points -= sele.cost;
            Main_window_game.update_passtime();
            return true;
        } else {
            return false;
        }
    }
}
