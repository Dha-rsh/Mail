package com.mailbackend.dto;

public class AddMail {

    private int id;
    private int sender;
    private String receiver;
    private String subject;
    private String msg;
    private boolean seen;

    public AddMail() {}

   
    public AddMail(int sender,String receiver, String subject, String msg, boolean seen) {
        this.sender=sender;
        this.receiver = receiver;
        this.subject = subject;
        this.msg = msg;
        this.seen = seen;
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getSender() { return sender; }
    public void setSender(int sender) { this.sender = sender; }

    public String getReceiver() { return receiver; }
    public void setReceiver(String receiver) { this.receiver = receiver; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getMsg() { return msg; }
    public void setMsg(String msg) { this.msg = msg; }

    public boolean isSeen() { return seen; }
    public void setSeen(boolean seen) { this.seen = seen; }


    @Override
    public String toString() {
        return "Mail{" +
                "id=" + id +
                ", receiver=" + receiver +
                ", subject='" + subject + '\'' +
                ", msg='" + msg + '\'' +
                ", seen=" + seen +
                '}';
    }
}
