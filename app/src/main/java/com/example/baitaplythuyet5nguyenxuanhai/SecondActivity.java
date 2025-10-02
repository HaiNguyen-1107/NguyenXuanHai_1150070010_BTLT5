package com.example.baitaplythuyet5nguyenxuanhai;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish()); // quay về MainActivity
    }

    @Override
    public void finish() {
        super.finish();
        // animation khi quay lại (trái <- phải)
        overridePendingTransition(R.anim.slide_out_left, R.anim.slide_in_right);
    }
}
