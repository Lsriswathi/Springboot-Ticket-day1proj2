package com.day1proj2;

public class Ticket {
    private int id;
    private String title;
    private String status;
    public Ticket(int id, String title, String status) {
        this.id = id;
        this.title = title;
        this.status = status;
    }
    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getStatus() {
        return status;
    }
    public void displayTicketDetails(){
        System.out.println("Ticket ID:" + id);
        System.out.println("Title:" + title);
        System.out.println("Status:" + status);
    }
}
