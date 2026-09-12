package com.telecom.system.Charging;

import com.telecom.system.model.ChargingModels.RatingRule;
import com.telecom.system.model.MediationModels.CallRecord;
import com.telecom.system.model.MediationModels.DataSession;
import com.telecom.system.model.MediationModels.SmsRecord;

public interface RatingEngine {
    public double calculateCallCost(CallRecord call);

    public double calculateSmsCost(SmsRecord sms );

    public double calculateDataCost(double totalUsedData, double usedData);
}
