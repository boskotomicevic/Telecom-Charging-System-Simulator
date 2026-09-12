package com.telecom.system.Mediation.dto;

import java.time.LocalDateTime;

public class SmsDto {

    private String sender;
    private String reciever;
    private LocalDateTime sendTime;
    private int smsStatus;

    public SmsDto(String sender, String reciever, LocalDateTime sendTime, int smsStatus) {
        this.sender = sender;
        this.reciever = reciever;
        this.sendTime = sendTime;
        this.smsStatus = smsStatus;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getReciever() {
        return reciever;
    }

    public void setReciever(String reciever) {
        this.reciever = reciever;
    }

    public LocalDateTime getSendTime() {
        return sendTime;
    }

    public void setSendTime(LocalDateTime sendTime) {
        this.sendTime = sendTime;
    }

    public int getSmsStatus() {
        return smsStatus;
    }

    public void setSmsStatus(int smsStatus) {
        this.smsStatus = smsStatus;
    }

    @Override
    public String toString() {
        return "SmsDto{" +
                "sender='" + sender + '\'' +
                ", reciever='" + reciever + '\'' +
                ", sendTime=" + sendTime +
                ", smsStatus=" + smsStatus +
                '}';
    }
}
