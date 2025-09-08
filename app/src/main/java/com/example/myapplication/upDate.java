package com.example.myapplication;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.datauser.Add_Activity;
import com.example.myapplication.datauser.Mydata;
import com.example.myapplication.datauser.tinhTien;

import java.util.ArrayList;

public class upDate extends AppCompatActivity {
    EditText ten, sdt, sophong, ngayden, dien, nuoc, giaphong;
    Button Xoa, Sua, thoat, tinh;
    Mydata mydb;
    ArrayList<String> tenl, spl, sdtl, ngayl, dienl, nuocl, gial;
    String phong, phongSearch;
    int sod, son, giaph;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_up_date);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ax();
        mydb = new Mydata(upDate.this);
        Intent i = this.getIntent();
        phong = i.getStringExtra("sp");
        //phongSearch = i.getStringExtra("spSearch");
        showDb();
        thoat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(upDate.this, MainActivity4.class);
                startActivity(i);
            }
        });
        Sua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String Ten= ten.getText().toString().trim();
                String SDT = sdt.getText().toString().trim();
                String sp = sophong.getText().toString().trim();
                String nd = ngayden.getText().toString().trim();
                String sodien = dien.getText().toString().trim();
                String sonuoc = nuoc.getText().toString().trim();
                String giap = giaphong.getText().toString().trim();
                if(!Ten.isEmpty() || !SDT.isEmpty() ||!sp.isEmpty() ||!nd.isEmpty() ||!sodien.isEmpty() ||!sonuoc.isEmpty() ||!giap.isEmpty()){
                    try {
                        int Dien1 = Integer.parseInt(dien.getText().toString().trim());
                        int Nuoc1 = Integer.parseInt(nuoc.getText().toString().trim());
                        int giaPhong1 = Integer.parseInt(giaphong.getText().toString().trim());
                        mydb.Updatedb(Ten, phong, SDT, sp, String.valueOf(nd), Dien1, Nuoc1, giaPhong1);
                    } catch (NumberFormatException e) {
                        Toast.makeText(upDate.this, "Sai định dạng!", Toast.LENGTH_SHORT).show();
                    }
                }else{
                    Toast.makeText(upDate.this, "Vui lòng nhập đầy đủ!", Toast.LENGTH_SHORT).show();
                }
            }
        });
        Xoa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mydb.deleteData(phong);
            }
        });
        tinh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sp = sophong.getText().toString().trim();
                Intent i = new Intent(upDate.this, tinhTien.class);
                i.putExtra("sp",sp);
                startActivity(i);
            }
        });
    }
    public void ax(){
        ten = findViewById(R.id.username);
        sdt = findViewById(R.id.numberphone);
        sophong = findViewById(R.id.sophong);
        ngayden = findViewById(R.id.ngayden);
        dien = findViewById(R.id.dien);
        nuoc = findViewById(R.id.nuoc);
        giaphong = findViewById(R.id.gia);
        Xoa = findViewById(R.id.delete);
        Sua = findViewById(R.id.update);
        thoat = findViewById(R.id.thoat);
        tinh = findViewById(R.id.tinhTien);
    }
    void showDb(){
        Cursor cursor = mydb.readUpDateData(phong);
        if(cursor.getCount()==0){
            finish();
            Toast.makeText(this, "Không có dữ liệu!", Toast.LENGTH_SHORT).show();
        }else{
            while(cursor.moveToNext()){
                sophong.setText(cursor.getString(0));
                sdt.setText(cursor.getString(1));
                ten.setText(cursor.getString(2));
                ngayden.setText(cursor.getString(3));
                dien.setText(cursor.getString(4));
                nuoc.setText(cursor.getString(5));
                giaphong.setText(cursor.getString(6));
            }
        }
    }
}