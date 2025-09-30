package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    TextView text;
    double liczba1, liczba2;
    boolean dodawanie, odejmowanie, mnozenie, dzielenie = false;
    String tekst = "";
    int[] buttonIds = {
            R.id.button0, R.id.button1, R.id.button2, R.id.button3,
            R.id.button4, R.id.button5, R.id.button6, R.id.button7, R.id.button8,
            R.id.button9, R.id.buttonClear, R.id.buttonDodawanie,
            R.id.buttonOdejmowanie, R.id.buttonDzielenie, R.id.buttonMnozenie,
            R.id.buttonWynik
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        text = findViewById(R.id.textView);
        for(int id : buttonIds){
            Button przycisk = findViewById(id);
            if(przycisk != null){
                przycisk.setOnClickListener(v -> {
                    if(id-2131230825 == 10){
                        tekst = "";
                        text.setText("");
                    }else if(id-2131230825 == 11){//dodawanie
                        liczba1 = Integer.parseInt(tekst);
                        dodawanie = true;
                        text.setText("+");
                        tekst = "";
                    }else if(id-2131230825 == 12){//dzielenie
                        liczba1 = Integer.parseInt(tekst);
                        dzielenie = true;
                        text.setText("/");
                        tekst = "";
                    }else if(id-2131230825 == 13){//mnozenie
                        liczba1 = Integer.parseInt(tekst);
                        mnozenie = true;
                        text.setText("*");
                        tekst = "";
                    }else if(id-2131230825 == 14){//odejmowanie
                        liczba1 = Integer.parseInt(tekst);
                        odejmowanie = true;
                        text.setText("-");
                        tekst = "";
                    }else if(id-2131230825 == 16){
                        liczba2 = Integer.parseInt(tekst);
                        if(dodawanie){
                            double suma = liczba1 + liczba2;
                            text.setText("=" + suma);
                            liczba1 = 0;
                            liczba2 = 0;
                            dodawanie = false;
                        } else if (odejmowanie) {
                            double roznica = liczba1 - liczba2;
                            text.setText("=" + roznica);
                            liczba1 = 0;
                            liczba2 = 0;
                            odejmowanie = false;
                        } else if (mnozenie) {
                            double iloczyn = liczba1 * liczba2;
                            text.setText("=" + iloczyn);
                            liczba1 = 0;
                            liczba2 = 0;
                            mnozenie = false;
                        } else if (dzielenie) {
                            double iloraz = liczba1/liczba2;
                            text.setText("=" + iloraz);
                            liczba1 = 0;
                            liczba2 = 0;
                            dzielenie = false;
                        }
                        tekst = "";
                    }else{
                        tekst+=id-2131230825;
                        text.setText(tekst);
                    }
                });
            }
        }

    }
}