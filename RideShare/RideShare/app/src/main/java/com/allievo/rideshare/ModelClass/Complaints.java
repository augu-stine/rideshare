package com.allievo.rideshare.ModelClass;

public class Complaints {

    String id;
    String uid;
    String user_type;
    String title;
    String message;
    String reply;

    public Complaints(String id, String uid, String user_type, String title, String message, String reply) {
        this.id = id;
        this.uid = uid;
        this.user_type = user_type;
        this.title = title;
        this.message = message;
        this.reply = reply;
    }

    public String getId() {
        return id;
    }

    public String getUid() {
        return uid;
    }

    public String getUser_type() {
        return user_type;
    }

    public String getTitle() {
        return title;
    }

    public String getMessage() {
        return message;
    }

    public String getReply() {
        return reply;
    }
}
