package com.unir.atividadeavaliativalara;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button buttonReview;
    private EditText editText;
    private RatingBar ratingBar;
    private TextView textView, textView2;
    private Spinner spinner;


    @SuppressLint("MissingInflatedId")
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

        buttonReview = findViewById(R.id.buttonReview);
        editText = findViewById(R.id.editTextTextMultiLine);
        ratingBar = findViewById(R.id.ratingBar);
        textView = findViewById(R.id.textView);
        textView2 = findViewById(R.id.textView2);
        spinner = findViewById(R.id.spinner);

        buttonReview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String msg = "Review enviada: ";
                if(!editText.getText().toString().isEmpty()){
                    Toast.makeText(MainActivity.this, msg + editText.getText().toString(), Toast.LENGTH_SHORT).show();
                    editText.setText("");
                }

            }
        });

        ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {
            @Override
            public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {
                Toast.makeText(MainActivity.this, "Nota Selecionada: " + rating, Toast.LENGTH_SHORT).show();

            }
        });

        String opcoes[] = {"Filme", "Série", "Livro", "Restaurante", "Bar", "Show", "Outro"};

        ArrayAdapter <String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, opcoes);
        adapter.setDropDownViewResource(android.R.layout.simple_dropdown_item_1line);
        spinner.setAdapter(adapter);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String opSelecionada = parent.getItemAtPosition(position).toString();
                Toast.makeText(MainActivity.this, "Opção Selecionada: " + opSelecionada, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                Toast.makeText(MainActivity.this, "Nenhuma opção Selecionada!", Toast.LENGTH_SHORT).show();

            }
        });


    }
}