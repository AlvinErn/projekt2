package com.projekt2;

public class Book extends Texts{
    public String author;
    public String genre;
    public int pages;

    public Book(String id, String title, String author, String genre, int pages, boolean isAvailable){
        super(id, title, isAvailable);
        this.author = author;
        this.genre = genre;
        this.pages = pages;
    }

    @Override 
    public String getId() {
        return id;
    }

    @Override
    public String getTitle(){
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre(){
        return genre;
    }

    public int getPages(){
        return pages;
    }

    @Override
    public boolean getIsAvailable(){
        return isAvailable;
    }

    @Override
    public boolean setIsAvailable() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setIsAvailable'");
    }
}
