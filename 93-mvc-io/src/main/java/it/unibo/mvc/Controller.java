package it.unibo.mvc;

import java.util.List;

/**
 * Rappresent the printing on the stdout.
 */
public interface Controller {
    /**
     * Check if msm is not null and then set msm.
     * 
     * @param msm Msm to set.
     */
    void setMsm(String msm);

    /**
     * Get the actual msm.
     * 
     * @return Actual msm.
     */
    String getMsm();

    /**
     * Get the list of printed msm.
     * 
     * @return list of printed msm.
     */
    List<String> getMsms();

    /**
     * Print a msm.
     */
    void printStdOut();
}
