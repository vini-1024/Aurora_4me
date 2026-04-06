package UI;

import Engine.EventsHandleing;
import Engine.Game_E;
import Game.Main;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.MissingFormatArgumentException;

public class Production_window extends JFrame implements ActionListener {

    static JLabel my_mines_deu;
    static JLabel my_mines_ura;
    static JLabel fuel_fac;
    static JLabel centri;
    static JLabel my_mines_coal;

    static JButton centrifuge;
    static JButton centri_const;
    static JButton deu_const;
    static JButton ura_const;
    static JButton fuel_const;
    static JButton coal_const;

    Production_window() {

        my_mines_deu = new JLabel();
        my_mines_deu.setText("Deuterium mines: " + Main.colony_pl.get_Mines_deu());
        my_mines_deu.setBounds(500, 240, 300, 35);
        this.add(my_mines_deu);

        my_mines_ura = new JLabel();
        my_mines_ura.setText("Uranium mines: " + Main.colony_pl.get_Mines_ura());
        my_mines_ura.setBounds(500, 275, 300, 35);
        this.add(my_mines_ura);

        fuel_fac = new JLabel();
        fuel_fac.setText("Fuel factories: " + Main.colony_pl.factory_fuel);
        fuel_fac.setBounds(500, 295, 300, 35);
        this.add(fuel_fac);

        centri = new JLabel();
        centri.setText("Centrifuges: " + Main.colony_pl.centrifuge);
        centri.setBounds(500, 200, 300, 35);
        this.add(centri);

        my_mines_coal = new JLabel();
        my_mines_coal.setText("Coal mines: " + Main.colony_pl.mines_coal);
        my_mines_coal.setBounds(500, 135, 300, 35);
        this.add(my_mines_coal);

        centrifuge = new JButton("Centrifuge U-238 to U-235");
        centrifuge.setBounds(100, 100, 200, 35);
        centrifuge.addActionListener(this);
        this.add(centrifuge);

        deu_const = new JButton("Construct Deuterium mines");
        deu_const.setBounds(100, 135,200, 35);
        deu_const.addActionListener(this);
        this.add(deu_const);

        ura_const = new JButton("Construct Uranium mines");
        ura_const.setBounds(100, 170,200, 35);
        ura_const.addActionListener(this);
        this.add(ura_const);

        centri_const = new JButton("Construct Centrifuges");
        centri_const.setBounds(100, 205, 200, 35);
        centri_const.addActionListener(this);
        this.add(centri_const);

        fuel_const = new JButton("Construct fuel factories");
        fuel_const.setBounds(100, 240, 200, 35);
        fuel_const.addActionListener(this);
        this.add(fuel_const);

        coal_const = new JButton("Construct coal mines");
        coal_const.setBounds(100, 275, 200, 35);
        coal_const.addActionListener(this);
        this.add(coal_const);

        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(null);
        this.setSize(1000, 500);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==centrifuge) {
            boolean alreadyQueued_mine = false;

            for (Game_E p : EventsHandleing.events) {
                if (p.type.equals("centrifuge")) {
                    alreadyQueued_mine = true;
                    break;
                }
            }

            if (!alreadyQueued_mine) {
                Game_E st = new Game_E(Main.current_t, 110, () -> Main.colony_pl.centrifuge_u(), "centrifuge");
                EventsHandleing.events.add(st);
                System.out.println("centrifuge started");
            }

        } else if (e.getSource()==deu_const) {
            boolean alreadyQueued_deu_const = false;
            for (Game_E p : EventsHandleing.events) {
                if (p.type.equals("const_mine_deu")) {
                    alreadyQueued_deu_const = true;
                    break;
                }
            }
            if (!alreadyQueued_deu_const) {
                String deu_result_str = JOptionPane.showInputDialog(null, "How many do you want to Construct?\n(1000 money per building)");
                if (deu_result_str != null) {
                    int deu_result_int = Integer.parseInt(deu_result_str);

                    if (Main.colony_pl.mines_deu_con_cons(deu_result_int)) {

                        Game_E st = new Game_E(Main.current_t, 50, () -> Main.colony_pl.mines_deu_con(deu_result_int), "const_mine_deu");
                        EventsHandleing.events.add(st);
                        System.out.println("construction started");

                    } else if (!Main.colony_pl.mines_deu_con_cons(deu_result_int)) {

                        JOptionPane.showMessageDialog(
                                null,
                                "You don´t have the necessary materials",
                                "Error",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                }
            }

        } else if (e.getSource()==ura_const) {
            boolean alreadyQueued_ura_const = false;
            for (Game_E p : EventsHandleing.events) {
                if (p.type.equals("const_mine_ura")) {
                    alreadyQueued_ura_const = true;
                    break;
                }
            }
            if (!alreadyQueued_ura_const) {
                String ura_result_str = JOptionPane.showInputDialog(null, "How many do you want to Construct?\n(1000 money per building)");
                if (ura_result_str != null) {
                    int ura_result_int = Integer.parseInt(ura_result_str);
                    if (Main.colony_pl.mines_ura_con_cons(ura_result_int)) {
                        Game_E st = new Game_E(Main.current_t, 50, () -> Main.colony_pl.mines_ura_con(ura_result_int), "const_mine_ura");
                        EventsHandleing.events.add(st);
                        System.out.println("construction started");
                    } else if (!Main.colony_pl.mines_ura_con_cons(ura_result_int)) {
                        JOptionPane.showMessageDialog(
                                null,
                                "You don´t have the necessary materials",
                                "Error",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                }
            }
        } else if (e.getSource()==centri_const) {
            boolean alreadyQueued = false;
            for (Game_E p : EventsHandleing.events) {
                if (p.type.equals("const_centri")) {
                    alreadyQueued = true;
                    break;
                }
            }
            if (!alreadyQueued) {
                String centri_result_str = JOptionPane.showInputDialog(null, "How many do you want to Construct?\n(10000 money and 1000 deuterium per building)");
                if (centri_result_str != null) {
                    int centri_result_int = Integer.parseInt(centri_result_str);

                    if (Main.colony_pl.centri_con_cons(centri_result_int)) {
                        Game_E st = new Game_E(Main.current_t, 80, () -> Main.colony_pl.centri_con(centri_result_int), "const_centri");
                        EventsHandleing.events.add(st);
                        System.out.println("const_centri started");

                    } else if (!Main.colony_pl.centri_con_cons(centri_result_int)) {
                        JOptionPane.showMessageDialog(
                                null,
                                "You don´t have the necessary materials",
                                "Error",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                }
            }
        } else if (e.getSource()==fuel_const) {
            boolean alreadyQueued = false;
            for (Game_E p : EventsHandleing.events) {
                if (p.type.equals("const_fuel")) {
                    alreadyQueued = true;
                    break;
                }
            }
            if (!alreadyQueued) {
                String fuel_result_str = JOptionPane.showInputDialog(null, "How many do you want to Construct?\n(3000 deuterium, 3000 money and 500 uranium-235 per building)");
                if (fuel_result_str != null) {
                    int fuel_result_int = Integer.parseInt(fuel_result_str);
                    if (Main.colony_pl.fuel_fac_con_cons(fuel_result_int)) {
                        Game_E st = new Game_E(Main.current_t, 140, () -> Main.colony_pl.fuel_fac_con(fuel_result_int), "const_fuel");
                    } else if (!Main.colony_pl.fuel_fac_con_cons(fuel_result_int)) {
                        JOptionPane.showMessageDialog(
                                null,
                                "You don´t have the necessary materials",
                                "Error",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                }
            }
        } else if (e.getSource()==coal_const) {

            boolean alreadyQueued = false;
            for (Game_E p : EventsHandleing.events) {
                if (p.type.equals("const_coal")) {
                    alreadyQueued = true;
                    break;
                }
            }
            if (!alreadyQueued) {
                String coal_result_str = JOptionPane.showInputDialog(null, "How many do you want to Construct?\n(1000 money per building)");
                if (coal_result_str != null) {
                    int coal_result_int = Integer.parseInt(coal_result_str);
                    if (Main.colony_pl.mines_coal_con_cons(coal_result_int)) {
                        Game_E st = new Game_E(Main.current_t, 80, () -> Main.colony_pl.mines_coal_con(coal_result_int), "const_coal");
                        EventsHandleing.events.add(st);
                        System.out.println("const_coal started");
                    } else if (!Main.colony_pl.mines_coal_con_cons(coal_result_int)) {
                        JOptionPane.showMessageDialog(
                                null,
                                "You don´t have the necessary materials",
                                "Error",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                }
            }
        }
    }
    public static void update_Pro() {
        my_mines_ura.setText("Uranium mines: " + Main.colony_pl.get_Mines_ura());
        my_mines_deu.setText("Deuterium mines: " + Main.colony_pl.get_Mines_deu());
        fuel_fac.setText("Fuel factories: " + Main.colony_pl.factory_fuel);
        centri.setText("Centrifuges: " + Main.colony_pl.centrifuge);
    }
}