package com.ptithcm.demogk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class CityAdatter extends BaseAdapter {
    private Context context;
    private int layout;
    private List<City> cityList;
    CityAdatter (Context context, int layout, List<City> cityList) {
        this.context = context;
        this.layout = layout;
        this.cityList = cityList;
    }

    @Override
    public int getCount() {
        return cityList.size();
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @SuppressLint("ViewHolder")
    @Override
    public android.view.View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        convertView = inflater.inflate(layout, null);

        TextView txtCity = convertView.findViewById(R.id.txtTen);
        TextView txtLin = convertView.findViewById(R.id.txtlink);
        ImageView imageView = convertView.findViewById(R.id.imgCity);

        City city = cityList.get(position);
        txtCity.setText(city.getNameCity());
        txtLin.setText(city.getLinkWiki());
        imageView.setImageResource(city.getHinh());

        return convertView;
    }
}
