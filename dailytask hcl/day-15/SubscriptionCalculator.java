
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.Period;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.Map;
import java.util.HashMap;

// Custom exception
class SubscriptionNotFoundException extends RuntimeException {

    public SubscriptionNotFoundException(String message) {
        super(message);
    }
}

// Subscription class
class Subscription {

    private int subscriptionId;
    private String customerName;
    private LocalDate startDate;
    private int durationMonths;

    // Do not use Optional as a class field
    public Subscription(int subscriptionId, String customerName,
                        LocalDate startDate, int durationMonths) {

        this.subscriptionId = subscriptionId;
        this.customerName = customerName;
        this.startDate = startDate;
        this.durationMonths = durationMonths;
    }

    public int getSubscriptionId() {
        return subscriptionId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    // Calculate subscription expiry
    public LocalDate getExpiryDate() {
        return startDate.plusMonths(durationMonths);
    }

    // Calculate remaining days
    public long getDaysRemaining() {
        return ChronoUnit.DAYS.between(
                LocalDate.now(), getExpiryDate()
        );
    }

    // Calculate grace period
    public LocalDate getGracePeriodEndDate(int graceDays) {
        return getExpiryDate().plusDays(graceDays);
    }
}

// Main class
public class SubscriptionCalculator {

    // Find subscription using Optional
    public static Optional<Subscription> findSubscription(
            int id, Map<Integer, Subscription> subscriptions) {

        return Optional.ofNullable(subscriptions.get(id));
    }

    // Find customer email using Optional
    public static Optional<String> findCustomerEmail(
            String customerName, Map<String, String> emails) {

        return Optional.ofNullable(emails.get(customerName));
    }

    public static void main(String[] args) {

        DateTimeFormatter dateFormatter =
                DateTimeFormatter.ofPattern("dd MMMM yyyy");

        DateTimeFormatter dateTimeFormatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        // Create subscription
        Subscription subscription = new Subscription(
                101,
                "Arun",
                LocalDate.of(2026, 12, 1),
                3
        );

        Map<Integer, Subscription> subscriptions = new HashMap<>();
        subscriptions.put(101, subscription);

        Map<String, String> customerEmails = new HashMap<>();
        customerEmails.put("Arun", "arun@example.com");

        // --------------------------------
        // 1. LocalDate
        // --------------------------------

        System.out.println("===== SUBSCRIPTION DETAILS =====");

        System.out.println("Customer: " +
                subscription.getCustomerName());

        System.out.println("Start Date: " +
                subscription.getStartDate().format(dateFormatter));

        System.out.println("Expiry Date: " +
                subscription.getExpiryDate().format(dateFormatter));

        System.out.println("Days Remaining: " +
                subscription.getDaysRemaining());

        // --------------------------------
        // 2. Period
        // --------------------------------

        Period subscriptionPeriod = Period.between(
                subscription.getStartDate(),
                subscription.getExpiryDate()
        );

        System.out.println("Subscription Period: " +
                subscriptionPeriod.getMonths() + " months");

        // --------------------------------
        // 3. Grace period
        // --------------------------------

        int graceDays = 7;

        System.out.println("Grace Period: " + graceDays + " days");

        System.out.println("Grace Period End Date: " +
                subscription.getGracePeriodEndDate(graceDays)
                        .format(dateFormatter));

        // --------------------------------
        // 4. LocalDateTime and Duration
        // --------------------------------

        LocalDateTime currentDateTime = LocalDateTime.now();

        LocalDateTime reminderDateTime =
                currentDateTime.plusDays(1);

        Duration reminderDuration = Duration.between(
                currentDateTime,
                reminderDateTime
        );

        System.out.println("\n===== DATE AND TIME =====");

        System.out.println("Current Date and Time: " +
                currentDateTime.format(dateTimeFormatter));

        System.out.println("Reminder Date and Time: " +
                reminderDateTime.format(dateTimeFormatter));

        System.out.println("Hours Until Reminder: " +
                reminderDuration.toHours());

        // --------------------------------
        // 5. ZonedDateTime: IST and UTC
        // --------------------------------

        ZonedDateTime istTime =
                ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));

        ZonedDateTime utcTime =
                istTime.withZoneSameInstant(ZoneId.of("UTC"));

        System.out.println("\n===== TIME ZONE CONVERSION =====");

        System.out.println("IST: " + istTime);
        System.out.println("UTC: " + utcTime);

        // --------------------------------
        // 6. Optional.of()
        // --------------------------------

        Optional<Subscription> existingSubscription =
                Optional.of(subscription);

        System.out.println("\n===== OPTIONAL EXAMPLES =====");

        System.out.println("Optional.of(): " +
                existingSubscription.isPresent());

        // --------------------------------
        // 7. Optional.ofNullable()
        // --------------------------------

        String couponCode = null;

        Optional<String> optionalCoupon =
                Optional.ofNullable(couponCode);

        System.out.println("Optional.ofNullable(): " +
                optionalCoupon.orElse("NO-COUPON"));

        // --------------------------------
        // 8. Optional.empty()
        // --------------------------------

        Optional<String> emptyCoupon = Optional.empty();

        System.out.println("Optional.empty(): " +
                emptyCoupon.isPresent());

        // --------------------------------
        // 9. Optional.orElse()
        // --------------------------------

        String coupon = optionalCoupon.orElse("DEFAULT-COUPON");

        System.out.println("orElse(): " + coupon);

        // --------------------------------
        // 10. Optional.orElseGet()
        // --------------------------------

        String backupCoupon = emptyCoupon.orElseGet(
                () -> "GENERATED-COUPON"
        );

        System.out.println("orElseGet(): " + backupCoupon);

        // --------------------------------
        // 11. Optional.map()
        // --------------------------------

        String customerName = existingSubscription
                .map(Subscription::getCustomerName)
                .orElse("Unknown Customer");

        System.out.println("map(): " + customerName);

        // --------------------------------
        // 12. Optional.flatMap()
        // --------------------------------

        String customerEmail = existingSubscription
                .flatMap(sub -> findCustomerEmail(
                        sub.getCustomerName(), customerEmails
                ))
                .orElse("Email Not Available");

        System.out.println("flatMap(): " + customerEmail);

        // --------------------------------
        // 13. Find subscription by ID
        // --------------------------------

        System.out.println("\n===== SUBSCRIPTION SEARCH =====");

        Optional<Subscription> result =
                findSubscription(101, subscriptions);

        System.out.println("Subscription Found: " +
                result.isPresent());

        // --------------------------------
        // 14. orElseThrow() with custom exception
        // --------------------------------

        Subscription foundSubscription = findSubscription(
                101, subscriptions
        ).orElseThrow(
                () -> new SubscriptionNotFoundException(
                        "Subscription not found!"
                )
        );

        System.out.println("Found Customer: " +
                foundSubscription.getCustomerName());

        // --------------------------------
        // 15. Test missing subscription
        // --------------------------------

        Optional<Subscription> missingSubscription =
                findSubscription(999, subscriptions);

        System.out.println("Missing Subscription Found: " +
                missingSubscription.isPresent());

        try {
            missingSubscription.orElseThrow(
                    () -> new SubscriptionNotFoundException(
                            "Subscription ID 999 not found!"
                    )
            );
        } catch (SubscriptionNotFoundException exception) {
            System.out.println("Exception Handled: " +
                    exception.getMessage());
        }
    }
}
