package Enums;

public enum SeatCode {
    HS(SeatType.HARD_SEAT),
    SS(SeatType.SOFT_SEAT),
    SSC(SeatType.SOFT_SEAT_AIR_CONDITIONER),
    HB(SeatType.HARD_BED),
    SB(SeatType.SOFT_BED),
    SBC(SeatType.SOFT_BED_AIR_CONDITIONER);

    private final SeatType seatType;

    SeatCode(SeatType seatType) {
        this.seatType = seatType;
    }

    public SeatType getSeatType() {
        return seatType;
    }
}

