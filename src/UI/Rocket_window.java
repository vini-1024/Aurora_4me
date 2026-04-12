package UI;

import Engine.EventsHandleing;
import Engine.Game_E;
import Game.Colony;
import Game.Main;
import Game.Rocket;
import Game.Techs;
import galaxy.Planet;
import galaxy.Star_System;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Rocket_window  extends JFrame implements ActionListener{
    private Colony sta_colony;
    JButton mk_rocket;

    JLabel planet_selection;

    JComboBox<Planet> sele_planet;
    JComboBox<Techs> tanks;
    JComboBox<Techs> engines;

    JTextField austronauts;
    JTextField mine_deu_take;
    JTextField mine_ura_take;
    JTextField mine_coal_take;
    JTextField centri_ini_take;
    JTextField money_take;




    Rocket_window(Colony sta_colony) {

        List<Techs> engine = Techs.getEngineDone();
        engines = new JComboBox<>();
        for (Techs engne : engine) {
            engines.addItem(engne);
        }
        engines.setBounds(100, 100, 150, 35);
        this.add(engines);

        List<Techs> tank = Techs.getTanksDone();
        tanks = new JComboBox<>();
        for (Techs tan : tank) {
            tanks.addItem(tan);
        }
        tanks.setBounds(100, 200, 150, 35);
        this.add(tanks);

        mk_rocket = new JButton("Make a rocket");
        mk_rocket.setBounds(100, 135, 100, 35);
        mk_rocket.addActionListener(this);
        this.add(mk_rocket);
        //make a rocket

        planet_selection = new JLabel();
        planet_selection.setBounds(800, 100, 300, 35);
        planet_selection.setText("Destination");
        this.add(planet_selection);

        austronauts = new JTextField("Astronauts");
        austronauts.setBounds(100, 300, 300, 35);
        this.add(austronauts);

        sele_planet = new JComboBox<>();
        List<Planet> planet = Star_System.solar_system().getPlanetList();
        for (Planet p : planet) {
            sele_planet.addItem(p);
        }
        sele_planet.setBounds(600, 135, 100, 35);
        this.add(sele_planet);

        this.add(new JLabel("Deuterium mines(to take with the rocket):")).setBounds(265, 100, 250, 35);
        mine_deu_take = new JTextField("0");
        mine_deu_take.setBounds(500, 100, 100, 35);
        this.add(mine_deu_take);

        this.add(new JLabel("Uranium mines(to take with the rocket):")).setBounds(270, 135, 250, 35);
        mine_ura_take = new JTextField("0");
        mine_ura_take.setBounds(500, 135, 100, 35);
        this.add(mine_ura_take);

        this.add(new JLabel("Coal mines(to take with the rocket):")).setBounds(295, 170, 250, 35);
        mine_coal_take = new JTextField("0");
        mine_coal_take.setBounds(500, 170, 100, 35);
        this.add(mine_coal_take);

        this.add(new JLabel("Centrifuges(to take with the rocket):")).setBounds(290, 205, 250, 35);
        centri_ini_take = new JTextField("0");
        centri_ini_take.setBounds(500, 205, 100, 35);
        this.add(centri_ini_take);

        this.add(new JLabel("Money(to take with the rocket):")).setBounds(315, 240, 250, 35);
        money_take = new JTextField("0");
        money_take.setBounds(500, 240, 100, 35);
        this.add(money_take);

        this.sta_colony = sta_colony;
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(null);
        this.setSize(1000, 500);
        this.setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==mk_rocket) {
            if (sele_planet.getSelectedItem() == null && engines.getSelectedItem() == null && tanks.getSelectedItem() == null && austronauts.getText() == null &&
                    mine_deu_take == null && mine_ura_take == null && mine_coal_take == null && centri_ini_take == null && money_take == null) {
                System.out.println("You can't make that");
            } else {
                String austronauts_str = austronauts.getText();
                int austronauts_int = Integer.parseInt(austronauts_str);
                Techs selectedEngine = (Techs) engines.getSelectedItem();
                Techs selectedTank = (Techs) tanks.getSelectedItem();
                Planet destination = (Planet) sele_planet.getSelectedItem();
                int mine_deu = Integer.parseInt(mine_deu_take.getText());
                int mine_ura = Integer.parseInt(mine_ura_take.getText());
                int mine_coal = Integer.parseInt(mine_coal_take.getText());
                int centri_ini = Integer.parseInt(centri_ini_take.getText());
                int money_take_int = Integer.parseInt(money_take.getText());
                new Rocket(destination, sta_colony.staying_planet, selectedTank, selectedEngine, austronauts_int, mine_deu, mine_ura, mine_coal, centri_ini, money_take_int);
                Game_E arrivin = new Game_E(Main.current_t, 10,() -> Rocket.arriving(mine_deu, mine_ura, mine_coal, centri_ini, money_take_int), "arriving");
                EventsHandleing.events.add(arrivin);
            }
        }
    }
}
