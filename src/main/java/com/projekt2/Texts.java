package com.projekt2;

//Förälder klass till "books" och "magazines"
public abstract class Texts {
    protected String id;
    protected String title;
    protected boolean isAvailable;

    public Texts(String id, String title, boolean isAvailable) {
        this.id = id;
        this.title = title;
        this.isAvailable = isAvailable;
    }

    public abstract String getId();

    public abstract String getTitle();

    public abstract boolean getIsAvailable();

    public abstract boolean setIsAvailable();
}
