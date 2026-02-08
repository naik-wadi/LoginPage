package com.example.login;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.View;
import android.widget.Button;
import android.content.Intent;
import android.widget.TextView;




public class MainActivity extends AppCompatActivity {
EditText user,pass;
Button btl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        user=findViewById(R.id.etUser);
        pass=findViewById(R.id.etPass);
        btl=findViewById(R.id.btLogin);
        btl.setOnClickListener( new View.OnClickListener(){
           @Override
            public void onClick(View v){
                String use=user.getText().toString();
                String pas=pass.getText().toString();
                if(use.equals("admin") && pas.equals("1234")){
                    Toast.makeText(MainActivity.this,"Login Successfully", Toast.LENGTH_SHORT).show();
//                    user.setVisibility(View.GONE);
//                    pass.setVisibility(View.GONE);
//                    btl.setVisibility(View.GONE);
//                    TextView tv=findViewById(R.id.tvm);
//                    tv.setVisibility(View.VISIBLE);
//                    tv.setText("welcome to the App");
                    Intent i=new Intent(MainActivity.this,SecondActivity.class);
                    startActivity(i);

                }
                else{
                    Toast.makeText(MainActivity.this,"Invalid Credentails",Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}