package sunrise.dental.clinic.model;

import java.math.BigDecimal;

/** Stores one treatment record used by the treatment management screen. */
public final class Treatment {
    private final long id;
    private final String code;
    private final String name;
    private final String description;
    private final BigDecimal standardFee;
    private final int estimatedMinutes;
    private final boolean active;

    public Treatment(
            long id,
            String code,
            String name,
            String description,
            BigDecimal standardFee,
            int estimatedMinutes,
            boolean active) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.description = description;
        this.standardFee = standardFee;
        this.estimatedMinutes = estimatedMinutes;
        this.active = active;
    }

    public long getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getStandardFee() { return standardFee; }
    public int getEstimatedMinutes() { return estimatedMinutes; }
    public boolean isActive() { return active; }
}
