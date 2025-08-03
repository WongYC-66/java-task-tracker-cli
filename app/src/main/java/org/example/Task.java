package org.example;

import java.time.LocalDateTime;

public class Task {
    public static int idAcc = 0;
    private int id;
    private String description;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Task(String description){
        this.id = idAcc++;
        this.description = description;
        this.status = "to-do";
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
}
