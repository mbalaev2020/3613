package com.learningjava.leraningjava.dto;

public record TopStock(int rank, String symbol, String companyName
		, float quantRating, float wallStreetRating, float marketCap, float divYield){

		public static TopStock populate(String row) {
	        if (row == null || row.isEmpty()) {
	            return new TopStock(0, "NA", "NA", 0, 0, 0, 0);
	        }

	        String[] values = row.split(","); 

	        try {
	            int rank = Integer.parseInt(values[0].trim());
	            String symbol = values[1].trim();
	            String companyName = values[2].trim();
	            float quantRating = Float.parseFloat(values[3].trim());
	            float wallStreetRating = Float.parseFloat(values[4].trim());
	            float marketCap = Float.parseFloat(values[5].trim());
	            float divYield = Float.parseFloat(values[6].trim());

	            return new TopStock(rank, symbol, companyName, quantRating, wallStreetRating, marketCap, divYield);
	        } catch (Exception e) {
	            System.err.println("Error parsing row: " + row);
	            e.printStackTrace();
	            return new TopStock(0, "NA", "NA", 0, 0, 0, 0);
	        }
	    }
	}


