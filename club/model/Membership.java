package club.model;

public abstract class Membership {
    private static int nextId = 1;

    private final String id;
    private final String name;
    private final int months;

    protected Membership(String name, int months) {
        if (months < 1 || months > 24) {
            throw new InvalidDurationException(
                    "Invalid duration: " + months + " (allowed 1 to 24)");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Member name cannot be empty.");
        }

        this.id = String.format("FC%03d", nextId++);
        this.name = name.trim();
        this.months = months;
    }

    public final String getId() {
        return id;
    }

    public final String getName() {
        return name;
    }

    public final int getMonths() {
        return months;
    }

    public abstract String type();

    protected abstract double monthlyFee();

    public double totalFee() {
        return monthlyFee() * months;
    }

    public String receipt() {
        return String.format("%s %s %s %d month(s) Rs. %.2f",
                id, name, type(), months, totalFee());
    }

    public static int getCreated() {
        return nextId - 1;
    }
}
