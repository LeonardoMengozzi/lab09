package it.unibo.mvc;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

/**
 * A very simple program using a graphical interface.
 * 
 */
public final class SimpleGUIWithFileChooser {
    private static final String TITLE = "My second Java graphical interface";
    private final JFrame frame = new JFrame();
    private final Controller controller;

    /**
     * Constructor for the gui.
     */
    public SimpleGUIWithFileChooser() {
        this.controller = new Controller();
        final JPanel jp = new JPanel();
        final JPanel jpUpper = new JPanel();
        final JTextField jtf = new JTextField();
        jtf.setEditable(false);
        jtf.setText(this.controller.getPathOfCurrentFile());
        final JTextArea jta = new JTextArea();
        final JButton jbSave = new JButton("Save");
        jbSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                SimpleGUIWithFileChooser.this.controller.saveOnFile(jta.getText());
            }
        });
        final JButton jbBrowse = new JButton("Browse...");
        jbBrowse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                final JFileChooser jfc = new JFileChooser();
                switch (jfc.showOpenDialog(jbBrowse)) {
                    case JFileChooser.APPROVE_OPTION:
                        SimpleGUIWithFileChooser.this.controller.setCurrentFile(jfc.getSelectedFile());
                        jtf.setText(SimpleGUIWithFileChooser.this.controller.getPathOfCurrentFile());
                        break;
                    case JFileChooser.CANCEL_OPTION:
                        return;
                    default:
                        JOptionPane.showMessageDialog(jbBrowse, e, TITLE, 0);
                        break;
                }
            }
        });
        jpUpper.setLayout(new BorderLayout());
        jpUpper.add(jtf, BorderLayout.CENTER);
        jpUpper.add(jbBrowse, BorderLayout.LINE_END);
        jp.setLayout(new BorderLayout());
        jp.add(jpUpper, BorderLayout.NORTH);
        jp.add(jta, BorderLayout.CENTER);
        jp.add(jbSave, BorderLayout.SOUTH);
        frame.setTitle(TITLE);
        frame.setContentPane(jp);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * Display the gui.
     */
    public void display() {
        frame.pack();
        frame.setVisible(true);
    }

    /**
     * Starter.
     * 
     * @param args arguments.
     */
    public static void main(final String... args) {
        new SimpleGUIWithFileChooser().display();
    }

}
