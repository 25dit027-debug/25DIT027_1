package club.model;

public class BasicMembership extends Membership {
    private static final double MONTHLY_FEE = 1000.00;

    public BasicMembership(String name, int months) {
        super(name, months);
    }

    public BasicMembership(String name) {
        this(name, 1);
    }

    @Override
    public String type() {
        return "BASIC";
    }

    @Override
    protected double monthlyFee() {
        return MONTHLY_FEE;
    }

}
