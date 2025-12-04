package com.example.profile.activity;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import com.example.profile.R;

public class ProfileActivity extends AppCompatActivity {

    ImageView imgProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        imgProfile = findViewById(R.id.imgProfile);

        // Tải ảnh pro_trung.jpg bằng Glide.
        Glide.with(this)
                .load(R.drawable.pro_trung)
                .into(imgProfile);
    }
}
