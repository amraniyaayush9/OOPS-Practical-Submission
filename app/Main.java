package club.app;

import club.model.BasicMembership;
import club.model.Freezable;
import club.model.Membership;
import club.model.PremiumMembership;
import club.model.FreezeLimitException;

public class Main {
    public static void main(String[] args) {
        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (Membership member : members) {
            System.out.println("Created: " + member.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (RuntimeException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        requestFreeze(members[2], 20);
        requestFreeze(members[2], 15);
        requestFreeze(members[3], 30);
        requestFreeze(members[0], 10);

        double total = 0.0;
        for (Membership member : members) {
            total += member.totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.printf(java.util.Locale.US, "Total fees: Rs. %.2f%n", total);
    }

    private static void requestFreeze(Membership member, int days) {
        if (member instanceof Freezable) {
            Freezable freezable = (Freezable) member;
            try {
                freezable.freeze(days);
                System.out.println(
                    member.getName() + ": frozen " +
                    freezable.getFrozenDays() + " day(s)"
                );
            } catch (FreezeLimitException e) {
                System.out.println(member.getName() + ": " + e.getMessage());
            }
        } else {
            System.out.println(
                member.getName() + ": freezing not available for " + member.type()
            );
        }
    }
}
