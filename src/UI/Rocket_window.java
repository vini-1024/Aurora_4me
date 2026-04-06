package UI;

import Game.Rocket;
import Game.Techs;
import galaxy.Planet;
import galaxy.Star_System;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Rocket_window  extends JFrame implements ActionListener{
    static JComboBox<Techs> engines;
    static JButton mk_rocket;
    static JLabel planet_selection;
    static JComboBox<Planet> sele_planet;



    Rocket_window() {

        List<Techs> engine = Techs.getEngineDone();
        engines = new JComboBox<>();
        for (Techs engne : engine) {
            engines.addItem(engne);
        }
        engines.setBounds(100, 100, 300, 35);
        this.add(engines);

        mk_rocket = new JButton("Make a rocket");
        mk_rocket.setBounds(100, 135, 300, 35);
        mk_rocket.addActionListener(this);
        this.add(mk_rocket);
        //make a rocket

        planet_selection = new JLabel();
        planet_selection.setBounds(600, 100, 300, 35);
        planet_selection.setText("Destination");
        this.add(planet_selection);

        sele_planet = new JComboBox<>();
        List<Planet> planet = Star_System.solar_system().getPlanetList();
        for (Planet p : planet) {
            sele_planet.addItem(p);
        }
        sele_planet.setBounds(600, 135, 100, 35);
        this.add(sele_planet);

        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(null);
        this.setSize(1000, 500);
        this.setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
