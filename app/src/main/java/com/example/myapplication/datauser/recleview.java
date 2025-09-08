package com.example.myapplication.datauser;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.upDate;

import java.util.ArrayList;

public class recleview extends RecyclerView.Adapter<recleview.MyViewHolder> {
    private Context context;
    private ArrayList<String> ten, sp, tongTien;
    public recleview(Context context, ArrayList<String> ten, ArrayList<String> sp, ArrayList<String> tongTien){
        this.context = context;
        this.ten = ten;
        this.sp = sp;
        this.tongTien = tongTien;
    }
    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.activity_view, parent, false);
        return new MyViewHolder(view);
    }

    @SuppressLint("RecyclerView")
    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") int position) {
        holder.ten.setText(String.valueOf(ten.get(position)));
        holder.sophong.setText(String.valueOf(sp.get(position)));
        holder.tongTien.setText(String.valueOf(tongTien.get(position)));
        holder.mainUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(context, upDate.class);
                i.putExtra("sp",String.valueOf(sp.get(position)));
                context.startActivity(i);
            }
        });
    }

    @Override
    public int getItemCount() {
        return sp.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView sophong, ten, tongTien;
        LinearLayout mainUpdate;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            ten = itemView.findViewById(R.id.text_ten);
            sophong = itemView.findViewById(R.id.text_sp);
            mainUpdate = itemView.findViewById(R.id.mainUpdate);
            tongTien = itemView.findViewById(R.id.tvTongTien);
        }
    }
}
