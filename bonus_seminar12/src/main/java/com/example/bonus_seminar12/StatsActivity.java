package com.example.bonus_seminar12;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class StatsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_stats);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView tv = findViewById(R.id.caloinescu_tudor_tv2);

        int nrProduse = 0;
        double pretMediu = 0;
        List<Produs> listaDb = MainActivity.database.getProdusDAO().getAllProduse();
        for (Produs p : listaDb)
        {
            pretMediu += p.getPrice();
            if (p.getPrice() >= 50) nrProduse++;
        }

        pretMediu /= listaDb.size();
        tv.append("Pret mediu: " + pretMediu + " \n\n");
        tv.append("Nr produse cu pret >= 50 " + nrProduse + "\n\n");
    }
}