package com.example.bonus_seminar11;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Database;
import androidx.room.Room;

import org.json.JSONArray;
import org.json.JSONObject;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

public class MainActivity extends AppCompatActivity {


    public static UserDatabase database;
    List<CursValutar> lista = new ArrayList<>();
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


        database = Room.databaseBuilder(this,UserDatabase.class,
                "UserDatabase").allowMainThreadQueries().fallbackToDestructiveMigration().build();

//        Button btnCurs = findViewById(R.id.btnJSON1);
        Button btnUser = findViewById(R.id.btnJSON2);


        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());


        ListView lv = findViewById(R.id.listView);
        ArrayAdapter adapter = new ArrayAdapter(getApplicationContext(), android.R.layout.simple_list_item_1, lista);
//        lv.setAdapter(adapter);

//        btnCurs.setOnClickListener(v ->
//        {
//            executor.execute( () ->
//            {
//                try {
//
//                    String link = "https://www.cursbnr.ro/api/v1/rates?all=1";
//
//                    URL url = new URL(link);
//                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
//
//                    // Citire JSON
//
//                    BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
//                    StringBuilder builder = new StringBuilder();
//                    String linie;
//                    while ((linie = reader.readLine()) != null) {
//                        builder.append(linie);
//                    }
//                    reader.close();
//
//                    JSONObject obiectFull = new JSONObject(builder.toString());
//                    JSONObject rates = obiectFull.getJSONObject("rates");
//                    JSONArray vector = rates.names();
//
//                    for (int i = 0; i < vector.length(); i++)
//                    {
//                        String moneda = vector.getString(i);
//                        double valoare = rates.getDouble(moneda);
//                        CursValutar curs = new CursValutar(moneda, valoare);
//                        lista.add(curs);
//                    }
//                    conn.disconnect();
//
//                    handler.post(() -> {
//                        adapter.notifyDataSetChanged();
//                    });
//
//                }
//                catch(Exception e)
//                {
//                    e.printStackTrace();
//                }
//
//            });
//        });



        ListView lvUseri = findViewById(R.id.listViewUseri);
        List<User> listaUseri = new ArrayList<>();

        EditText et = findViewById(R.id.useriET);



        btnUser.setOnClickListener(v ->
        {

            listaUseri.clear();
            executor.execute( () ->
            {

                // PARSARE JSON
//                try
//                {
//                    BufferedReader reader = new BufferedReader(new InputStreamReader(getAssets().open("users.json")));
//                    StringBuilder builder = new StringBuilder();
//                    String linie;
//                    while ((linie = reader.readLine()) != null)
//                        builder.append(linie);
//
//                    reader.close();
//
//                    JSONArray array = new JSONArray(builder.toString());
//                    for (int i = 0; i < array.length(); i++)
//                    {
//
//                        JSONObject userObject = array.getJSONObject(i);
//                        String usernm = userObject.getString("username");
//                        String mail = userObject.getString("email");
//                        JSONObject addressObj = userObject.getJSONObject("address");
//                        String city = addressObj.getString("city");
//                        double longi = addressObj.getJSONObject("geo").getDouble("lng");
////                        int id = userObject.getInt("id");
//                        User user = new User(usernm, mail,city,longi);
//
//
//
//                        listaUseri.add(user);
//                    }
//
//
//                    handler.post( () ->
//                    {
//                        Toast.makeText(MainActivity.this, String.valueOf(listaUseri.size()), Toast.LENGTH_SHORT).show();
//                    });
//                }
//                catch (Exception e )
//                {
//                    e.printStackTrace();
//                }

                // PARSARE XML
                try
                {
                      BufferedReader reader = new BufferedReader(
                            new InputStreamReader(
                                    getAssets().open("users.xml")));

                    DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
                    DocumentBuilder builder = factory.newDocumentBuilder();
                    Document document = builder.parse(new InputSource(reader));

                    NodeList array = document.getElementsByTagName("user");

                    for (int i = 0; i < array.getLength(); i++)
                    {
                        Element obiect = (Element) array.item(i);
                        String username = obiect.getElementsByTagName("username").item(0).getTextContent();
                        String mail = obiect.getElementsByTagName("email").item(0).getTextContent();
                        String city = obiect.getElementsByTagName("city").item(0).getTextContent();
                        Double longi = Double.parseDouble(obiect.getElementsByTagName("lng").item(0).getTextContent());

                        User usr = new User(username,mail,city,longi);
                        listaUseri.add(usr);
                    }

                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }

            });

        });





        Button btnSalveaza = findViewById(R.id.caloinescu_tudor_btn_salveazadate);
        btnSalveaza.setOnClickListener(v ->
        {
            for (int i = 0; i < listaUseri.size(); i++)
            {
                User userCurent = listaUseri.get(i);
                database.getUserDAO().insertUser(userCurent);
            }

            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Salvare date")
                    .setMessage("Numar elemente salvate: " + listaUseri.size())
                    .setPositiveButton("OK", null)
                    .show();

        });

        Button btnIncarcaDate = findViewById(R.id.caloinescu_tudor_btn_incarcadate);

        List<User> listaUseriFiltrat = new ArrayList<>();
        ArrayAdapter adapterUseri = new ArrayAdapter(getApplicationContext(), android.R.layout.simple_list_item_1, listaUseriFiltrat);
        lvUseri.setAdapter(adapterUseri);
        btnIncarcaDate.setOnClickListener(v ->
        {
            listaUseriFiltrat.clear();
            int lngMin = Integer.parseInt(et.getText().toString());

            List<User> tempList = database.getUserDAO().getAllUsers();
            for (int i = 0; i < tempList.size(); i++)
            {
                User userCurrent = tempList.get(i);
                if (userCurrent.getLongitudine() >= lngMin) listaUseriFiltrat.add(userCurrent);
            }

            adapterUseri.notifyDataSetChanged();
        });


        lvUseri.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                User userSelectat = listaUseriFiltrat.get(position);
                database.getUserDAO().delete(userSelectat);

                listaUseriFiltrat.remove(position);
                adapterUseri.notifyDataSetChanged();
                return true;
            }
        });

        lvUseri.setOnItemClickListener((parent, view, position, id) ->
        {

        });

        Button btnUpdateUseri = findViewById(R.id.caloinescu_tudor_btnUpdate);
        btnUpdateUseri.setOnClickListener( v ->
        {
            List<User> allUsers = database.getUserDAO().getAllUsers();
            for (int i = 0 ; i < allUsers.size(); i++)
            {
                User userCurrent = allUsers.get(i);
                userCurrent.setCity("Targoviste");
                database.getUserDAO().update(userCurrent);
            }
            adapterUseri.notifyDataSetChanged();
        });

    }
}