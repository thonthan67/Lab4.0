package com.example.lab40;
public class TextNote extends  Note{
    //Attribute
    private String textContent;

    //getter method
    public String getTextContent(){
        return textContent;
    }

    //setter method
    public void setTextContent(String inputText){
        this.textContent = inputText;
    }


    //method
    @Override
    void display() {
        System.out.println(title + ":" + textContent + "(" + dateCreated + ")");
    }
}