package org.icesi.integrativetaskii.model;

public class Achievement {
    private String name;
    private boolean isCompleted;

    public Achievement(String name) {
        this.name = name;
        this.isCompleted = false;
    }

    public String getName() {
        return name;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void complete() {
        this.isCompleted = true;
    }
}

