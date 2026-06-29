package Online.Banking.demo.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BankAccount {

    private final String accountNumber;
    private final Customer customer;
    private BigDecimal balance;
    private AccountStatus status;
    private final List<Transaction> transactions;

    public BankAccount(String accountNumber, Customer customer) {
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = BigDecimal.ZERO;
        this.status = AccountStatus.ACTIVE;
        this.transactions = new ArrayList<>();
    }

    public void deposit(BigDecimal amount) {
        validateActiveAccount();
        validatePositiveAmount(amount);

        balance = balance.add(amount);
        transactions.add(new Transaction(
                TransactionType.DEPOSIT,
                amount,
                "Amount deposited"
        ));
    }

    public void withdraw(BigDecimal amount) {
        validateActiveAccount();
        validatePositiveAmount(amount);

        if (balance.compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance.");
        }

        balance = balance.subtract(amount);
        transactions.add(new Transaction(
                TransactionType.WITHDRAWAL,
                amount,
                "Amount withdrawn"
        ));
    }

    public void transferTo(BankAccount receiverAccount, BigDecimal amount) {
        validateActiveAccount();

        if (receiverAccount == null) {
            throw new IllegalArgumentException("Receiver account cannot be null.");
        }

        receiverAccount.validateActiveAccount();
        validatePositiveAmount(amount);

        if (balance.compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance.");
        }

        balance = balance.subtract(amount);
        receiverAccount.balance = receiverAccount.balance.add(amount);

        transactions.add(new Transaction(
                TransactionType.TRANSFEROUT,
                amount,
                "Transferred to account " + receiverAccount.getAccountNumber()
        ));

        receiverAccount.transactions.add(new Transaction(
                TransactionType.TRANSFERIN,
                amount,
                "Received from account " + accountNumber
        ));
    }

    public void closeAccount() {
        validateActiveAccount();

        if (balance.compareTo(BigDecimal.ZERO) > 0) {
            throw new IllegalStateException("Account balance must be zero before closing the account.");
        }

        status = AccountStatus.CLOSED;
    }

    private void validateActiveAccount() {
        if (status == AccountStatus.CLOSED) {
            throw new IllegalStateException("Account is closed.");
        }
    }

    private void validatePositiveAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }
}

