package com.telecom.system.Charging;

import com.telecom.system.model.ChargingModels.RatingRule;
import com.telecom.system.model.MediationModels.CallRecord;
import com.telecom.system.model.MediationModels.DataSession;
import com.telecom.system.model.MediationModels.SmsRecord;
import com.telecom.system.model.MediationModels.Subscriber;
import com.telecom.system.repo.MediationRepo.DataSesstionRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


@Service
public class RatingEngineImpl implements RatingEngine{



    @Override
    public double calculateCallCost(CallRecord call) {
        double totalCost = 0.00;

        Subscriber caller = call.getCaller();

        String callerMsisdn = caller.getMsisdn();
        String calleMsisdn = call.getCalleeMsisdn();

        String callerStartOfPhoneNumber = callerMsisdn.substring(0, 5);
        String calleStartOfPhoneNumber = calleMsisdn.substring(0, 5);

        int minutesBilled = (call.getDuration() + 59) / 60;

        if (callerStartOfPhoneNumber.equals(calleStartOfPhoneNumber)) {
            totalCost = minutesBilled * 5.99;
        } else {
            double callConnection = 2.99;
            double pricePerMinute = 7.99;
            totalCost = minutesBilled * (callConnection + pricePerMinute);
        }

        return totalCost;
    }

    @Override
    public double calculateSmsCost(SmsRecord sms) {



        double totalSmsCost = 0.00;

        Subscriber sender = sms.getSender();

        String senderNumber = sender.getMsisdn();
        String recipientNumber = sms.getRecipientMsisdn();

        if (senderNumber.substring(0,5).equals(recipientNumber.substring(0,5))) {
            totalSmsCost += 1.99;
        }
        else{
            totalSmsCost += 2.99;
        }


        return totalSmsCost;
    }


    @Override
    public double calculateDataCost(double totalUsedData, double usedData) {

        if (usedData <= 0) {
            return 0.00;
        }

        double cost = 0.00;

        double previousUsage = totalUsedData - usedData;

        // Deo do 500 MB
        if (previousUsage < 500) {
            double dataInFirstTier = Math.min(
                    usedData,
                    500 - Math.max(previousUsage, 0)
            );

            cost += dataInFirstTier * 0.074;
            usedData -= dataInFirstTier;
            previousUsage += dataInFirstTier;
        }

        // Deo od 500 do 2000 MB
        if (usedData > 0 && previousUsage < 2000) {
            double dataInSecondTier = Math.min(
                    usedData,
                    2000 - previousUsage
            );

            cost += dataInSecondTier * 0.053;
            usedData -= dataInSecondTier;
            previousUsage += dataInSecondTier;
        }

        // Sve preko 2000 MB
        if (usedData > 0) {
            cost += usedData * 0.012;
        }

        return cost;
    }
}
