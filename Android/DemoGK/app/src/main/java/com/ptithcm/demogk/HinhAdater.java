package com.ptithcm.demogk;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;


import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.List;

public class HinhAdater extends BaseAdapter {
    private Context context;
    private int layout;
    private List<Hinh> listHinh = new ArrayList<>();

    public HinhAdater(Context context, int layout, ArrayList<Hinh> listHinh) {
        this.context = context;
        this.layout = layout;
        this.listHinh = listHinh;
    }

    @Override
    public int getCount() {
        return listHinh.size();
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        convertView = inflater.inflate(layout, null);

        ImageView imageView = convertView.findViewById(R.id.imgHinhAnh);

        Hinh hinh = listHinh.get(position);
        imageView.setImageResource(hinh.getHinh());


        return convertView;
    }
}
