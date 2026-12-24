package com.example.soap.ws.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.soap.ws.loaneligibility.Acknowledgement;
import com.example.soap.ws.loaneligibility.CustomerRequest;

@Service
public class LoanEligibilityService {
    public Acknowledgement checkLoanEligibility(CustomerRequest request) {
        Acknowledgement ack = new Acknowledgement();
        List<String> mismatch = ack.getCriteriaMismatch();
        if (!(request.getAge() > 30 && request.getAge() <= 60))
            mismatch.add("Person age should be between 30 and 60");
        if (!(request.getYearlyIncome() > 200000))
            mismatch.add("Minimum income should be more than 200000");
        if (!(request.getCibilScore() > 500))
            mismatch.add("Low CIBIL score, please try after 6 months");
        boolean eligible = mismatch.isEmpty();
        ack.setIsEligible(eligible);
        ack.setApprovedAmount(eligible ? 500000 : 0);
        return ack;
    }
}