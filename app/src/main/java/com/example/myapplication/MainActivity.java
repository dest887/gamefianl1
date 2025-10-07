package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button btup,btdn,btlt,btrt, btst;
    private TextView soul;
    int count=5;
    private ImageView img,go;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btup=findViewById(R.id.up);
        btdn=findViewById(R.id.down);
        btlt=findViewById(R.id.left);
        btrt=findViewById(R.id.right);
        img=findViewById(R.id.imageView2);
        img.setX(380);
        img.setY(500);
        soul=findViewById(R.id.textView);
        soul.setText(count+"");
        go=findViewById(R.id.imageView3);
        btup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img.setY(img.getY()-20);
                img.setImageResource(R.drawable.mariogame);
                if(img.getY()<=260){
                    count--;
                    img.setImageResource(R.drawable.cryingchild);
                    soul.setText(count+"");

                }
                if(count<=0){
                    go.setImageResource(R.drawable.gameover);
                }
            }
        });
        btdn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img.setY(img.getY()+20);
                img.setImageResource(R.drawable.mariogame);
                if(img.getY()>=830){
                    count--;
                    img.setImageResource(R.drawable.cryingchild);
                    soul.setText(count+"");

                }
                if(count<=0){
                    go.setImageResource(R.drawable.gameover);
                }
            }
        });
        btlt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img.setX(img.getX()-20);
                img.setImageResource(R.drawable.mariogame);
                go.setImageResource(R.drawable.ic_launcher_foreground);
                if(img.getX()<=0){
                    count--;
                    img.setImageResource(R.drawable.cryingchild);
                    soul.setText(count+"");

                }
                if(count<=0){
                    go.setImageResource(R.drawable.gameover);
                }
            }
        });
        btrt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img.setX(img.getX()+20);
                img.setImageResource(R.drawable.mariogame);
                if(img.getX()>=860){
                    count--;
                    img.setImageResource(R.drawable.cryingchild);
                    soul.setText(count+"");

                }
                if(count<=0){
                    go.setImageResource(R.drawable.gameover);
                }
            }
        });
    }

    ;
}