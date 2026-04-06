package com.ptithcm.interexternalstograte;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.button:
                writeIs("my_file.txt", "Hello, this is a test file.");
                break;
            case R.id.button1:
                String readDataIds = readIds("my_file.txt");
                Toast.makeText(this, "Nội dung file: " + readDataIds, Toast.LENGTH_SHORT).show();
                break;
            case R.id.button2:
                String readDataFC = readFC("my_cache.cache");
                Toast.makeText(this, "Data cache: " + readDataFC, Toast.LENGTH_SHORT).show();
                break;
            case R.id.button3:
                writeFC("my_cache.cache", "This is some cache data.");
                break;
            case R.id.button4:
                writeES("mysdcard.txt", "This is some data for external storage.");
                break;
            case R.id.button5:
                String readDataEX = readES("mysdcard.txt");
                Toast.makeText(this, "Data external storage: " + readDataEX, Toast.LENGTH_SHORT).show();
                break;
        }
    }

    private String readES(String file) {
        String sdcard = getExternalFilesDir("") + "/" + file;

        try {
            Scanner scanner = new Scanner(new File(sdcard));
            String data = "";
            while (scanner.hasNext()) {
                data += scanner.nextLine() + "\n";
            }
            scanner.close();
            return data;
        } catch (Exception e) {
            Toast.makeText(this, "Lỗi đọc external storage: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
            return null;
        }
    }

    private void writeES(String filename, String data) {
        String sdcard = getExternalFilesDir("") + "/" + filename;
        try {
            OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(sdcard));
            writer.write(data);
            writer.close();
            Toast.makeText(this, "Dữ liệu đã đc ghi vào external storage", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Lỗi ghi external storage: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void writeFC(String file, String data) {
        File cacheDir = getCacheDir();
        try (FileOutputStream fout = new FileOutputStream(new File(cacheDir, file))) {
            fout.write(data.getBytes(StandardCharsets.UTF_8));
            Toast.makeText(this, "Dữ liệu đã đc ghi vào cache", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Lỗi ghi cache: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private String readFC(String filename) {
        File cacheDir = getCacheDir();
        byte[] buffer = new byte[1024];
        int length = 0;
        try (FileInputStream fin = new FileInputStream(new File(cacheDir, filename))) {
            length = fin.read(buffer);
            return new String(buffer, 0, length);
        } catch (Exception e) {
            Toast.makeText(this, "Lỗi đọc cache: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
            return null;
        }
    }

    private void writeIs(String file, String s) {
        try {
            FileOutputStream fout = openFileOutput(file, MODE_PRIVATE);
            fout.write(s.getBytes(StandardCharsets.UTF_8));
            fout.close();
            Toast.makeText(this, "Dữ liệu đã đc ghi", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Lỗi ghi file: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void writeIst(String file, String s) {
    }

    private String readIds(String file) {
        try (FileInputStream fin = openFileInput(file);) {

            byte[] buffer = new byte[1024];
            int length = fin.read(buffer);
            return new String(buffer, 0, length);
        } catch (Exception e) {
            Toast.makeText(this, "Lỗi đọc file: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
            return null;
        }

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        findViewById(R.id.button).setOnClickListener(this);
        findViewById(R.id.button1).setOnClickListener(this);
        findViewById(R.id.button2).setOnClickListener(this);
        findViewById(R.id.button3).setOnClickListener(this);
        findViewById(R.id.button4).setOnClickListener(this);
        findViewById(R.id.button5).setOnClickListener(this);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}