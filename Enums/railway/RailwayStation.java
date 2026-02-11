package railway;

public enum RailwayStation {

    
    PHAN_THIET("Phan Thiết"),
    NHA_TRANG("Nha Trang"),
    DA_NANG("Đà Nẵng"),
    HUE("Huế"),
    SAI_GON("Sài Gòn"),
    QUANG_NGAI("Quảng Ngãi");
	

    private final String value;

    RailwayStation(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}