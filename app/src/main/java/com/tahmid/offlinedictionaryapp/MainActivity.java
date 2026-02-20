package com.tahmid.offlinedictionaryapp;

import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {
    ListView listView;
    DatabaseHelper dbHelper;
    ArrayList<HashMap<String, String>> arrayList;
    HashMap<String, String> hashMap;
    MyAdapter myAdapter; // Declare MyAdapter as a member variable

    EditText edSearch;

    //ImageView imgFav;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        listView = findViewById(R.id.listView);
        edSearch = findViewById(R.id.edSearch);
        //imgFav = findViewById(R.id.imgFav);
        dbHelper = new DatabaseHelper(this);
        arrayList = new ArrayList<>();

        myAdapter = new MyAdapter(); // Initialize the adapter once
        listView.setAdapter(myAdapter); // Set the adapter to the ListView

        loaddata(dbHelper.getalldata());
        //loaddata(dbHelper.getsearchdata(""));


        edSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {

            }

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                String key =edSearch.getText().toString();
                loaddata(dbHelper.getsearchdata(key));

            }
        });

    }
    public void loaddata(Cursor cursor){
        arrayList.clear(); // Clear existing data
        //Cursor cursor = dbHelper.getAllData();
        if(cursor != null && cursor.getCount() > 0){
            while(cursor.moveToNext()){
                int id = cursor.getInt(0);
                String word = cursor.getString(1);
                String meaning = cursor.getString(2);
                String partsOfSpeech = cursor.getString(3);
                String example = cursor.getString(4);

                hashMap = new HashMap<>();
                hashMap.put("id",String.valueOf(id));
                hashMap.put("word",word);
                hashMap.put("meaning",meaning);
                hashMap.put("partsOfSpeech",partsOfSpeech);
                hashMap.put("example",example);
                arrayList.add(hashMap);
            }
        }
        myAdapter.notifyDataSetChanged(); // Notify the adapter that the data has changed
        if (cursor != null) {
            cursor.close(); // Close the cursor after use
        }
    }

    public class MyAdapter extends BaseAdapter{
        @Override
        public int getCount() {
            return arrayList.size();
        }

        @Override
        public Object getItem(int i) {
            return null;
        }

        @Override
        public long getItemId(int i) {
            return 0;
        }

        @Override
        public View getView(int i, View view, ViewGroup viewGroup) {
            LayoutInflater inflater = getLayoutInflater();
            View myView = inflater.inflate(R.layout.item,null);
            TextView tvword = myView.findViewById(R.id.tvword);
            TextView tvMeaning = myView.findViewById(R.id.tvMeaning);
            TextView tvExample = myView.findViewById(R.id.tvExample);
            hashMap = arrayList.get(i);

            String word = hashMap.get("word");
            String meaning = hashMap.get("meaning");
            String partsOfSpeech = hashMap.get("partsOfSpeech");
            String example = hashMap.get("example");
            tvword.setText(word +" ("+partsOfSpeech+")");
            tvMeaning.setText(meaning);
            tvExample.setText(example);
            return myView;
        }


    }

}