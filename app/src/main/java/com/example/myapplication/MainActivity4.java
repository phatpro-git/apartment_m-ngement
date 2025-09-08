package com.example.myapplication;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.datauser.Add_Activity;
import com.example.myapplication.datauser.Mydata;
import com.example.myapplication.datauser.recleview;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity4 extends AppCompatActivity {
    RecyclerView list;
    FloatingActionButton add;
    Button giaDN, tinh;
    EditText edtdien, edtnuoc;
    Mydata mydb;
    LinearLayout viewDN;
    ArrayList<String> ten, sp, tongTien;
    recleview recleview;
    ImageView empty;
    TextView no_data;
    EditText textSearch;
    ImageButton search1, search2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        setContentView(R.layout.activity_main4);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ax();
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity4.this, Add_Activity.class);
                startActivity(i);
            }
        });
        mydb = new Mydata(MainActivity4.this);
        ten = new ArrayList<>();
        sp = new ArrayList<>();
        tongTien = new ArrayList<>();

        showAlldb();
        recleview = new recleview(MainActivity4.this, ten, sp, tongTien);
        list.setLayoutManager(new LinearLayoutManager(MainActivity4.this));
        list.setAdapter(recleview);
        giaDN.setOnClickListener(v -> {
            if (viewDN.getVisibility() == View.GONE) {
                viewDN.setVisibility(View.VISIBLE);// hiện form
                showDataDN();
            } else {
                viewDN.setVisibility(View.GONE);    // ẩn lại nếu đã hiện
            }
        });
        tinh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String giaD = edtdien.getText().toString().trim();
                String giaN = edtnuoc.getText().toString().trim();
                mydb.upDateDN(giaD,giaN);
                viewDN.setVisibility(View.GONE);
            }
        });
        search1.setOnClickListener(v ->{
            if(textSearch.getVisibility()==View.GONE){
                textSearch.setVisibility(View.VISIBLE);
                search2.setVisibility(View.VISIBLE);
            }else{
                textSearch.setVisibility(View.GONE);
                search2.setVisibility(View.GONE);
            }
        });
        search2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String timKiem = textSearch.getText().toString().trim();
                if(timKiem.isEmpty()){
                    textSearch.setVisibility(View.GONE);
                    search2.setVisibility(View.GONE);
                }else{
                    Intent i = new Intent(MainActivity4.this, upDate.class);
                    i.putExtra("sp", timKiem);
                    textSearch.setVisibility(View.GONE);
                    search2.setVisibility(View.GONE);
                    startActivity(i);
                }
            }
        });
    }
    public void ax(){
        list = findViewById(R.id.recyclerview);
        add = findViewById(R.id.btn_add);
        giaDN = findViewById(R.id.btngdn);
        viewDN = findViewById(R.id.formLayout);
        tinh = findViewById(R.id.btnLuu);
        edtdien = findViewById(R.id.edtdien);
        edtnuoc = findViewById(R.id.edtnuoc);
        empty = findViewById(R.id.empty);
        no_data = findViewById(R.id.no_data);
        textSearch = findViewById(R.id.textSearch);
        search1 = findViewById(R.id.search);
        search2 = findViewById(R.id.search2);
    }
    void showAlldb(){
        Cursor cursor = mydb.readAllData();
        if(cursor.getCount()==0){
            empty.setVisibility(View.VISIBLE);
            no_data.setVisibility(View.VISIBLE);
        }else{
            while(cursor.moveToNext()){
                sp.add(cursor.getString(0));
                ten.add(cursor.getString(2));
                //sdt.add(cursor.getString(1));
                //ngay.add(cursor.getString(3));
                //dien.add(cursor.getString(4));
                //nuoc.add(cursor.getString(5));
                //gia.add(cursor.getString(6));
                tongTien.add(cursor.getString(7));
            }
        }
    }
    void showDataDN(){
        Cursor cursor = mydb.readDN();
        if(cursor.moveToFirst()==false) {
            edtdien.setText("3000");
            edtnuoc.setText("10000");
            mydb.insertDN("3000","10000");
        }else{
            edtdien.setText(cursor.getString(1));
            edtnuoc.setText(cursor.getString(2));
        }
    }
}