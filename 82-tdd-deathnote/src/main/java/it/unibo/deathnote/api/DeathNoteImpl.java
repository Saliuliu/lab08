package it.unibo.deathnote.api;

import java.util.List;
import java.time.LocalTime;
import java.util.ArrayList;

public class DeathNoteImpl implements DeathNote{

    List<Human> writtenHuman;
    int current;


    private class Human {
        private final String name;
        private final LocalTime writeNameTime;
        private String cause;
        private String detail;

        private Human(String name){
            this.name = name;
            this.writeNameTime = LocalTime.now();
            this.cause = "";
            this.detail = "";
        }
        
    }

    public DeathNoteImpl(){
        writtenHuman = new ArrayList<>();
        current=0;
    }

    @Override
    public String getRule(int ruleNumber) {
        if (ruleNumber < 1 || ruleNumber > RULES.size()) {
            throw new IllegalArgumentException("Rule number does not exist");
        }
        return RULES.get(ruleNumber-1);
    }

    @Override
    public void writeName(String name) {
        if (name==null) {
            throw new NullPointerException("Name cannot be null");
        }
        writtenHuman.add(new Human(name));
        current++;
    }

    @Override
    public boolean writeDeathCause(String cause) {
        if (cause == null || writtenHuman.size() == 0) {
            throw new IllegalStateException("Cause cannot be null or there is no name in the DeathNote");
        }
        if (writtenHuman.getLast().writeNameTime.plusNanos(40000000).compareTo(LocalTime.now()) >= 0) {
            this.writtenHuman.getLast().cause = cause;
            return true;
        }
        return false;
    }
    @Override
    public boolean writeDetails(String details) {
        if (details == null || writtenHuman.size() == 0) {
            throw new IllegalStateException("Details cannot be null or there is no name in the DeathNote");
        }
        if (writtenHuman.getLast().writeNameTime.plusNanos(6040000000L).compareTo(LocalTime.now()) >= 0) {
            this.writtenHuman.getLast().detail = details;
            return true;
        }
        return false;
    }

    @Override
    public String getDeathCause(String name) {
        for (Human el : writtenHuman) {
            if (el.name.equals(name)) {
                if (el.cause.isEmpty()) {
                    return "heart attack";
                }
                return el.cause;
            }
        }
        throw new IllegalArgumentException("No such name in this death note");
    }

    @Override
    public String getDeathDetails(String name) {
        for (Human el : writtenHuman) {
            if (el.name.equals(name)) {
                return el.detail;
            }
        }
        throw new IllegalArgumentException("No such name in this death note");
    }

    @Override
    public boolean isNameWritten(String name) {
        for (Human el : writtenHuman) {
            if (el.name.equals(name)) {
                return true;
            }
        }
        return false;
    }

    
}