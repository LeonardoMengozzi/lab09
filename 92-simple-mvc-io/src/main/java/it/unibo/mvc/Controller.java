package it.unibo.mvc;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Application controller. Performs the I/O.
 */
public class Controller {
    private File file;

    /**
     * Constructor auto set File to output.txt in the user home.
     */
    public Controller() {
        final String path = System.getProperty("user.home") 
        + System.getProperty("file.separator") 
        + "output .txt";
        file = new File(path);
    }

    /**
     * Set the File with the actual File.
     * 
     * @param f File to pass to the current file.
     */
    public void setCurrentFile(final File f) {
        this.file = f;
    }

    /**
     * Get the current file.
     * 
     * @return the current file.
     */
    public File getCurrentFile() {
        return this.file;
    }

    /**
     * Get the path of the current file.
     * 
     * @return path of current file.
     */
    public String getPathOfCurrentFile() {
        return this.file.getAbsolutePath();
    }

    /**
     * Write on the current file the strig.
     * 
     * @param msm strig to write.
     */
    public void saveOnFile(final String msm) {
        try (PrintStream ps = new PrintStream(file, StandardCharsets.UTF_8)) {
            ps.print(msm);
        } catch (final IOException e) {
            System.out.println("Error: " + e.getMessage()); // NOPMD i KNOW
        }
    }
}
