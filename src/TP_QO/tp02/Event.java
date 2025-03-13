package TP_QO.tp02;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Représente un événement avec un label, un lieu et une plage de dates.
 */
class Event {
    private String label;
    private String place;
    LocalDate start;
    private LocalDate end;
    private ArrayList<String> tasks;

    /**
     * Constructeurs avec chaînage pour éviter la redondance.
     */
    public Event(String label, String place, LocalDate start, LocalDate end, ArrayList<String> tasks) {
        this.label = label;
        this.place = place;
        this.start = start;
        this.end = end.isBefore(start) ? start : end;
        this.tasks = tasks != null ? tasks : new ArrayList<>();
    }

    public Event(String label, String place, LocalDate start, LocalDate end) {
        this(label, place, start, end, new ArrayList<>());
    }

    public Event(String label, String place, LocalDate start) {
        this(label, place, start, start.plusDays(1), new ArrayList<>());
    }

    public Event(String label, String place) {
        this(label, place, LocalDate.now(), LocalDate.now().plusDays(1), new ArrayList<>());
    }

    /**
     * Vérifie si l'événement chevauche un autre événement.
     */
    public boolean overlap(Event evt) {
        return !(this.end.isBefore(evt.start) || evt.end.isBefore(this.start));
    }

    @Override
    public String toString() {
        return "Event [label=" + label + ", place=" + place + ", start=" + start + ", end=" + end + ", tasks=" + tasks
                + "]";
    }

   
}