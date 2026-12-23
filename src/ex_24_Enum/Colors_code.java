package ex_24_Enum;

public enum Colors_code {

    RED("#FF0000"),
    GREEN("#61FF33"),
    BLUE("#3377FF"),
    YELLOW("#4477FF");

    Colors_code(String hexCode) {
        this.hexCode=hexCode;

    }
    public void setHexCode(String hexCode) {
        this.hexCode = hexCode;
    }

    private String hexCode;
    public String getHexCode() {
        return hexCode;
    }


}