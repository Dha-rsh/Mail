package com.mailbackend.model;

import java.sql.Timestamp;

public class Mail {

    private int id;
    private int sender;
    private int receiver;
    private String subject;
    private String msg;
    private Timestamp time;
    private boolean seen;

    public Mail() {}

   
    public Mail(int sender, int receiver, String subject, String msg, boolean seen) {
        this.sender = sender;
        this.receiver = receiver;
        this.subject = subject;
        this.msg = msg;
        this.seen = seen;
    }

   
    public Mail(int id, int sender, int receiver, String subject, String msg, Timestamp time, boolean seen) {
        this.id = id;
        this.sender = sender;
        this.receiver = receiver;
        this.subject = subject;
        this.msg = msg;
        this.time = time;
        this.seen = seen;
    }

   

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getSender() { return sender; }
    public void setSender(int sender) { this.sender = sender; }

    public int getReceiver() { return receiver; }
    public void setReceiver(int receiver) { this.receiver = receiver; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getMsg() { return msg; }
    public void setMsg(String msg) { this.msg = msg; }

    public Timestamp getTime() { return time; }
    public void setTime(Timestamp time) { this.time = time; }

    public boolean isSeen() { return seen; }
    public void setSeen(boolean seen) { this.seen = seen; }


    @Override
    public String toString() {
        return "Mail{" +
                "id=" + id +
                ", sender=" + sender +
                ", receiver=" + receiver +
                ", subject='" + subject + '\'' +
                ", msg='" + msg + '\'' +
                ", time=" + time +
                ", seen=" + seen +
                '}';
    }
}