package com.example.lab40;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public  class MainActivity extends AppCompatActivity {
    Button addnoteButton;
    Button aboutMyButton;
    ImageView logo;
    Button displayNoteButton;
    ProgressBar progressBar;

    @SuppressLint("MissingInflatedId")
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
        addnoteButton = findViewById(R.id.button);
        logo = findViewById(R.id.imageView);
        logo.setImageResource(R.drawable.oop);
        addnoteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //go to About Me Activity
            }
        });

        addnoteButton = findViewById(R.id.button2);
        addnoteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //go to About Me Activity
                Intent displayNoteAct = new Intent(getApplicationContext(), AddNoteActivity.class);
                startActivity(displayNoteAct);

            }
        });
        progressBar = findViewById(R.id.progressBar2);
        progressBar.setVisibility(View.GONE);
        displayNoteButton = findViewById(R.id.button4);
        displayNoteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //1.show progress ber
                progressBar.setVisibility(View.VISIBLE);
                //2.create thread
                new Thread(() ->{
                    //2.1delay/sleep 2 seconds
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e){
                        e.printStackTrace();
                    }

                    //2.2load data from database
                    //2.3back to main thread
                    runOnUiThread(() ->  {
                        //2.4remove progress bar
                        progressBar.setVisibility(View.GONE);
                        //2.5go to Add Note Activity
                        Intent addNoteAct = new Intent(getApplicationContext(), DisplayNoteActivity.class);
                        startActivity(addNoteAct);

                    });

                }).start();
            }

            /*public static void main(String[] args) {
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
        Note note1 = new Note();
        //note1
        note1.title = "Game diary";
        note1.context = "none";
        note1.dateCreated = "01/08/1999";

        note1.getSummary();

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
            }*/
        });
    }
}