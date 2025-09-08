package com.example.myapplication.datauser;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class Mydata extends SQLiteOpenHelper {
    private Context context;
    private static final int VERSION = 1;
    private static final String databaseName = "QLNT.db";
    private static final String tb_khachthue = "KHACHTHUE";
    private static final String tb_DienNuoc_id = "id";
    private static final String tb_khachthue_sdt = "sdt";
    private static final String tb_khachthue_hoten = "hoten";
    private static final String tb_khachthue_sophong = "phong";
    private static final String tb_khachthue_ngayden = "ngayden";
    private static final String tb_khachthue_dien = "dien";
    private static final String tb_khachthue_nuoc = "nuoc";
    private static final String tb_khachthue_gia = "gia";
    private static final String tb_khachthue_Tong = "tongtien";
    private static final String tb_DienNuoc = "GIADIENNUOC1";
    private static final String tb_DienNuoc_Dien = "dien";
    private static final String tb_DienNuoc_Nuoc = "nuoc";

    public Mydata(@Nullable Context context) {
        super(context, databaseName, null, VERSION);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE " + tb_khachthue + " ( " +
                tb_khachthue_sophong+" TEXT PRIMARY KEY, "+
                tb_khachthue_sdt+" TEXT, " +
                tb_khachthue_hoten+" TEXT, " +
                tb_khachthue_ngayden+" TEXT, " +
                tb_khachthue_dien+" INTEGER, " +
                tb_khachthue_nuoc+" INTEGER, " +
                tb_khachthue_gia+ " INTEGER, " +
                tb_khachthue_Tong+ " TEXT )";
        db.execSQL(query);
        String query2 = "CREATE TABLE " + tb_DienNuoc + " ( " +tb_DienNuoc_id+" INTEGER PRIMARY KEY AUTOINCREMENT, "+ tb_DienNuoc_Dien + " TEXT, "+tb_DienNuoc_Nuoc+" TEXT )";
        db.execSQL(query2);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + tb_khachthue);
        db.execSQL("DROP TABLE IF EXISTS " + tb_DienNuoc);
        onCreate(db);
    }
    void addDatabase(String ht, String sdt, String sp, String ngay, int dien, int nuoc, int gia){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        String tong = "1";
        cv.put(tb_khachthue_hoten, ht);
        cv.put(tb_khachthue_sdt, sdt);
        try{
            cv.put(tb_khachthue_sophong, sp);
        }catch (SQLiteConstraintException e){
            Toast.makeText(context, "Phòng này đã tồn tại!", Toast.LENGTH_SHORT).show();
        }
        cv.put(tb_khachthue_ngayden, ngay);
        cv.put(tb_khachthue_dien, dien);
        cv.put(tb_khachthue_nuoc, nuoc);
        cv.put(tb_khachthue_gia, gia);
        cv.put(tb_khachthue_Tong, tong);
        long result = db.insert(tb_khachthue, null, cv);
        if(result == -1){
            Toast.makeText(context, "Nhập thất bại!", Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(context, "Nhập thành công!", Toast.LENGTH_SHORT).show();
        }
    }
    public void Updatedb(String ht, String phong, String sdt, String sp, String ngay, int dien, int nuoc, int gia){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(tb_khachthue_hoten, ht);
        cv.put(tb_khachthue_sdt, sdt);
        cv.put(tb_khachthue_sophong, sp);
        cv.put(tb_khachthue_ngayden, ngay);
        cv.put(tb_khachthue_dien, dien);
        cv.put(tb_khachthue_nuoc, nuoc);
        cv.put(tb_khachthue_gia, gia);
        long result = db.update(tb_khachthue,cv,tb_khachthue_sophong+" = ?", new String[]{phong});
        if(result == -1){
            Toast.makeText(context, "Cập nhật thất bại!", Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(context, "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
        }
    }
    public void insertDN(String dien, String nuoc){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(tb_DienNuoc_Dien, dien);
        cv.put(tb_DienNuoc_Nuoc, nuoc);
        long result = db.insert(tb_DienNuoc,null,cv);
        if(result == -1 ){
            Toast.makeText(context, "Nhập thất bại!", Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(context, "Nhập thành công!", Toast.LENGTH_SHORT).show();
        }
    }
    public void upDateDN(String dien, String nuoc){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(tb_DienNuoc_Dien, dien);
        cv.put(tb_DienNuoc_Nuoc, nuoc);
        long result = db.update(tb_DienNuoc,cv, tb_DienNuoc_id+" = ?",new String[]{String.valueOf("1")});
        if(result == -1 ){
            Toast.makeText(context, "Cập nhật thất bại!", Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(context, "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
        }
    }
    public Cursor readDN(){
        String query = "SELECT * FROM "+tb_DienNuoc;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        if(db != null){
            cursor = db.rawQuery(query, null);
        }
        return cursor;
    }
    public Cursor readAllData(){
        String query = "SELECT * FROM "+tb_khachthue;
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = null;
        if(db != null){
            cursor = db.rawQuery(query, null);
        }
        return cursor;
    }
    public Cursor readUpDateData(String phong){
        String query = "SELECT * FROM "+tb_khachthue+" WHERE "+tb_khachthue_sophong+" =?";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        if(db != null){
            cursor = db.rawQuery(query, new String[]{phong});
        }
        return cursor;
    }
    public void deleteData(String phong){
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(tb_khachthue,tb_khachthue_sophong+" = ?",new String[]{phong});
        if(result == -1 || result == 0){
            Toast.makeText(context, "Xóa thất bại!", Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(context, "Xóa thành công!", Toast.LENGTH_SHORT).show();
        }
    }
    public void UpdateTong(String phong, String tong){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(tb_khachthue_Tong, tong);
        long result = db.update(tb_khachthue,cv, tb_khachthue_sophong+" = ?",new String[]{phong});
        if(result == -1 ){
            Toast.makeText(context, "Cập nhật thất bại!", Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(context, "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
        }
    }
    public void UpdateDN(String phong, int dien, int nuoc){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(tb_khachthue_dien,dien);
        cv.put(tb_khachthue_nuoc,nuoc);
        long result = db.update(tb_khachthue,cv,tb_khachthue_sophong+" = ?", new String[]{phong});
        if(result == -1){
            Toast.makeText(context, "Cập nhật thất bại!", Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(context, "Tính tiền thành công!", Toast.LENGTH_SHORT).show();
        }
    }
}
