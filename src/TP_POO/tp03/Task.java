package TP_POO.tp03;

import java.time.LocalDate;

public class Task {
    private static int counter = 0;
    
    private int idTask;
    private LocalDate creationDate;
    private LocalDate deadline;
    private TaskStatus state;
    private String description;
    private int duration;

    public Task(String description, int duration) {
        this.idTask = ++counter;
        this.creationDate = LocalDate.now();
        this.deadline = creationDate.plusDays(10);
        this.state = TaskStatus.TODO;
        this.description = description;
        this.duration = duration;
    }

    public Task(String description, LocalDate creation, LocalDate deadline, int duration) {
        this.idTask = ++counter;
        this.creationDate = creation;
        this.deadline = deadline;
        this.state = TaskStatus.TODO;
        this.description = description;
        this.duration = duration;
    }

    public int getIdTask() { return idTask; }
    public LocalDate getCreationDate() { return creationDate; }
    public LocalDate getDeadline() { return deadline; }
    public TaskStatus getState() { return state; }
    public String getDescription() { return description; }
    public int getDuration() { return duration; }

    public String toString() {
        return "T" + idTask + " = " + description + ":" + state + "(" + duration + "):" + deadline;
    }
    public void changeStatus() {
        TaskStatus[] statuses = TaskStatus.values();
        int nextIndex = (state.ordinal() + 1) % statuses.length;
        this.state = statuses[nextIndex];
    }
    
    public void changeStatus(TaskStatus newState) {
        this.state = newState;
    }
    
    public boolean isLate() {
        return !state.equals(TaskStatus.FINISHED) && LocalDate.now().isAfter(deadline);
    }

    public void delay(int nbDays) {
        this.deadline = this.deadline.plusDays(nbDays);
    }
    
    
}

