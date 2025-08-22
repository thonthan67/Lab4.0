package com.example.lab40;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public  class MainActivity extends AppCompatActivity{
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

public static void main(String[] args) {
    //User
    User User1 = new User();
    User User2 = new User();
    //User1
    User1.userName = "Por334";
    User1.gender = "Male";
    User1.age = 19;
    User1.email = "Por334@gmail.com";
    User1.passcode = "5584";
    User1.showPasscode();
    User1.showProfile();

    //User2
    User2.userName = "Patchara09";
    User2.gender = "Male";
    User2.age = 20;
    User2.email = "Patchara09@gmail.com";
    User2.passcode = "1111";
    User2.showPasscode();
    User2.showProfile();
    //Note
        /*Note note1 = new Note();
        //note1
        note1.title = "Game diary";
        note1.context = "none";
        note1.dateCreated = "01/08/1999";

        note1.getSummary();*/

    TextNote textNote1 = new TextNote();
    textNote1.title = "Game diary";
    //textNote1.textContent = "none";
    textNote1.setTextContent("none");
    textNote1.dateCreated = "01/08/1999";
    textNote1.display();

    TextNote textNote2 = new TextNote();
    textNote2.title = "Game diary";
    //textNote2.textContent = "none";
    textNote2.setTextContent("none");
    textNote2.dateCreated = "19/08/1997";
    textNote2.display();
}
}