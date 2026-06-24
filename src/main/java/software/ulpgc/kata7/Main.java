package software.ulpgc.kata7;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main desktop = new Main();
            desktop.setVisible(true);
        });
    }

    public Main() {
        setTitle("Mi App");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton button = new JButton("Haz clic aquí");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(Main.this, "¡Hola! Esto es una app de ejemplo.");
            }
        });

        setLayout(new FlowLayout());
        add(button);
    }
}

