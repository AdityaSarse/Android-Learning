package com.example.firstapplication;

import android.content.Context;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {
//    ImageView imglogo;
//    TextView text;
//    Button btn1,btn2;
//    EditText edt;
//
//    LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

//        imglogo = findViewById(R.id.imagelogo);
//        text = findViewById(R.id.showText);
//        btn1 = findViewById(R.id.btn);
//        btn2 =findViewById(R.id.btn2);
//        edt  = findViewById(R.id.edittxt);
//
//        layout=findViewById(R.id.main);
//
//        // change text on click me
//        btn1.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                text.setText("welocme student");
//            }
//        });

        //write user name

//        btn2.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//               String n= edt.getText().toString();
//
//               text.setText("Welcome "+ " "+ n);
//
//            }
//        });

//        imglogo.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Toast toast ;
//                toast= Toast.makeText(MainActivity.this, "Welcome in supply sight", Toast.LENGTH_SHORT);
//                Toast toast1 = toast;
//                toast1.setGravity(Gravity.TOP | Gravity.LEFT,30,50);
//                toast1.show();
//            }
//        });

//        imglogo.setOnClickListener(new View.OnClickListener() {
//
//            @Override
//            public void onClick(View v) {
//
//                Snackbar s = Snackbar.make(layout,"HIIIIIIIIIII",Snackbar.LENGTH_INDEFINITE);
//                s.show();
//            }
//        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}