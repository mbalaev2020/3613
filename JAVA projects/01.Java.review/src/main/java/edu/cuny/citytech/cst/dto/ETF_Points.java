package edu.cuny.citytech.cst.dto;

import edu.cuny.citytech.cst.gpa.GPACalculator;

public class ETF_Points {

    private ETF etf;

    public ETF_Points(ETF etf) {
        this.etf = etf;
    }

    public float getExpenseScore() {
        return GPACalculator.getGPA(etf.getExpenses());
    }

    public float getDividendScore() {
        return GPACalculator.getGPA(etf.getDividends());
    }

    public float getRiskScore() {
        return GPACalculator.getGPA(etf.getRisk());
    }

    public float getLiquidityScore() {
        return GPACalculator.getGPA(etf.getLiquidity());
    }
}
