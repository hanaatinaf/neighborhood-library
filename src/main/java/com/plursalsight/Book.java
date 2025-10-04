package com.plursalsight;

public class Book {
    private int id;
    private String  title;
    private  boolean isCheckedOut;
    private String checkedOutTo;

    public Book(){}// defalt contractor
    // contractor with value
    public  Book(int id,String  title, boolean isCheckedOut, String checkedOutTo){
          this.id = id;
          this.title = title;
          this.isCheckedOut = isCheckedOut;
          this.checkedOutTo = checkedOutTo;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isCheckedOut() {
        return isCheckedOut;
    }

    public void setCheckedOut(boolean checkedOut) {
        isCheckedOut = checkedOut;
    }

    public String getCheckedOutTo() {
        return checkedOutTo;
    }

    public void setCheckedOutTo(String checkedOutTo) {
        this.checkedOutTo = checkedOutTo;
    }
    public  void checkOut(String name){

    }
    public  void checkIn(){

    }
}
