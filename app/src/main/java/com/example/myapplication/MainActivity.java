package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ArrayList<Madrosc> madrosci;
    TextView textViewLicznik;
    EditText editTextMadrosc;
    Button buttonLewo, buttonPrawo, buttonCzyPrawda, buttonZapisz;
    int aktualnaMadrosc = 0;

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

        madrosci = new ArrayList<>();
        madrosci.add(new Madrosc("Słuchaj dwa razy więcej, niż mówisz",0));
        madrosci.add(new Madrosc("Nie porównuj swojego „wewnątrz” do czyjegoś „zewnątrz”",0));
        madrosci.add(new Madrosc("Martwienie się to płacenie długu, którego jeszcze nie zaciągnąłeś",0));

        textViewLicznik = findViewById(R.id.textView);
        editTextMadrosc = findViewById(R.id.editTextText);
        buttonLewo = findViewById(R.id.button2);
        buttonPrawo = findViewById(R.id.button4);
        buttonCzyPrawda = findViewById(R.id.button1);
        buttonZapisz = findViewById(R.id.button3);

        wyswietlMadrosc(0);

        buttonLewo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                aktualnaMadrosc--;
                if (aktualnaMadrosc < 0){
                    aktualnaMadrosc = madrosci.size()-1;
                }
                wyswietlMadrosc(aktualnaMadrosc);
            }
        });

        buttonPrawo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                aktualnaMadrosc++;
                if(aktualnaMadrosc == madrosci.size()){
                    aktualnaMadrosc = 0;
                }
                wyswietlMadrosc(aktualnaMadrosc);
            }
        });

        buttonCzyPrawda.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                madrosci.get(aktualnaMadrosc).zwiekszLicznikPrawdy();
                wyswietlMadrosc(aktualnaMadrosc);
            }
        });

        buttonZapisz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               String nowaMadrosc = editTextMadrosc.getText().toString();
               madrosci.get(aktualnaMadrosc).setTekst(nowaMadrosc);
                Toast.makeText(MainActivity.this, "Zmieniono mądrość", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void wyswietlMadrosc(int i){
        editTextMadrosc.setText(madrosci.get(i).getTekst());
        textViewLicznik.setText(String.valueOf(madrosci.get(i).getCzyPrawda()));

    }
}