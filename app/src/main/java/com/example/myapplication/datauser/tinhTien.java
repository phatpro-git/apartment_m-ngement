package com.example.myapplication.datauser;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.MainActivity4;
import com.example.myapplication.R;
import com.example.myapplication.upDate;

public class tinhTien extends AppCompatActivity {
    TextView ncu, ngia, ntong, dcu, dgia, dtong, tienp, tong, tvphong;
    EditText dmoi,nmoi;
    Button tinh;
    ImageButton back;
    String phong;
    Mydata mydb = new Mydata(tinhTien.this);
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tinh_tien);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ax();
        Intent i = this.getIntent();
        phong = i.getStringExtra("sp");
        tvphong.setText("Tính tiền phòng " + phong);
        showDb();
        showDataDN();
        dmoi.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String edtDien = s.toString().trim();
                String tvDienC = dcu.getText().toString().trim();
                String tvGiaD = dgia.getText().toString().trim();
                if(!edtDien.isEmpty()){
                    try {
                        int soDienM = Integer.parseInt(edtDien);
                        int soDienC = Integer.parseInt(tvDienC);
                        long giaDien = Long.parseLong(tvGiaD);
                        if(soDienM >= soDienC){
                            long tongTienD = (soDienM-soDienC)*giaDien;
                            dtong.setText(""+tongTienD);
                        }else{
                            Toast.makeText(tinhTien.this, "Nhập sai số điện!", Toast.LENGTH_SHORT).show();
                        }
                    } catch (NumberFormatException e) {
                        Toast.makeText(tinhTien.this, "Sai định dạng!", Toast.LENGTH_SHORT).show();
                    }
                }else{
                    dtong.setText("");
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
        nmoi.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                String edtNuoc = s.toString().trim();
                String tvNuocC = ncu.getText().toString().trim();
                String tvGiaN = ngia.getText().toString().trim();
                if(!edtNuoc.isEmpty()){
                    try {
                        int soNuocM = Integer.parseInt(edtNuoc);
                        int soNuocC = Integer.parseInt(tvNuocC);
                        long giaNuoc = Long.parseLong(tvGiaN);
                        if(soNuocM >= soNuocC){
                            long tongTienN = (soNuocM-soNuocC)*giaNuoc;
                            ntong.setText(""+tongTienN);
                        }else{
                            Toast.makeText(tinhTien.this, "Nhập sai số nước!", Toast.LENGTH_SHORT).show();
                        }
                    } catch (NumberFormatException e) {
                        Toast.makeText(tinhTien.this, "Sai định dạng!", Toast.LENGTH_SHORT).show();
                    }
                }else{
                    ntong.setText("");
                }
            }
        });
        tinh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tvTongNuoc = ntong.getText().toString().trim();
                String tvTongDien = dtong.getText().toString().trim();
                String tvTienPhong = tienp.getText().toString().trim();
                String tvNuocC = ncu.getText().toString().trim();
                String edtNuoc = nmoi.getText().toString().trim();
                String tvDienC = dcu.getText().toString().trim();
                String edtDien = dmoi.getText().toString().trim();
                int soDienM = Integer.parseInt(edtDien);
                int soDienC = Integer.parseInt(tvDienC);
                int soNuocM = Integer.parseInt(edtNuoc);
                int soNuocC = Integer.parseInt(tvNuocC);
                if( !tvTongDien.isEmpty() && !tvTongNuoc.isEmpty() && soNuocM >= soNuocC && soDienM >= soDienC){
                    long gianuoc = Long.parseLong(tvTongNuoc);
                    long giadien = Long.parseLong(tvTongDien);
                    long giaphong = Long.parseLong(tvTienPhong);
                    long tongTien = gianuoc+giadien+giaphong;
                    tong.setText(""+tongTien);
                    mydb.UpdateDN(phong, soDienM, soNuocM);
                }else{
                    tong.setText("");
                    Toast.makeText(tinhTien.this, "Kiểm tra lại thông tin!", Toast.LENGTH_SHORT).show();
                }
            }
        });
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tongTien = tong.getText().toString().trim();
                Intent i2 = new Intent(tinhTien.this, MainActivity4.class);
                if(!tongTien.isEmpty()){
                    mydb.UpdateTong(phong, tongTien);
                }
                startActivity(i2);
            }
        });
    }
    public  void ax(){
        ncu = findViewById(R.id.sonuoccu);
        nmoi = findViewById(R.id.sonuocmoi);
        ngia = findViewById(R.id.gianuoc);
        ntong = findViewById(R.id.Tongnuoc);
        dcu = findViewById(R.id.sodiencu);
        dmoi = findViewById(R.id.sodienmoi);
        dgia = findViewById(R.id.giadien);
        dtong = findViewById(R.id.Tongdien);
        tienp = findViewById(R.id.tienphong);
        tong = findViewById(R.id.tongtien);
        tinh = findViewById(R.id.Tinh);
        back = findViewById(R.id.quayLai);
        tvphong = findViewById(R.id.tvphong);
    }
    void showDb(){
        Cursor cursor = mydb.readUpDateData(phong);
        if(cursor.getCount()==0){
            Toast.makeText(this, "Không có dữ liệu!", Toast.LENGTH_SHORT).show();
        }else{
            while(cursor.moveToNext()){
                //sophong.setText(cursor.getString(0));
                //sdt.setText(cursor.getString(1));
                //ten.setText(cursor.getString(2));
                //ngayden.setText(cursor.getString(3));
                dcu.setText(cursor.getString(4));
                ncu.setText(cursor.getString(5));
                tienp.setText(cursor.getString(6));
            }
        }
    }
    void showDataDN(){
        Cursor cursor = mydb.readDN();
        if(cursor.moveToFirst()==false) {
            Toast.makeText(this, "Chưa có giá điện nước!", Toast.LENGTH_SHORT).show();
        }else{
            dgia.setText(cursor.getString(1));
            ngia.setText(cursor.getString(2));
        }
    }
}