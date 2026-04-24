package edu.cuny.citytech.cst.dto;

import java.util.Date;
import com.learning.java.data.annotation.Column;

public class ETF {

    @Column(index = "0") private int rank;
    @Column(index = "1") private String symbol;
    @Column(index = "2") private String fundName;
    @Column(index = "3") private float quantRating;
    @Column(index = "4") private float aum;
    @Column(index = "5") private float momentum;
    @Column(index = "6") private String expenses;
    @Column(index = "7") private String dividends;
    @Column(index = "8") private String risk;
    @Column(index = "9") private String liquidity;
    @Column(index = "10") private Date payoutDate;
    @Column(index = "11") private String yield;
    @Column(index = "12") protected String frequency;

    public int getRank() { return rank; }
    public String getSymbol() { return symbol; }
    public String getFundName() { return fundName; }
    public float getQuantRating() { return quantRating; }
    public float getAum() { return aum; }
    public float getMomentum() { return momentum; }
    public String getExpenses() { return expenses; }
    public String getDividends() { return dividends; }
    public String getRisk() { return risk; }
    public String getLiquidity() { return liquidity; }
    public Date getPayoutDate() { return payoutDate; }
    public String getYield() { return yield; }
    public String getFrequency() { return frequency; }

    @Override
    public String toString() {
        return String.format("ETF{rank=%d, symbol='%s', fundName='%s', quantRating=%.2f, aum=%.2f}",
                rank, symbol, fundName, quantRating, aum);
    }
}
