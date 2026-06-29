package Online.Banking.demo.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {

    private final TransactionType type;
    private final BigDecimal amount;
    private final LocalDateTime dateTime;
    private final String description;

    public Transaction(TransactionType type, BigDecimal amount, String description) {
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.dateTime = LocalDateTime.now();
    }

    public TransactionType getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public String getDescription() {
        return description;
    }
}
