package com.example.lekcja_09_01;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private Button buttontak;
    private Button buttonnie;

    private ArrayList<Pytania> wszystkiepytania = new ArrayList<>();
    private int LicznikPytan;
    private ImageView imageView;
    private TextView textView;
    private Button button;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        wszystkiepytania.add(new Pytania("Czy na zdjeciu jest leonardo da vinci?", true, R.drawable.leonardo));
        wszystkiepytania.add(new Pytania("Czy na zdjeciu jest tygrys?", false, R.drawable.lew));
        wszystkiepytania.add(new Pytania("Czy na zdjeciu jest mclaren?", true, R.drawable.mclaren));

        buttontak = findViewById(R.id.button1);
        buttonnie = findViewById(R.id.button2);
        imageView = findViewById(R.id.imageView);
        textView = findViewById(R.id.textView);

        button = findViewById(R.id.button3);

       buttontak.setOnClickListener(
               new View.OnClickListener() {
                   @Override
                   public void onClick(View view) {
                       if(wszystkiepytania.get(LicznikPytan).isOdpowiedz() == true) {
                           Toast.makeText(MainActivity.this, "To jest dobra odpowiedź", Toast.LENGTH_SHORT).show();
                       } else {
                           Toast.makeText(MainActivity.this, "To jest zła odpowiedź", Toast.LENGTH_SHORT).show();
                       }
                   }
               }
       );

     buttonnie.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (wszystkiepytania.get(LicznikPytan).isOdpowiedz() == false) {

                            Toast.makeText(MainActivity.this, "To jest zła odpowiedź", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(MainActivity.this, "To jest dobra odpowwiedź", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );
     button.setOnClickListener(
             new View.OnClickListener() {
                 @Override
                 public void onClick(View view) {
                     LicznikPytan++;
                     if(LicznikPytan < wszystkiepytania.size()) {
                         wyswietlPytanie(LicznikPytan);
                     }
                 }
             }
     );
    }


    private void wyswietlPytanie(int ktore) {
        Pytania pytania = wszystkiepytania.get(ktore);
        textView.setText(pytania.getTresc());
        imageView.setImageResource(pytania.getIdZdjecia());
    }
}