package com.example.myapplication.datauser;

import android.content.Intent;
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

import com.example.myapplication.MainActivity4;
import com.example.myapplication.R;

import java.util.Date;

public class Add_Activity extends AppCompatActivity {
    EditText ten, sdt, sophong, ngayden, dien, nuoc, giaphong;
    Button add, thoat;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ax();
        thoat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Add_Activity.this,MainActivity4.class);
                startActivity(i);
            }
        });
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Mydata mydb = new Mydata(Add_Activity.this);
                String Ten = ten.getText().toString().trim();
                String Sdt = sdt.getText().toString().trim();
                String Sophong = sophong.getText().toString().trim();
                String Ngayden = ngayden.getText().toString().trim();
                String Dien = dien.getText().toString().trim();
                String Nuoc = nuoc.getText().toString().trim();
                String giaPhong = giaphong.getText().toString().trim();
                if(!Ten.isEmpty() || !Sdt.isEmpty() ||!Sophong.isEmpty() ||!Ngayden.isEmpty() ||!Dien.isEmpty() ||!Nuoc.isEmpty() ||!giaPhong.isEmpty()){
                    try {
                        int Dien1 = Integer.parseInt(dien.getText().toString().trim());
                        int Nuoc1 = Integer.parseInt(nuoc.getText().toString().trim());
                        int giaPhong1 = Integer.parseInt(giaphong.getText().toString().trim());
                        mydb.addDatabase(ten.getText().toString().trim(),
                                sdt.getText().toString().trim(),
                                sophong.getText().toString().trim(),
                                ngayden.getText().toString().trim(),
                                Dien1, Nuoc1, giaPhong1);
                    } catch (NumberFormatException e) {
                        Toast.makeText(Add_Activity.this, "Sai định dạng!", Toast.LENGTH_SHORT).show();
                    }
                }else{
                    Toast.makeText(Add_Activity.this, "Vui lòng nhập đầy đủ!", Toast.LENGTH_SHORT).show();
                }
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
        add = findViewById(R.id.add);
        thoat = findViewById(R.id.thoat);
    }
}