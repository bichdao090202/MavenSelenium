package common;

import railway.RailwayStation;

public class EnumUtils {

    public static RailwayStation toStation(String value) {
    	if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Station value is empty");
        }

        String normalized = value.trim();
        
        for (RailwayStation station : RailwayStation.values()) {
            if (station.getValue().equalsIgnoreCase(normalized)) {
                return station;
            }
        }

        throw new IllegalArgumentException("Unknown station: " + value);
    }
}
