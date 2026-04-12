package UI;

import Game.Colony;
import Game.Main;
import galaxy.Planet;
import galaxy.Star_System;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main_window_game extends JFrame implements ActionListener {
    private Colony sta_colony;
    JButton pass_time10;
    JButton production;
    JButton rocket;
    JButton research;
    JButton close;

    JLabel deul;
    JLabel ura_238l;
    JLabel ura235l;

    JLabel fuel;
    JLabel money;
    JLabel staying;
    JLabel coal;
    JLabel research_points;

    private JLabel deupl = new JLabel();
    private JLabel ura_238pl = new JLabel();
    private JLabel poppl = new JLabel();

    DefaultMutableTreeNode star_system = new DefaultMutableTreeNode();
    JTabbedPane tabbedPane = new JTabbedPane();

    JPanel tab1 = new JPanel();
    JPanel tab2 = new JPanel();

    public Main_window_game(Colony sta_colony) {
        tabbedPane.setBounds(700, 100, 200, 400);
        tabbedPane.addTab("Tab 1", tab1);
        tabbedPane.addTab("Tab 2", tab2);

        pass_time10 = new JButton("Pass Time +10");
        pass_time10.setBounds(100, 50, 150, 35);
        pass_time10.addActionListener(this);
        this.add(pass_time10);

        production = new JButton("Production tab");
        production.setBounds(100, 600, 300, 35);
        production.addActionListener(this);
        this.add(production);

        rocket = new JButton("Make a rocket");
        rocket.setBounds(600, 600, 150, 35);
        rocket.addActionListener(this);
        this.add(rocket);

        research = new JButton("Research tab");
        research.setBounds(650, 200, 150, 35);
        research.addActionListener(this);
        this.add(research);

        close = new JButton("Exit the Game");
        close.setBounds(800, 100, 200, 35);
        close.addActionListener(this);
        this.add(close);

        deul = new JLabel();
        deul.setText("Deuterium: " + sta_colony.get_deu());
        deul.setBounds(500, 100, 300, 35);
        this.add(deul);

        ura_238l = new JLabel();
        ura_238l.setText("Uranium-238: " + sta_colony.get_ura_238());
        ura_238l.setBounds(500, 135, 300, 35);
        this.add(ura_238l);

        ura235l = new JLabel();
        ura235l.setText("Uranium-235: " + sta_colony.get_ura_235());
        ura235l.setBounds(500, 170, 300, 35);
        this.add(ura235l);

        fuel = new JLabel();
        fuel.setText("Fuel: " + sta_colony.fuel);
        fuel.setBounds(500, 310, 300, 35);
        this.add(fuel);

        coal = new JLabel();
        coal.setText("Coal: " + sta_colony.coal);
        coal.setBounds(500, 340, 300, 35);
        this.add(coal);

        deupl.setBounds(150, 200, 300, 35);
        this.add(deupl);

        ura_238pl.setBounds(150, 235, 300, 35);
        this.add(ura_238pl);

        poppl.setBounds(150, 270, 300, 35);
        this.add(poppl);

        money = new JLabel();
        money.setText("Money: " + sta_colony.get_money());
        money.setBounds(500, 325, 300, 35);
        this.add(money);

        staying = new JLabel();
        staying.setText("Staying Planet: " + sta_colony.stay());
        staying.setBounds(500, 355, 300, 35);
        this.add(staying);

        research_points = new JLabel();
        research_points.setText("Research points: " + sta_colony.research_points);
        research_points.setBounds(500, 400, 300, 35);
        this.add(research_points);

        for (Planet p: Star_System.solar_system().getPlanetList()) {
            star_system.add(new DefaultMutableTreeNode(p.get_name()));
        }

        JTree tree = new JTree(star_system);

        tree.addTreeSelectionListener(e -> {
            DefaultMutableTreeNode selected = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
            if (selected == null) return;
            String selected_name = selected.getUserObject().toString();

            for (Planet p: Star_System.solar_system().getPlanetList()) {
                if (p.get_name().equals(selected_name)) {
                    deupl.setText("Deuterium: " + p.get_deup());

                    ura_238pl.setText("Uranium-238: " + p.get_ura238p());

                    poppl.setText("Population(planet): " + p.get_poppl());

                    revalidate();
                    repaint();

                    break;
                }
            }

        });

        JScrollPane scrollPane = new JScrollPane();

        tree.setBounds(25, 150, 400, 300);
        tree.setVisible(true);
        this.add(tree);

        this.add(scrollPane);
        this.sta_colony = sta_colony;
        this.setTitle(sta_colony.stay() + " || Population: " + sta_colony.staying_planet.poppl);
        this.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        this.setLayout(null);
        this.setSize(1000, 700);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==pass_time10) {
            Main.passtime10(sta_colony);

        } else if (e.getSource()==production) {
            new Production_window(sta_colony);
        } else if (e.getSource()==rocket) {
            new Rocket_window(sta_colony);
        } else if (e.getSource()==research) {
            new Research_window(sta_colony);
        } else if (e.getSource()==close) {
            dispose();
        }
    }
    public void update_passtime() {
        deul.setText("Deuterium: " + sta_colony.get_deu());
        ura_238l.setText("Uranium-238: " + sta_colony.get_ura_238());
        ura235l.setText("Uranium-235: " + sta_colony.get_ura_235());
        deupl.setText("Deuterium: " + sta_colony.staying_planet.get_deup());
        ura_238pl.setText("Uranium-238: " + sta_colony.staying_planet.get_ura238p());
        money.setText("Money: " + sta_colony.get_money());
        fuel.setText("Fuel:" + sta_colony.get_fuel());
        research_points.setText("Research points: " + sta_colony.research_points);
    }
}
