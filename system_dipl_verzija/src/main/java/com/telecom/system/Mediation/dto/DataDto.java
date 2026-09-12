package com.telecom.system.Mediation.dto;

import java.time.LocalDateTime;

public class DataDto {

    private String customer;

    private LocalDateTime startTime;

    private double dataUsage;

    private String dataStatus;

    public DataDto(String customer, LocalDateTime startTime, double dataUsage, String dataStatus) {
        this.customer = customer;
        this.startTime = startTime;
        this.dataUsage = dataUsage;
        this.dataStatus = dataStatus;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public double getDataUsage() {
        return dataUsage;
    }

    public void setDataUsage(double dataUsage) {
        this.dataUsage = dataUsage;
    }

    public String getDataStatus() {
        return dataStatus;
    }

    public void setDataStatus(String dataStatus) {
        this.dataStatus = dataStatus;
    }

    @Override
    public String toString() {
        return "DataDto{" +
                "customer='" + customer + '\'' +
                ", startTime=" + startTime +
                ", dataUsage=" + dataUsage +
                ", dataStatus='" + dataStatus + '\'' +
                '}';
    }
}
