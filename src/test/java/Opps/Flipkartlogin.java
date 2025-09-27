package Opps;

public class Flipkartlogin {

    static String flipkartHomepage = "Flipkart Home page..";
    static String selectProduct = "Select the I-phone";
    static String AddtoCart = "Add the product to cart";
    static String Checkout = "Proceed with checkout";
    static String selectAddress = "Add the new address. || Select it if it was already added.";
    static String selectPayment = "Select payment mode as Cash on Delivery!";
    static String ThankYoupage = "Order is placed thank you sir/madam for choosing flipkart.";

    public static void openingFlipkartHomepage(){
        System.out.println(flipkartHomepage);
    }

    public static void clickOnIphone(){
        System.out.println(selectProduct);
    }

    public static String clickOnAddtoCart(){
        return AddtoCart;
    }

    public static void clickOnCheckout(){
        System.out.println(Checkout);
    }

    public static void selectAddressOnCheckoutpage(){
        System.out.println(selectAddress);
    }

    public static void clickOnpayment(){
        System.out.println(selectPayment);
    }

    public static String checkThankyoupage(){
        return ThankYoupage;
    }


    public static void main(String[] args){
        openingFlipkartHomepage();
        clickOnIphone();
        System.out.println(clickOnAddtoCart());
        clickOnCheckout();
        selectAddressOnCheckoutpage();
        clickOnpayment();
        System.out.println(checkThankyoupage());


    }






}
