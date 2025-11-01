package in.gadgethub.Utility;

import javax.mail.MessagingException;

public class MailMessage {
    
    // Registration Success Mail
    public static void registrationSuccess(String recipientMailId, String name) throws MessagingException {
        String subject = "Welcome to " + AppInfo.appName + " – Registration Successful!";
        String htmlTextMessage = "<html><body>"
                + "<h2 style='color:green;'>Welcome to " + AppInfo.appName + "</h2>"
                + "<p>Hi <b>" + name + "</b>,</p>"
                + "<p>Thank you for signing up with <b>" + AppInfo.appName + "</b>. "
                + "We are excited to have you with us! </p>"
                + "<p>As a welcome gift, we are offering you an extra <b>10% OFF</b> "
                + "(up to ₹500) on your first purchase.</p>"
                + "<p><b>PROMO CODE:</b> " + AppInfo.appName.toUpperCase() + "500</p>"
                + "<p>Explore our latest electronics collection with discounts up to <b>60% OFF</b>. "
                + "Hurry up and grab the best deals today!</p>"
                + "<br><p>Happy Shopping,<br>Team " + AppInfo.appName + "</p>"
                + "</body></html>";

        JavaMailUtil.sendMail(recipientMailId, subject, htmlTextMessage);
    }

    // Transaction Success Mail
    public static void transactionSuccess(String recipientEmail, String name) throws MessagingException {
        String subject = " Transaction Successful – Thank You for Shopping with " + AppInfo.appName;
        String htmlTextMessage = "<html><body>"
                + "<h2 style='color:green;'>Thank You for Shopping with " + AppInfo.appName + "</h2>"
                + "<p>Hi <b>" + name + "</b>,</p>"
                + "<p>Your transaction has been completed successfully. "
                + "We truly appreciate your trust in us. /p>"
                + "<p><b>Order Status:</b> Confirmed<br>"
                + "<b>Delivery Charges:</b> FREE<br>"
                + "<b>Offers Applied:</b> Applicable Discounts</p>"
                + "<p>Your order is being processed and will be delivered shortly.</p>"
                + "<p>Stay tuned for more exclusive deals and exciting offers!</p>"
                + "<br><p>Best Regards,<br>Team " + AppInfo.appName + "</p>"
                + "</body></html>";

        JavaMailUtil.sendMail(recipientEmail, subject, htmlTextMessage);
    }

    // Order Shipped Mail
    public static void OrderShipped(String recipientEmail, String name) throws MessagingException {
        String subject = "Your Order Has Been Shipped! – " + AppInfo.appName;
        String htmlTextMessage = "<html><body>"
                + "<h2 style='color:blue;'>Great News from " + AppInfo.appName + "!</h2>"
                + "<p>Hi <b>" + name + "</b>,</p>"
                + "<p>We’re excited to let you know that your order has been <b>shipped</b>. </p>"
                + "<p><b>Order Status:</b> Shipped<br>"
                + "<b>Estimated Delivery:</b> Within 3-5 business days<br>"
                + "<b>Shipping Charges:</b> FREE</p>"
                + "<p>You can track your order anytime from your account on our website.</p>"
                + "<p>Thank you once again for choosing <b>" + AppInfo.appName + "</b>. "
                + "We hope you enjoy your purchase!</p>"
                + "<br><p>Best Regards,<br>Team " + AppInfo.appName + "</p>"
                + "</body></html>";

        JavaMailUtil.sendMail(recipientEmail, subject, htmlTextMessage);
    }
}
