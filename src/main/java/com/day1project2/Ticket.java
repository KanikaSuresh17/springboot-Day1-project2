package com.day1project2;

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
     public void setId(int id) {
         this.id = id;
     }
     public void setTitle(String title) {
         this.title = title;
     }
     public void setStatus(String status) {
         this.status = status;
     }
        public void displayTicketDetails() {
            System.out.println("Ticket ID: " + id);
            System.out.println("Title: " + title);
            System.out.println("Status: " + status);
        }
     
}
