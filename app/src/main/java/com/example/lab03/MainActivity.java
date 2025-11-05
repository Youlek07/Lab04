package com.example.lab03;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private Context context;
    private int duration = Toast.LENGTH_SHORT;

    private Button btnExit;
    private EditText txtColorSelected;
    private TextView txtSpyBox;
    private ConstraintLayout myScreen;
    private String PREFNAME = "myPrefFile1";



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        txtColorSelected = (EditText)findViewById(R.id.editText1);
        btnExit = (Button) findViewById(R.id.button1);
        txtSpyBox = (TextView)findViewById(R.id.textView1);
        myScreen = (ConstraintLayout) findViewById(R.id.main);

        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        txtColorSelected.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count,
                                          int after) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                String chosenColor = s.toString().toLowerCase(Locale.US);
                txtSpyBox.setText(chosenColor);
                setBackgroundColor(chosenColor, myScreen);

            }
        });

        context = getApplicationContext();
        Toast.makeText(context, "onCreate", duration).show();

    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Toast.makeText(context, "onDestroy", duration).show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        String chosenColor = txtSpyBox.getText().toString();

        Toast.makeText(context, "onPause", duration).show();

    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Toast.makeText(context, "onRestart", duration).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Toast.makeText(context, "onResume", duration).show();
    }

    @Override
    protected void onStart() {
        super.onStart();

        Toast.makeText(context, "onStart", duration).show();
    }


    @Override
    protected void onStop() {
        super.onStop();
        Toast.makeText(context, "onStop", duration).show();
    }

    private void setBackgroundColor(String chosenColor, ConstraintLayout myScreen) {

        if (chosenColor.contains("red"))
            myScreen.setBackgroundColor(Color.RED);
        if (chosenColor.contains("green"))
            myScreen.setBackgroundColor(Color.GREEN);
        if (chosenColor.contains("blue"))
            myScreen.setBackgroundColor(Color.BLUE);
        if (chosenColor.contains("white"))
            myScreen.setBackgroundColor(Color.WHITE);
    }

    private void saveStateData(String chosenColor) {
        SharedPreferences myPrefContainer =
                getSharedPreferences(PREFNAME, AppCompatActivity.MODE_PRIVATE);
        SharedPreferences.Editor myPrefEditor = myPrefContainer.edit();
        String key = "chosenBackgroundColor";
        String value = txtSpyBox.getText().toString();
        myPrefEditor.putString(key, value);
        myPrefEditor.commit();
    }


    private void updateMeUsingSavedStateData() {
        SharedPreferences myPrefContainer =
                getSharedPreferences(PREFNAME, AppCompatActivity.MODE_PRIVATE);

        String key = "chosenBackgroundColor";
        String defaultValue = "white";

        if (( myPrefContainer != null ) &&
                myPrefContainer.contains(key)){
            String color = myPrefContainer.getString(key, defaultValue);
            setBackgroundColor(color, myScreen);
        }

    }
}