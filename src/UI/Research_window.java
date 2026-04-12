package UI;

import Engine.EventsHandleing;
import Engine.Game_E;
import Game.Colony;
import Game.Research_lab;
import Game.Techs;
import Game.Main;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Research_window extends JFrame implements ActionListener {
    private Colony sta_colony;
    public static JComboBox<Techs> researchedNot;
    JButton research;
    JLabel desc;
    JLabel tech_cost;

    Research_window(Colony sta_colony) {
        List<Techs> NotDone = Techs.getNoDone();
        researchedNot = new JComboBox<>();
        for (Techs notdon : NotDone) {
            researchedNot.addItem(notdon);
        }
        researchedNot.setBounds(100, 100, 200, 35);
        this.add(researchedNot);

        research = new JButton("Research");
        research.setBounds(100, 135, 100, 35);
        research.addActionListener(this);
        this.add(research);

        desc = new JLabel();
        desc.setBounds(300, 100, 300, 35);
        this.add(desc);

        tech_cost = new JLabel();
        tech_cost.setBounds(300, 200, 100, 35);
        this.add(tech_cost);

        researchedNot.addActionListener(e -> {
            Techs sele = (Techs) researchedNot.getSelectedItem();
            if (sele != null) {
                desc.setText(sele.description);
                tech_cost.setText("Cost:" + sele.cost);
            }
        });

        this.sta_colony = sta_colony;
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(null);
        this.setSize(1000, 500);
        this.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == research) {
            Techs sele_tech = (Techs) researchedNot.getSelectedItem();

            boolean alreadyQueued = EventsHandleing.events.stream()
                    .anyMatch(ev -> ev.type.equals("research"));

            if (alreadyQueued) {
                JOptionPane.showMessageDialog(
                        null,
                        "You already have a research going on!",
                        "Error",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else if (Research_lab.research_cons(sele_tech, sta_colony)) {
                researchedNot.removeItem(sele_tech);
                Game_E researchEvent = new Game_E(Main.current_t, sele_tech.delay, () -> Research_lab.research(sele_tech), "research");
                EventsHandleing.events.add(researchEvent);
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "You don't have the necessary materials",
                        "Error",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        }
    }
}
