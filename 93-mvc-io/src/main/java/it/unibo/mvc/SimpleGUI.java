package it.unibo.mvc;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * A very simple program using a graphical interface.
 *
 */
public final class SimpleGUI {
    private static final String TITLE = "storia di stampe";
    private final JFrame frame = new JFrame();
    private final Controller controller = new SimpleController();

    /**
     * Create the gui.
     */
    public SimpleGUI() {
        final JTextField jtf = new JTextField();
        final JTextArea jta = new JTextArea();
        final JButton jbtPrint = new JButton("Print");
        jbtPrint.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent arg0) {
                SimpleGUI.this.controller.setMsm(jtf.getText());
                SimpleGUI.this.controller.printStdOut();
            }

        });
        final JButton jbtHistory = new JButton("Show History");
        jbtHistory.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent e) {
                jta.setText(SimpleGUI.this.controller.getMsms().toString());
            }

        });
        final JPanel jp = new JPanel();
        jp.setLayout(new BorderLayout());
        jp.add(jtf, BorderLayout.NORTH);
        jp.add(jta, BorderLayout.CENTER);
        final JPanel jpUpper = new JPanel();
        jpUpper.setLayout(new BorderLayout());
        jpUpper.add(jbtPrint, BorderLayout.WEST);
        jpUpper.add(jbtHistory, BorderLayout.EAST);
        jp.add(jpUpper, BorderLayout.SOUTH);
        frame.setTitle(TITLE);
        frame.setContentPane(jp);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * Show the gui.
     */
    public void show() {
        frame.pack();
        frame.setVisible(true);
    }

    /**
     * start the progect.
     * 
     * @param args Optionals arguments.
     */
    public static void main(final String... args) {
        new SimpleGUI().show();
    }
}
