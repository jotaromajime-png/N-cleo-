package com.universal.core;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button button = findViewById(R.id.mainButton);
        button.setOnClickListener(v ->
            Toast.makeText(this, "N-cleo activo", Toast.LENGTH_SHORT).show()
        );
    }
}
