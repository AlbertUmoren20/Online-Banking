package Online.Banking.demo.Controller;


import Online.Banking.demo.model.Bank;
import Online.Banking.demo.model.BankAccount;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.math.BigDecimal;

public class Controller {

    private final Bank bank = new Bank();

    @FXML
    private TextField fullNameField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField phoneField;

    @FXML
    private TextField newUsernameField;

    @FXML
    private PasswordField newPasswordField;

    @FXML
    private TextField loginUsernameField;

    @FXML
    private PasswordField loginPasswordField;

    @FXML
    private Label loggedInUserLabel;

    @FXML
    private Label accountNumberLabel;

    @FXML
    private Label balanceLabel;

    @FXML
    private TextField depositAmountField;

    @FXML
    private TextField withdrawAmountField;

    @FXML
    private TextField transferAccountField;

    @FXML
    private TextField transferAmountField;

    @FXML
    private TextArea messageArea;

    @FXML
    public void initialize() {
        createDemoAccount();
        showMessage("Welcome to Online Banking.");
        showMessage("Demo account created: username = john, password = 1234");
    }

    @FXML
    private void handleCreateAccount() {
        try {
            BankAccount account = bank.createAccount(
                    fullNameField.getText(),
                    emailField.getText(),
                    phoneField.getText(),
                    newUsernameField.getText(),
                    newPasswordField.getText()
            );

            showMessage("Account created successfully.");
            showMessage("Account Number: " + account.getAccountNumber());

            fullNameField.clear();
            emailField.clear();
            phoneField.clear();
            newUsernameField.clear();
            newPasswordField.clear();

        } catch (Exception exception) {
            showMessage("Error: " + exception.getMessage());
        }
    }

    @FXML
    private void handleLogin() {
        try {
            BankAccount account = bank.login(
                    loginUsernameField.getText(),
                    loginPasswordField.getText()
            );

            loggedInUserLabel.setText(account.getCustomer().getFullName());
            accountNumberLabel.setText(account.getAccountNumber());
            updateBalance();

            showMessage("Login successful. Welcome, " + account.getCustomer().getFullName() + ".");

        } catch (Exception exception) {
            showMessage("Login failed: " + exception.getMessage());
        }
    }

    @FXML
    private void handleLogout() {
        try {
            bank.logout();

            loggedInUserLabel.setText("None");
            accountNumberLabel.setText("None");
            balanceLabel.setText("$0.00");

            showMessage("Logged out successfully.");

        } catch (Exception exception) {
            showMessage("Error: " + exception.getMessage());
        }
    }

    @FXML
    private void handleDeposit() {
        try {
            BigDecimal amount = new BigDecimal(depositAmountField.getText());

            bank.deposit(amount);
            updateBalance();

            showMessage("Deposited $" + amount);
            depositAmountField.clear();

        } catch (Exception exception) {
            showMessage("Deposit failed: " + exception.getMessage());
        }
    }

    @FXML
    private void handleWithdraw() {
        try {
            BigDecimal amount = new BigDecimal(withdrawAmountField.getText());

            bank.withdraw(amount);
            updateBalance();

            showMessage("Withdrew $" + amount);
            withdrawAmountField.clear();

        } catch (Exception exception) {
            showMessage("Withdraw failed: " + exception.getMessage());
        }
    }

    @FXML
    private void handleTransfer() {
        try {
            String receiverAccountNumber = transferAccountField.getText();
            BigDecimal amount = new BigDecimal(transferAmountField.getText());

            bank.transfer(receiverAccountNumber, amount);
            updateBalance();

            showMessage("Transferred $" + amount + " to " + receiverAccountNumber);

            transferAccountField.clear();
            transferAmountField.clear();

        } catch (Exception exception) {
            showMessage("Transfer failed: " + exception.getMessage());
        }
    }

    @FXML
    private void handleRefreshBalance() {
        try {
            updateBalance();
            showMessage("Balance refreshed.");

        } catch (Exception exception) {
            showMessage("Error: " + exception.getMessage());
        }
    }

    @FXML
    private void handleCloseAccount() {
        try {
            bank.closeLoggedInAccount();

            loggedInUserLabel.setText("None");
            accountNumberLabel.setText("None");
            balanceLabel.setText("$0.00");

            showMessage("Account closed successfully.");

        } catch (Exception exception) {
            showMessage("Close account failed: " + exception.getMessage());
        }
    }

    private void updateBalance() {
        balanceLabel.setText("$" + bank.viewBalance());
    }

    private void showMessage(String message) {
        messageArea.appendText(message + "\n");
    }

    private void createDemoAccount() {
        BankAccount john = bank.createAccount(
                "John Doe",
                "john@example.com",
                "1234567890",
                "john",
                "1234"
        );

        BankAccount mary = bank.createAccount(
                "Mary Smith",
                "mary@example.com",
                "9876543210",
                "mary",
                "4321"
        );

        john.deposit(new BigDecimal("5000"));
        mary.deposit(new BigDecimal("3000"));
    }

}
