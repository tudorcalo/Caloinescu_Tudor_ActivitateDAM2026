package com.example.bonus_seminar12;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.temporal.Temporal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {


    public static ProdusDatabase database;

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


        database = Room.databaseBuilder(this,ProdusDatabase.class, "ProdusDatabase")
                .allowMainThreadQueries().fallbackToDestructiveMigration().build();


        Button btnParsare = findViewById(R.id.caloinescu_tudor_btn1);

        List<Produs> lista = new ArrayList<>();
        btnParsare.setOnClickListener(v ->
        {
            ExecutorService executor = Executors.newSingleThreadExecutor();
            Handler handler = new Handler(Looper.getMainLooper());

            executor.execute( () ->
            {
                try
                {
                    String link = "https://dummyjson.com/products?limit=10";
                    URL url = new URL(link);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));

                    StringBuilder builder = new StringBuilder();

                    String linie;
                    while ((linie = reader.readLine()) != null)
                    {
                               builder.append(linie);
                    }

                    reader.close();
                    conn.disconnect();

                    JSONObject initial = new JSONObject(builder.toString());
                    JSONArray array = initial.getJSONArray("products");
                    for (int i = 0; i< array.length(); i++)
                    {
                        JSONObject currentObj = array.getJSONObject(i);
                        String title = currentObj.getString("title");
                        String category = currentObj.getString("category");
                        double price = currentObj.getDouble("price");
                        int stock = currentObj.getInt("stock");

                        Produs p = new Produs(title,category,price,stock);
                        lista.add(p);
                    }

                    handler.post( () ->{
                        Toast.makeText(MainActivity.this, "Nr elem incarcate din fisier " +
                                lista.size(), Toast.LENGTH_SHORT).show();
                    });



                }
                catch (Exception e)
                {
                    e.printStackTrace();
                }
            });
        });

        Button btnSalveaza =findViewById(R.id.caloinescu_tudor_btn2);
        btnSalveaza.setOnClickListener( v ->
        {
            for (Produs p : lista)
            {
                database.getProdusDAO().insertUser(p);
            }
            new AlertDialog.Builder(MainActivity.this)
            .setTitle("Salvare date")
                    .setMessage("Numar elemente salvate: " + lista.size())
            .setPositiveButton("OK", null)
                    .show();
        });

        Button btnIncarcaDate = findViewById(R.id.caloinescu_tudor_btn3);
        btnIncarcaDate.setOnClickListener(v ->
        {
            EditText et = findViewById(R.id.caloinescu_tudor_et);
            TextView tv = findViewById(R.id.caloinescu_tudor_tv);
            double pretMin = Double.parseDouble(et.getText().toString());
            List<Produs> filteredList = database.getProdusDAO().getProduseFiltrate(pretMin);


            tv.setText("");

            for (Produs p : filteredList)
            {
                tv.append(p.toString() + "\n\n");
            }


        });

        Button btnStat = findViewById(R.id.caloinescu_tudor_btn4);
        btnStat.setOnClickListener(v ->
        {
            Intent it = new Intent(MainActivity.this, StatsActivity.class);
            startActivity(it);
        });
    }
}