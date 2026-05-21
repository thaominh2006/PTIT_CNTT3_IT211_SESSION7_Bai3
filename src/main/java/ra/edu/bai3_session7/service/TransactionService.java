package ra.edu.bai3_session7.service;
import org.springframework.stereotype.Service;
import ra.edu.bai3_session7.annotation.RequiresOTP;

@Service
public class TransactionService {
    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Withdraw successful: " + amount + " VND";
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        return "Transfer successful: " + amount + " VND to " + toUser;
    }

    public String getBalance(String accountNumber) {
        return "Current balance: 10,000,000 VND";
    }
}
