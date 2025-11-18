package it.unibo.mvc;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Implementation of Controller interface.
 */
public final class SimpleController implements Controller {
    private final List<String> msms;
    private String msm;

    /**
     * Create an empty list.
     */
    public SimpleController() {
        this.msms = new ArrayList<>();
        this.msm = "";
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setMsm(final String msm) {
        Objects.requireNonNull(msm, "Null message.");
        this.msm = msm;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getMsm() {
        return this.msm;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<String> getMsms() {
        return List.copyOf(this.msms);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void printStdOut() {
        if (this.msm.isEmpty() || this.msm.isBlank()) {
            throw new IllegalStateException("The msm is emty or blanck.");
        }
        msms.add(msm);
        System.out.println(msm); //NOPMD i KNOW.
    }

}
