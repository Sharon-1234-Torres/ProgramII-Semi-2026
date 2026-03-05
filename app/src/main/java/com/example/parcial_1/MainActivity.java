package com.example.parcial_1;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText txtMetros, txtValor;
    TextView txtResultado, txtConvertido;
    Spinner spOrigen, spDestino;

    double[] valores = {0.092903,0.6987,0.836127,1,628.86,6987,10000};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TabHost tabHost = findViewById(android.R.id.tabhost);
        tabHost.setup();

        TabHost.TabSpec spec;

        spec = tabHost.newTabSpec("tab1");
        spec.setContent(R.id.tab1);
        spec.setIndicator("Agua");
        tabHost.addTab(spec);

        spec = tabHost.newTabSpec("tab2");
        spec.setContent(R.id.tab2);
        spec.setIndicator("Conversor");
        tabHost.addTab(spec);

        txtMetros = findViewById(R.id.txtMetros);
        txtResultado = findViewById(R.id.txtResultado);

        Button btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(v -> {

            double metros = Double.parseDouble(txtMetros.getText().toString());
            double total;

            if(metros <= 18){
                total = 6;
            }
            else if(metros <= 28){
                total = 6 + ((metros - 18) * 0.45);
            }
            else{
                total = 6 + (10 * 0.45) + ((metros - 28) * 0.65);
            }

            txtResultado.setText("Total: $" + total);
        });

        txtValor = findViewById(R.id.txtValor);
        txtConvertido = findViewById(R.id.txtConvertido);
        spOrigen = findViewById(R.id.spOrigen);
        spDestino = findViewById(R.id.spDestino);

        String[] unidades = {"Pie²","Vara²","Yarda²","Metro²","Tarea","Manzana","Hectarea"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, unidades);
        spOrigen.setAdapter(adapter);
        spDestino.setAdapter(adapter);

        Button btnConvertir = findViewById(R.id.btnConvertir);

        btnConvertir.setOnClickListener(v -> {

            double valor = Double.parseDouble(txtValor.getText().toString());

            int o = spOrigen.getSelectedItemPosition();
            int d = spDestino.getSelectedItemPosition();

            double metros = valor * valores[o];
            double resultado = metros / valores[d];

            txtConvertido.setText("Resultado: " + resultado);
        });
    }
}