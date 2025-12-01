package ua.model;

import ua.util.Utils;

public abstract class BaseEntity {
    protected String id;

    public BaseEntity() {
        this.id = Utils.generateId();
    }

    protected BaseEntity(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Override
    public abstract String toString();
}