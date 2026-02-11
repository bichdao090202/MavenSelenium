package railway;

import java.util.Arrays;

public enum SeatType {
	HARD_SEAT("Hard seat", "HS"),
    SOFT_SEAT("Soft seat", "SS"),
    SOFT_SEAT_AIR_CONDITIONER("Soft seat with air conditioner", "SSC"),
    HARD_BED("Hard bed", "HB"),
    SOFT_BED("Soft bed", "SB"),
    SOFT_BED_AIR_CONDITIONER("Soft bed with air conditioner", "SBC");

    private final String value;
    private final String code;

    SeatType(String value, String code) {
        this.value = value;
        this.code = code;
    }

    public String getValue() {
        return value;
    }
    
    public String getCode() {
        return code;
    }
    
    public static SeatType fromValue(String value) {
        return Arrays.stream(values())
                .filter(type -> type.value.equalsIgnoreCase(value.trim()))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid SeatType value: " + value));
    }
    
    public static SeatType fromCode(String code) {
        return Arrays.stream(values())
                .filter(type -> type.code.equalsIgnoreCase(code.trim()))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid SeatType code: " + code));
    }
    
    
}