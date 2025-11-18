package it.unibo.mvc;

import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;

/**
 * A very simple program using a graphical interface.
 * 
 */
public final class SimpleGUI {
    private static final String TITLE = "My first Java graphical interface";
    private final JFrame frame = new JFrame();

    /**
     * Constructor for the gui.
     */
    public SimpleGUI() {
        final JPanel jp = new JPanel();
        final JTextArea jta = new JTextArea();
        final JButton jbSave = new JButton("Save");
        jbSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                final Controller c = new Controller();
                c.saveOnFile(jta.getText());
            }
        });
        jp.setLayout(new BorderLayout());
        jp.add(jta, BorderLayout.CENTER);
        jp.add(jbSave, BorderLayout.SOUTH);
        frame.setTitle(TITLE);
        frame.setContentPane(jp);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * view the gui.
     */
    public void display() {
        frame.pack();
        frame.setVisible(true);
    }

    /**
     * Starter.
     * 
     * @param args Arguments.
     */
    public static void main(final String... args) {
        new SimpleGUI().display();
    }
}
