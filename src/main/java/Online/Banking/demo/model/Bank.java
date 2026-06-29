package Online.Banking.demo.model;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Bank {

    private final Map<String, BankAccount> accountsByNumber;
    private final Map<String, BankAccount> accountsByUsername;
    private BankAccount loggedInAccount;

    public Bank() {
        this.accountsByNumber = new HashMap<>();
        this.accountsByUsername = new HashMap<>();
    }

    public BankAccount createAccount(
            String fullName,
            String email,
            String phoneNumber,
            String username,
            String password
    ) {
        if (accountsByUsername.containsKey(username)) {
            throw new IllegalArgumentException("Username already exists.");
        }

        String customerId = generateCustomerId();
        String accountNumber = generateAccountNumber();

        Customer customer = new Customer(
                customerId,
                fullName,
                email,
                phoneNumber,
                username,
                password
        );

        BankAccount account = new BankAccount(accountNumber, customer);

        accountsByNumber.put(accountNumber, account);
        accountsByUsername.put(username, account);

        return account;
    }

    public BankAccount login(String username, String password) {
        BankAccount account = accountsByUsername.get(username);

        if (account == null || !account.getCustomer().checkPassword(password)) {
            throw new IllegalArgumentException("Invalid username or password.");
        }

        loggedInAccount = account;
        return loggedInAccount;
    }

    public void logout() {
        loggedInAccount = null;
    }

    public BankAccount getLoggedInAccount() {
        if (loggedInAccount == null) {
            throw new IllegalStateException("No user is logged in.");
        }

        return loggedInAccount;
    }

    public BigDecimal viewBalance() {
        return getLoggedInAccount().getBalance();
    }

    public void deposit(BigDecimal amount) {
        getLoggedInAccount().deposit(amount);
    }

    public void withdraw(BigDecimal amount) {
        getLoggedInAccount().withdraw(amount);
    }

    public void transfer(String receiverAccountNumber, BigDecimal amount) {
        BankAccount senderAccount = getLoggedInAccount();
        BankAccount receiverAccount = accountsByNumber.get(receiverAccountNumber);

        if (receiverAccount == null) {
            throw new IllegalArgumentException("Receiver account not found.");
        }

        senderAccount.transferTo(receiverAccount, amount);
    }

    public void closeLoggedInAccount() {
        BankAccount account = getLoggedInAccount();

        account.closeAccount();

        accountsByNumber.remove(account.getAccountNumber());
        accountsByUsername.remove(account.getCustomer().getUsername());

        loggedInAccount = null;
    }

    public BankAccount findAccountByNumber(String accountNumber) {
        return accountsByNumber.get(accountNumber);
    }

    public Collection<BankAccount> getAllAccounts() {
        return accountsByNumber.values();
    }

    private String generateCustomerId() {
        return "CUST-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private String generateAccountNumber() {
        return "ACCT-" + UUID.randomUUID().toString().substring(0, 10).toUpperCase();
    }
}
