package edu.cuny.citytech.cst.Repository;

import edu.cuny.citytech.cst.dto.ETF;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;


public class T1_ETFRepository {

    @DisplayName("Selecting the right ETFs")
    @Test
    public void testGetBestDividendStocks() {
        // Ensure ETFService is properly implemented and available
        ETFService service = new ETFService();
        List<ETF> list = service.getBestDividendStocks();

        // Print each ETF to the console (you may want to remove this in production code)
        list.forEach(System.out::println);

        // Ensure the list has a reasonable size between 20 and 300 ETFs
        assertTrue(list.size() >= 20 && list.size() <= 300, 
            "Error: Not enough data... List size: " + list.size());
    }
}
