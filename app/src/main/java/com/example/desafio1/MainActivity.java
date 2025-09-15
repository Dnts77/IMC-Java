package com.example.desafio1;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText massa, altura;
    Button btCalcular, btLimpar;
    TextView txtImc;
    ImageView imageView;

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

        massa = findViewById(R.id.massa);
        altura = findViewById(R.id.altura);
        btCalcular = findViewById(R.id.btCalcular);
        btLimpar = findViewById(R.id.btLimpar);
        txtImc = findViewById(R.id.txtImc);
        imageView = findViewById(R.id.imageView); // precisa dar um id no XML

        btCalcular.setOnClickListener(v -> calcularImc());
        btLimpar.setOnClickListener(v -> limparCampos());
    }

    private void calcularImc() {
        String pesoStr = massa.getText().toString().trim();
        String alturaStr = altura.getText().toString().trim();

        if (pesoStr.isEmpty() || alturaStr.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
            return;
        }

        float nMassa = Float.parseFloat(pesoStr);
        float nAltura = Float.parseFloat(alturaStr);

        if (nAltura <= 0) {
            Toast.makeText(this, "Altura inválida!", Toast.LENGTH_SHORT).show();
            return;
        }

        float imcFinal = nMassa / (nAltura * nAltura);

        String classificacao = getClassificacaoImc(imcFinal);

        txtImc.setVisibility(View.VISIBLE);
        txtImc.setText(String.format("Seu IMC é: %.2f\n%s", imcFinal, classificacao));

        if (classificacao.contains("Obesidade grau 1")) {
            txtImc.setTextColor(Color.RED);
        } else {
            txtImc.setTextColor(Color.BLACK);
        }

        setImagemPorImc(imcFinal);
    }

    private void limparCampos() {
        massa.setText("");
        altura.setText("");
        txtImc.setVisibility(View.INVISIBLE);
        imageView.setImageDrawable(null);
    }

    private String getClassificacaoImc(float imc) {
        if (imc < 18.5f) {
            return "Abaixo do peso";
        } else if (imc < 25f) {
            return "Peso normal";
        } else if (imc < 30f) {
            return "Sobrepeso";
        } else if (imc < 35f) {
            return "Obesidade grau 1";
        } else if (imc < 40f) {
            return "Obesidade grau 2";
        } else {
            return "Obesidade grau 3 (mórbida)";
        }
    }

    private void setImagemPorImc(float imc) {
        if (imc < 18.5f) {
            imageView.setImageResource(R.drawable.abaixo_peso);
        } else if (imc < 25f) {
            imageView.setImageResource(R.drawable.normal);
        } else if (imc < 30f) {
            imageView.setImageResource(R.drawable.sobrepeso);
        } else if (imc < 35f) {
            imageView.setImageResource(R.drawable.obesidade1);
        } else if (imc < 40f) {
            imageView.setImageResource(R.drawable.obesidade2);
        } else {
            imageView.setImageResource(R.drawable.obesidade3);
        }
    }
}
