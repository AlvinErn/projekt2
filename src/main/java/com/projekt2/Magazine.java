package com.projekt2;

public class Magazine extends Texts{
    public int issueNumber;
    public String category;
    public int publishedYear;

    public Magazine(String id, String title, int issueNumber, String category, int publishedYear, boolean isAvailable){
        super(id, title, isAvailable);
        this.issueNumber = issueNumber;
        this.category = category;
        this.publishedYear = publishedYear;
    }

    @Override 
    public String getId() {
        return id;
    }

    @Override
    public String getTitle(){
        return title;
    }

    public int getIssueNumber(){
        return issueNumber;
    }

    public String getCategory(){
        return category;
    }

    public int getPublishedYear(){
        return publishedYear;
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
