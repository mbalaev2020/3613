package edu.cuny.citytech.cst.Service;

import edu.cuny.citytech.cst.dto.ETF;
import edu.cuny.citytech.cst.gpa.GPACalculator;

public class ETFService {

    public float getDividendScore(ETF etf) {
        return GPACalculator.getGPA(etf.getDividends());
    }

    public float getRiskScore(ETF etf) {
        return GPACalculator.getGPA(etf.getRisk());
    }

    public float getLiquidityScore(ETF etf) {
        return GPACalculator.getGPA(etf.getLiquidity());
    }

    public float getExpensesScore(ETF etf) {
        return GPACalculator.getGPA(etf.getExpenses());
    }

    public String toString(ETF etf) {
        StringBuilder builder = new StringBuilder();
        builder.append("Symbol: ");
        builder.append(etf.getSymbol());
        builder.append(" | Dividends: ");
        builder.append(etf.getDividends());
        builder.append(" | Dividend Score: ");
        builder.append(this.getDividendScore(etf));
        builder.append(" | Liquidity: ");
        builder.append(etf.getLiquidity());
        builder.append(" | Liquidity Score: ");
        builder.append(this.getLiquidityScore(etf));
        builder.append(" | Risk: ");
        builder.append(etf.getRisk());
        builder.append(" | Risk Score: ");
        builder.append(this.getRiskScore(etf));
        builder.append(" | Expenses Score: ");
        builder.append(this.getExpensesScore(etf));
        builder.append(" | Yield: ");
        builder.append(etf.getYield());
        builder.append(" | Frequency: ");
        builder.append(etf.getFrequency());
        return builder.toString();
    }
}
