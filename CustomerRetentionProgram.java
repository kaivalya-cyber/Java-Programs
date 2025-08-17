public class CustomerRetentionProgram {
    // This file contains the Customer and PrefCust classes
}

class Customer {
    private String name;
    private String email;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}

class PrefCust extends Customer {
    private double purchaseAmount;
    private int customerHistory;
    private double discount;

    public PrefCust(String name, String email, double purchaseAmount, int customerHistory) {
        super(name, email);
        this.purchaseAmount = purchaseAmount;
        this.customerHistory = customerHistory;
        this.discount = getDiscount();
    }

    public double getPurchaseAmount() {
        return purchaseAmount;
    }

    public void setPurchaseAmount(double purchaseAmount) {
        this.purchaseAmount = purchaseAmount;
        this.discount = getDiscount(); // Recalculate discount when purchase amount changes
    }

    public int getCustomerHistory() {
        return customerHistory;
    }

    public void setCustomerHistory(int customerHistory) {
        this.customerHistory = customerHistory;
        this.discount = getDiscount(); // Recalculate discount when customer history changes
    }

    public double getDiscount() {
        double averagePurchase = purchaseAmount / customerHistory;

        if (customerHistory >= 3 && averagePurchase >= 15000) {
            return 10.0;
        } else if (customerHistory >= 2 && averagePurchase >= 10000) {
            return 7.5;
            } else if (customerHistory >= 1 && averagePurchase >= 5000)
                return 5.0;
            else {
                return 0.0;
        }
        }
    public String getTier() {
        double averagePurchase = purchaseAmount / customerHistory;

        if (customerHistory >= 3 && averagePurchase >= 15000) {
            return "gold";
        } else if (customerHistory >= 2 && averagePurchase >= 10000) {
            return "silver";
        } else if (customerHistory >= 1 && averagePurchase >= 5000)
            return "bronze";
        else {
            return "regular";
        }
    }
    @Override
    public String toString() {
        return "PrefCust{" +
                "name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", purchaseAmount='" +getPurchaseAmount() + '\'' +
                ", customerHistory='" +getCustomerHistory() + '\'' +
                ", discount='" + getDiscount() + '\''
    }
}

public class CustClient {
    public static void main(String[] args) {
        // Create Bronze tier customer
        PrefCust bronzeCustomer = new PrefCust("John Doe", "john@example.com", 5000, 1);

        // Create Silver tier customer
        PrefCust silverCustomer = new PrefCust("Jane Smith", "jane@example.com", 25000, 2);

        // Create Gold tier customer
        PrefCust goldCustomer = new PrefCust("Bob Johnson", "bob@example.com", 60000, 3);

        // Print customer details
        System.out.println("Bronze Customer:");
        System.out.println(bronzeCustomer);
        System.out.println();

        System.out.println("Silver Customer:");
        System.out.println(silverCustomer);
        System.out.println();

        System.out.println("Gold Customer:");
        System.out.println(goldCustomer);
        System.out.println();
    }
}
