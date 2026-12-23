package ex_24_Enum;

public class Lab01_Enum_Example {
    public static void main(String[] args) {
        System.out.println("Hexcode of Red : "+Colors_code.RED.getHexCode());

        System.out.println("Hexcode of Yellow : "+Colors_code.YELLOW.getHexCode());

        Colors_code.YELLOW.setHexCode("#00F23");
        System.out.println("Hexcode of Yellow after assigning new Color Code : "+Colors_code.YELLOW.getHexCode());

        System.out.println("Urls of Google:"+API_URLs.Google.getUrls());
        System.out.println("Urls of Facebook:"+API_URLs.Facebook.getUrls());

    }
}
