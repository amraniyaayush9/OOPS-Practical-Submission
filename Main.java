package club.app;

import club.model.BasicMembership;
import club.model.FreezeLimitException;
import club.model.Freezable;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {

    public static void main(String[] args) {

        Membership[] memberships = new Membership[4];

        memberships[0] = new BasicMembership("Asha", 3);
        memberships[1] = new BasicMembership("Ravi");
        memberships[2] = new PremiumMembership("Meera", 6);
        memberships[3] = new PremiumMembership("Karan", 12);

        for (Membership m : memberships) {
            System.out.println("Created: " + m.receipt());
        }
        try {
            BasicMembership tina = new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        Membership meera = memberships[2];
        Membership karan = memberships[3];
        Membership asha = memberships[0];

        handleFreeze(meera, 20);
        handleFreeze(meera, 15);
        handleFreeze(karan, 30);
        handleFreeze(asha, 10);

        double total = 0;

        for (Membership m : memberships) {
            total += m.totalFee();
        }

        System.out.println("Memberships created: "
                + Membership.getCreated());

        System.out.println("Total fees: Rs. "
                + String.format("%.2f", total));
    }

    private static void handleFreeze(Membership m, int days) {

        if (m instanceof Freezable) {

            Freezable f = (Freezable) m;

            try {
                f.freeze(days);
                System.out.println(m.getName()
                        + ": frozen " + days + " day(s)");
            } catch (FreezeLimitException e) {
                System.out.println(m.getName()
                        + ": " + e.getMessage());
            }

        } else {

            System.out.println(m.getName()
                    + ": freezing not available for "
                    + m.type());
        }
    }
}