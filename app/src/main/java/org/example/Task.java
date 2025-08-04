package org.example;

import java.time.LocalDateTime;

public class Task {
    private int id;
    private String description;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Task(int id, String description){
        this.id = id;
        this.description = description;
        this.status = "todo";
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void printSelf(){
        System.out.println("id : " + this.id);
        System.out.println("description : " + this.description);
        System.out.println("status : " + this.status);
        System.out.println("createdAt : " + this.createdAt);
        System.out.println("updatedAt : " + this.updatedAt);
    }

    public String getStatus() {
        return this.status;
    }

    public int getId() {
        return this.id;
    }

    public String getDesciption() {
        return this.description;
    }

    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public void setDescription(String newDesc) {
        this.description = newDesc;
    }

    public void setStatus(String newStatus) {
        this.status = newStatus;
    }

    public void setUpdatedAt() {
        this.updatedAt = LocalDateTime.now();
    }
}
