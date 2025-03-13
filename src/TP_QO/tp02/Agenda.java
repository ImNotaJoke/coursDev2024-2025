package TP_QO.tp02;

import java.util.ArrayList;

/**
 * Représente un agenda contenant une liste d'événements.
 */
class Agenda {
    private ArrayList<Event> events;

    public Agenda() {
        this.events = new ArrayList<>();
    }

    /**
     * Ajoute un événement s'il ne chevauche pas d'autres événements.
     */
    public void addEvent(Event evt) {
        if (!conflicting(evt)) {
            events.add(evt);
            events.sort((e1, e2) -> e1.start.compareTo(e2.start));
        }
    }

    /**
     * Vérifie s'il y a un conflit avec un événement existant.
     */
    public boolean conflicting(Event evt) {
        for (Event e : events) {
            if (e.overlap(evt)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Retourne une représentation textuelle de l'agenda.
     */
    @Override
    public String toString() {
        return "Agenda [events=" + events + "]";
    }
    
}