package com.pmm.puzlebotones;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    private TextView txtMessage;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Bundle extras = getIntent().getExtras();
        int valor = extras.getInt("ValorCont");

//        Toast.makeText(this, "Veces que se han pulsado los botones: "+valor, Toast.LENGTH_LONG).show();

        txtMessage = (TextView) findViewById(R.id.txtMessage);
        txtMessage.setText("Has pulsado: "+String.valueOf(valor)+" veces");

    }

    public void iniciarActivity(View view){

        Intent intentActivity = new Intent(this, MainActivity.class);
        startActivity(intentActivity);

    }
}