package com.ptithcm.demogridviewnangcao;

import android.os.Bundle;
import android.widget.GridView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ptithcm.demogridviewnangcao.model.HinhAnh;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    GridView gridView;
    HinhAnhAdapter hinhAnhAdapter;
    ArrayList<HinhAnh> hinhAnhArrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        gridView = findViewById(R.id.gridview);
        hinhAnhArrayList = new ArrayList<HinhAnh>();
        hinhAnhArrayList.add(new HinhAnh(R.drawable.me1, "Hình 1"));
        hinhAnhArrayList.add(new HinhAnh(R.drawable.me2, "Hình 2"));
        hinhAnhArrayList.add(new HinhAnh(R.drawable.me3, "Hình 3"));
        hinhAnhArrayList.add(new HinhAnh(R.drawable.me4, "Hình 4"));
        hinhAnhArrayList.add(new HinhAnh(R.drawable.me5, "Hình 5"));
        hinhAnhArrayList.add(new HinhAnh(R.drawable.me6, "Hình 6"));
        hinhAnhArrayList.add(new HinhAnh(R.drawable.me7, "Hình 7"));
        hinhAnhArrayList.add(new HinhAnh(R.drawable.me8, "Hình 8"));
        hinhAnhArrayList.add(new HinhAnh(R.drawable.me9, "Hình 9"));
        hinhAnhAdapter = new HinhAnhAdapter(this, R.layout.dong_hinh_anh, hinhAnhArrayList);
        gridView.setAdapter(hinhAnhAdapter);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}