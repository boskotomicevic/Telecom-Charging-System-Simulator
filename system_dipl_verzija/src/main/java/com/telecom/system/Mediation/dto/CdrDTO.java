package com.telecom.system.Mediation.dto;

public class CdrDTO {

    private String caller;
    private String callee;
    private long startTime;
    private int duration;
    private double cost;
    private String status;

    public CdrDTO() {
    }

    public CdrDTO(String caller, String callee, long startTime, int duration,double cost, String status) {
        this.caller = caller;
        this.callee = callee;
        this.startTime = startTime;
        this.duration = duration;
        this.cost = cost;
        this.status = status;
    }

    public String getCaller() {
        return caller;
    }

    public void setCaller(String caller) {
        this.caller = caller;
    }

    public String getCallee() {
        return callee;
    }

    public void setCallee(String callee) {
        this.callee = callee;
    }

    public long getStartTime() {
        return startTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "CdrDTO{" +
                "caller='" + caller + '\'' +
                ", callee='" + callee + '\'' +
                ", startTime=" + startTime +
                ", duration=" + duration +
                ", cost=" + cost +
                ", status='" + status + '\'' +
                '}';
    }
}
