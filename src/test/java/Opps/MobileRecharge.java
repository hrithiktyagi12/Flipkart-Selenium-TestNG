package Opps;

public class MobileRecharge {

    static String amazonHomepage = "Amazon Home page";
    static String amazonPayIcon = "Click on amazon pay Icon";
    static String mobileRecharge = "Click on mobile recharge link";


    public static void openingAmazonHomepage() {
        System.out.println(amazonHomepage);
    }

    public static void clickOnAmazonPayIcon() {
        System.out.println(amazonPayIcon);
    }

    public static void clickOnMobileRechargeLink() {
        System.out.println(mobileRecharge);
    }


    public static void main(String[] args){
        openingAmazonHomepage();
        clickOnAmazonPayIcon();
        clickOnMobileRechargeLink();
    }
}
