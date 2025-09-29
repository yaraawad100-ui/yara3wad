package com.example.testapp;
import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText etName;
    private EditText etLastName;
    private TextView tvWelcome;
    private Button btn1;
    private View sekFont ;
    private RadioButton radioLeft;
    private RadioButton radioRight;
    private ImageView img1;
    private ImageView img2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etName=findViewById(R.id.editTextText);
        etLastName=findViewById(R.id.editTextText2);
        tvWelcome=findViewById(R.id.textView);
        btn1=findViewById(R.id.button);
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newlabel="Welcome ";
                String lastName = etLastName.getText().toString();
                String name = etName.getText().toString();
                if(!(name.isEmpty()) && !(lastName.isEmpty())){
                newlabel+=etName.getText().toString();
                newlabel+=" "+etLastName.getText().toString();
                tvWelcome.setText(newlabel);}
                else {
                    Toast.makeText(MainActivity.this, "please fill in all fields", Toast.LENGTH_SHORT).show();
                }
            }
        });
        radioLeft = findViewById(R.id.left);
        radioLeft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img1.setImageResource(R.drawable.images2);
            }
        });
        radioRight=findViewById(R.id.right);
        radioRight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img1.setImageResource(R.drawable.images
                );
            }
        });
        img1=findViewById(R.id.imageView);

    }
}
