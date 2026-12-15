package com.example.bonus_seminar_12v2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

public class MainActivity extends AppCompatActivity {


    public static CartiDatabase database;

    List<Carte> lista = new ArrayList<>();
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

        database = Room.databaseBuilder(this, CartiDatabase.class,
                "CartiDatabase").allowMainThreadQueries().fallbackToDestructiveMigration().build();



        Button btnFisier = findViewById(R.id.caloinescu_tudor_btn1);


        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        btnFisier.setOnClickListener( v -> {
            executor.execute( () ->
            {
                try
                {
                    BufferedReader reader =
                            new BufferedReader(new InputStreamReader(getAssets().open("carti.xml")));
                    DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
                    DocumentBuilder builder = factory.newDocumentBuilder();
                    Document document = builder.parse(new InputSource(reader));


                    NodeList array = document.getElementsByTagName("carte");

                    for (int i = 0; i < array.getLength(); i++)
                    {
                        Element carteObj = (Element) array.item(i);
                        String cod = carteObj.getAttribute("cod");
                        String titlu = carteObj.getElementsByTagName("titlu").item(0).getTextContent();
                        Double pret = Double.parseDouble(carteObj.getElementsByTagName("pret").item(0).getTextContent());
                        int stoc = Integer.parseInt(carteObj.getElementsByTagName("stoc").item(0).getTextContent());

                        Carte c = new Carte(cod,titlu,pret,stoc);
                        lista.add(c);
//                        Log.d("XX", c.toString());
                    }

                    reader.close();

                    handler.post( () ->
                    {
                        Toast.makeText(MainActivity.this, lista.size() + "", Toast.LENGTH_SHORT).show();
                    });
                }
                catch(Exception e )
                {
                    e.printStackTrace();
                }
            });
        });



        Button btnSalvare = findViewById(R.id.caloinescu_tudor_btn2);
        btnSalvare.setOnClickListener(v ->
        {
            for (Carte c : lista) database.getCartiDAO().insertCarte(c);
        });

        Button btnIncarca = findViewById(R.id.caloinescu_tudor_btn3);
        ListView lv = findViewById(R.id.caloinescu_tudor_lv);


        List<Carte> filteredList = new ArrayList<>();
        ArrayAdapter adapter = new ArrayAdapter(getApplicationContext(), android.R.layout.simple_list_item_1, filteredList);

        lv.setAdapter(adapter);
        btnIncarca.setOnClickListener(v ->
        {
            List<Carte> t = database.getCartiDAO().getInStockBooks();
            filteredList.addAll(t);
            adapter.notifyDataSetChanged();
        });


        lv.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                Carte selectat = filteredList.get(position);

                database.getCartiDAO().delete(selectat);
                for (Carte c : lista)
                {
                    if (String.valueOf(c.getCod()) == selectat.getCod()) lista.remove(c);
                    break;
                }
                adapter.notifyDataSetChanged();
                return true;

            }
        });







        Button btnGest = findViewById(R.id.caloinescu_tudor_btn4);
        btnGest.setOnClickListener( v ->
        {
//            Intent it = new Intent(MainActivity.this, GestionareActivity.class);
//            startActivity(it);

            for (Carte c : filteredList)
            {
                c.setStoc(c.getStoc() * 2);
                database.getCartiDAO().update(c);
//                btnIncarca.performClick();
            }
        });




    }
}