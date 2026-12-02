public class PremiumMembership extends Membership implements Freezable {

    private int frozenDays;

    public PremiumMembership(String name) {
        super(name);
    }

    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    protected double monthlyFee() {
        return 2500;
    }

    @Override
    public double totalFee() {
        double total = super.totalFee();

        if (months >= 6) {
            total = total - (0.10 * total);
        }

        return total;
    }

    @Override
    public void freeze(int days) throws FreezeLimitException {

        if (frozenDays + days <= MAX_FREEZE_DAYS) {
            frozenDays += days;
        } else {
            int left = MAX_FREEZE_DAYS - frozenDays;

            throw new FreezeLimitException(
                    "Freeze limit exceeded: only "
                            + left + " day(s) left");
        }
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }
}