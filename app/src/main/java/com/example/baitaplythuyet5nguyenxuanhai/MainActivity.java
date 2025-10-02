package com.example.baitaplythuyet5nguyenxuanhai;

import android.os.Bundle;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.content.Intent;

import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView imageView;
    Button btnFadeInXml, btnFadeInCode,
            btnFadeOutXml, btnFadeOutCode,
            btnBlinkXml, btnBlinkCode,
            btnZoomInXml, btnZoomInCode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ánh xạ view
        imageView = findViewById(R.id.imageView);
        btnFadeInXml = findViewById(R.id.btnFadeInXml);
        btnFadeInCode = findViewById(R.id.btnFadeInCode);
        btnFadeOutXml = findViewById(R.id.btnFadeOutXml);
        btnFadeOutCode = findViewById(R.id.btnFadeOutCode);
        btnBlinkXml = findViewById(R.id.btnBlinkXml);
        btnBlinkCode = findViewById(R.id.btnBlinkCode);
        btnZoomInXml = findViewById(R.id.btnZoomInXml);
        btnZoomInCode = findViewById(R.id.btnZoomInCode);

        // Khi click vào logo -> mở SecondActivity với animation
        imageView.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(intent);
            // gọi hiệu ứng chuyển activity (phải -> trái)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });


        // gắn sự kiện cho button dùng XML
        handleClickAnimationXml(btnFadeInXml, R.anim.fade_in);
        handleClickAnimationXml(btnFadeOutXml, R.anim.fade_out);
        handleClickAnimationXml(btnBlinkXml, R.anim.blink);
        handleClickAnimationXml(btnZoomInXml, R.anim.zoom_in);

        // gắn sự kiện cho button dùng Code
        handleClickAnimationCode(btnFadeInCode, initFadeInAnimation());
        handleClickAnimationCode(btnFadeOutCode, initFadeOutAnimation());
        handleClickAnimationCode(btnBlinkCode, initBlinkAnimation());
        handleClickAnimationCode(btnZoomInCode, initZoomInAnimation());
    }

    // ===== Hàm xử lý click button XML =====
    private void handleClickAnimationXml(Button btn, final int animRes) {
        btn.setOnClickListener(v -> {
            Animation anim = AnimationUtils.loadAnimation(this, animRes);
            imageView.startAnimation(anim);
        });
    }

    // ===== Hàm xử lý click button CODE =====
    private void handleClickAnimationCode(Button btn, final Animation animation) {
        btn.setOnClickListener(v -> {
            imageView.startAnimation(animation);
        });
    }



    // ===== Các hàm khởi tạo animation =====
    private Animation initFadeInAnimation() {
        AlphaAnimation anim = new AlphaAnimation(0.0f, 1.0f);
        anim.setDuration(2000);
        return anim;
    }

    private Animation initFadeOutAnimation() {
        AlphaAnimation anim = new AlphaAnimation(1.0f, 0.0f);
        anim.setDuration(2000);
        return anim;
    }

    private Animation initBlinkAnimation() {
        AlphaAnimation anim = new AlphaAnimation(0.0f, 1.0f);
        anim.setDuration(300);
        anim.setRepeatMode(Animation.REVERSE);
        anim.setRepeatCount(5);
        return anim;
    }

    private Animation initZoomInAnimation() {
        ScaleAnimation anim = new ScaleAnimation(
                0.5f, 1.0f,
                0.5f, 1.0f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
        );
        anim.setDuration(1000);
        return anim;
    }
}
