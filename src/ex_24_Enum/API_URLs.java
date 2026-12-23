package ex_24_Enum;

public enum API_URLs {
    Google("www.google.com"), // Enum is stored in key-value pairs
    Youtube("www.youtube.com"),
    Facebook("www.facebook.com");

    API_URLs(String urls){
        this.urls=urls;
    }
    private String urls;

    public String getUrls() {
        return urls;
    }
}




