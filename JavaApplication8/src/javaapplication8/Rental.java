
package javaapplication8;

public class Rental {

    private String renterName;
    private String phoneNumber;
    private String carName;
    private String rentalPeriod;
    private int totalPrice;
    private String paymentMethod;

    public Rental(String renterName, String phoneNumber, String carName, String rentalPeriod, int totalPrice, String paymentMethod) {
        this.renterName = renterName;
        this.phoneNumber = phoneNumber;
        this.carName = carName;
        this.rentalPeriod = rentalPeriod;
        this.totalPrice = totalPrice;
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Renter: ").append(renterName).append("\n")
                .append("Phone: ").append(phoneNumber).append("\n")
                .append("Car: ").append(carName).append("\n")
                .append("Period: ").append(rentalPeriod).append("\n")
                .append("Price: $").append(totalPrice).append("\n")
                .append("Payment: ").append(paymentMethod);
        return builder.toString();
    }
}
