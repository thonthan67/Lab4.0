package com.example.lab40;

public class checkListnote extends Note {

    //Attribute
    String itemList ;

    //getter method
    public String getitemList(){
        return itemList;
    }


    //method
    @Override
    void display() {
        System.out.println(title + ":");
        System.out.println(itemList);
        System.out.println("Date:" + dateCreated);

    }
}