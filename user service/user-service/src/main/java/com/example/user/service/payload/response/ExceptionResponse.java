package com.example.user.service.payload.response;

import java.time.LocalDateTime;

public class ExceptionResponse {

    private String  massage ;
    private String error ;
    private LocalDateTime timestemp;

    public String getMassage() {
        return massage;
    }

    @Override
    public String toString() {
        return "ExceptionResponse{" +
                "massage='" + massage + '\'' +
                ", error='" + error + '\'' +
                ", timestemp=" + timestemp +
                '}';
    }

    public ExceptionResponse(String massage, String error, LocalDateTime timestemp) {
        this.massage = massage;
        this.error = error;
        this.timestemp = timestemp;
    }

    public void setMassage(String massage) {
        this.massage = massage;
    }

    public ExceptionResponse() {
        super();
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    protected void finalize() throws Throwable {
        super.finalize();
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public LocalDateTime getTimestemp() {
        return timestemp;
    }

    public void setTimestemp(LocalDateTime timestemp) {
        this.timestemp = timestemp;
    }
}
