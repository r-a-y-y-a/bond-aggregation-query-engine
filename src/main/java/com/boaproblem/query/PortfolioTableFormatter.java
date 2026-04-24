package com.boaproblem.query;

import com.boaproblem.portfolio.Portfolio;

public final class PortfolioTableFormatter {

    private static final String COL_PARAM  = "ID";
    private static final String COL_POS    = "Position";
    private static final String COL_CLEAN  = "Clean Price";
    private static final String COL_DIRTY  = "Dirty Price";
    private static final String COL_PV     = "PV";
    private static final int    W_PARAM    = 20;
    private static final int    W_POS      = 14;
    private static final int    W_NUM      = 18;

    private PortfolioTableFormatter() {}

    public static void print(String label, Portfolio p) {
        if (p == null) {
            System.out.println("Not found: " + label);
            return;
        }
        String border = "+" + "-".repeat(W_PARAM + 2)
                      + "+" + "-".repeat(W_POS + 2)
                      + "+" + "-".repeat(W_NUM + 2)
                      + "+" + "-".repeat(W_NUM + 2)
                      + "+" + "-".repeat(W_NUM + 2) + "+";

        System.out.println(border);
        System.out.printf("| %-" + W_PARAM + "s | %" + W_POS + "s | %" + W_NUM + "s | %" + W_NUM + "s | %" + W_NUM + "s |%n",
                COL_PARAM, COL_POS, COL_CLEAN, COL_DIRTY, COL_PV);
        System.out.println(border);
        System.out.printf("| %-" + W_PARAM + "s | %" + W_POS + "d | %" + W_NUM + ".2f | %" + W_NUM + ".2f | %" + W_NUM + ".2f |%n",
                label, p.getTotalNetQuantity(), p.getCleanPrice(), p.getDirtyPrice(), p.getTotalPV());
        System.out.println(border);
    }
}
