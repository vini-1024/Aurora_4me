package Game;

import java.util.Random;
import UI.Main_window_game;
import UI.Production_window;
import galaxy.Planet;

import javax.swing.*;

public class colony {
    public int mines_deu;
    public int mines_ura;
    public int mines_coal;
    public int deu;
    public int ura_238;
    public int centrifuge;
    public int ura_235;
    public int factory_fuel;
    public int fuel;
    public int money;
    public int energy;
    public int energy_spenders;
    public int coal;
    public int generators;
    public int research_lab;
    public int research_points;
    public Planet staying_planet;

    public colony(int mine_deu, int mine_ura, Planet sta, int mine_coal, int centrifuge_ini, int money_ini) {
        this.mines_deu = mine_deu;
        this.mines_ura = mine_ura;
        this.staying_planet = sta;
        this.mines_coal = mine_coal;
        this.centrifuge = centrifuge_ini;
        this.money = money_ini;
    }

    public void mining() {
        this.deu += this.mines_deu * staying_planet.poppl;
        staying_planet.deup_mine(this.mines_deu * staying_planet.poppl);

        this.ura_238 += this.mines_ura * staying_planet.poppl;
        staying_planet.ura_238p_mine(this.mines_ura * staying_planet.poppl);

        coal += mines_coal * staying_planet.poppl;

        System.out.println("Successfully mined");
        System.out.println("Colony minerals: \nDeuterium: " + this.deu + "\nUranium-238: " + ura_238);
        Main_window_game.update_passtime();
    }

    public void fuel_making() {
        if (ura_235 >= 100 && factory_fuel >= 1) {
            ura_235 -= 100;
            fuel += 200 * factory_fuel;
            Main_window_game.update_passtime();
            System.out.println(fuel);
        }
    }

    public void centri_con(int centrifuge_result) {
            centrifuge += centrifuge_result;
            Production_window.update_Pro();
    }

    public boolean centri_con_cons(int centrifuge_result) {
        if (money >= 10000 * centrifuge_result && deu >= 1000 * centrifuge_result) {
            money -= 10000 * centrifuge_result;
            deu -= 1000 * centrifuge_result;
            return true;
        } else {
            return false;
        }
    }

    public void centrifuge_u() {
        Random rand = new Random();
        double rate = Math.log10(centrifuge + 1) * (rand.nextDouble() * 0.08 + 0.01) / 10.0;
        int lost = (int) (rate * this.ura_238);

        lost = Math.min(lost, this.ura_238);

        this.ura_235 += lost;
        this.ura_238 -= lost;

        System.out.println("Colony minerals: \nUranium-238: " + this.ura_238 + "\nUranium-235: " + this.ura_235);
        Main_window_game.update_passtime();
    }

    public void mines_deu_con(int mines_deu_plus) {
            mines_deu += mines_deu_plus;
            Production_window.update_Pro();
    }

    public boolean mines_deu_con_cons(int mines_deu_plus) {
        if (money >= 10000 * mines_deu_plus) {
            money -= 1000 * mines_deu_plus;
            Main_window_game.update_passtime();
            return true;
        } else {
            return false;
        }
    }

    public void mines_ura_con(int mines_ura_plus) {
            mines_ura += mines_ura_plus;
            Production_window.update_Pro();
    }

    public boolean mines_ura_con_cons(int mines_ura_plus) {
        if (money >= 10000 * mines_ura_plus) {
            money -= 1000 * mines_ura_plus;
            Main_window_game.update_passtime();
            return true;
        } else {
            return false;
        }
    }

    public void mines_coal_con(int mines_coal_plus) {
            mines_coal += mines_coal_plus;
            Production_window.update_Pro();
    }

    public boolean mines_coal_con_cons(int mines_coal_plus) {
        if (money >= 1000 * mines_coal_plus) {
            money -= 1000 * mines_coal_plus;
            Main_window_game.update_passtime();
            return true;
        } else {
            return false;
        }
    }

    public void fuel_fac_con(int fuel_fac_plus) {
            factory_fuel += fuel_fac_plus;
            Production_window.update_Pro();
    }

    public boolean fuel_fac_con_cons(int fuel_fac_plus) {
        if (deu >= 3000 * fuel_fac_plus && ura_235 >= 500 * fuel_fac_plus && money >= 3000 * fuel_fac_plus) {
            deu -= 3000 * fuel_fac_plus;
            ura_235 -= 500 * fuel_fac_plus;
            money -= 3000 * fuel_fac_plus;
            Main_window_game.update_passtime();
            return true;
        } else {
            return false;
        }
    }

    public void money() {
        money += staying_planet.poppl * 1000;
    }

    public void gena_const() {
        if (staying_planet.poppl >= 50 && money >= 5000 && deu >= 400) {
            money -= 5000;
            deu -= 400;
            generators += 1;
            Production_window.update_Pro();
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "You don´t have the necessary materials",
                    "Error",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    public void energy_mak() {
        if (coal >= 100) {
            energy = (int) (generators * Math.cos(20)) - (energy_spenders);
            coal -= 100;
            Main_window_game.update_passtime();
        }
    }

    public void research_lab_con() {
        if (money >= 3000) {
            money -= 3000;
            research_lab += 1;
            Production_window.update_Pro();
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "You don´t have the necessary materials",
                    "Error",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    public void research_points_making() {
        if (deu >= 100 && research_lab >= 1 && ura_235 >= 100) {
            deu -= 100;
            ura_235 -= 100;
            research_points += research_lab * 200;
        }
    }

    public int get_deu() {
        return this.deu;
    }

    public int get_ura_238() {
        return this.ura_238;
    }

    public int get_ura_235() {
        return this.ura_235;
    }

    public int get_Mines_deu() {
        return this.mines_deu;
    }

    public int get_Mines_ura() {
        return this.mines_ura;
    }

    public int get_money() {
        return this.money;
    }

    public int get_fuel() {
        return this.fuel;
    }

    public String stay() {
        return staying_planet.get_name();
    }
}
