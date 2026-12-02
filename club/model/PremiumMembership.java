package club.model;

public class PremiumMembership extends Membership implements Freezable {
    private static final double MONTHLY_FEE = 2500.00;

    private int frozenDays;

    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    public PremiumMembership(String name) {
        this(name, 1);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    protected double monthlyFee() {
        return MONTHLY_FEE;
    }

    @Override
    public double totalFee() {
        double total = super.totalFee();
        return getMonths() >= 6 ? total * 0.90 : total;
    }

    @Override
    public void freeze(int days) throws FreezeLimitException {
        if (days <= 0) {
            throw new InvalidDurationException("Freeze duration must be greater than zero days.");
        }
        if (frozenDays + days > Freezable.MAX_FREEZE_DAYS) {
            throw new FreezeLimitException(
                    "Freeze limit exceeded: only " + (Freezable.MAX_FREEZE_DAYS - frozenDays)
                            + " day(s) left");
        }
        frozenDays += days;
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }

}
