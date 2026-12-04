
package com.example.academiaorion;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TreinosActivity extends AppCompatActivity {

    LinearLayout layoutSetores;
    LinearLayout layoutExercicios;

    TextView txtTituloSetor;
    TextView txtListaExercicios;

    Button btnVoltarSetores;
    Button btnVoltarHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_treinos);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.scrollTreinos), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                });

        // Encontrando os componentes da tela

        layoutSetores = findViewById(R.id.layoutSetores);
        layoutExercicios = findViewById(R.id.layoutExercicios);

        txtTituloSetor = findViewById(R.id.txtTituloSetor);
        txtListaExercicios = findViewById(R.id.txtListaExercicios);

        btnVoltarSetores = findViewById(R.id.btnVoltarSetores);
        btnVoltarHome = findViewById(R.id.btnVoltarHome);

        // Configurando os setores

        configurarSetor(R.id.btnPeito, "Peito",
                "Supino com halteres\nCrucifixo\nFlexão de braços");

        configurarSetor(R.id.btnCostas, "Costas",
                "Puxada frontal\nRemada baixa\nRemada com halteres");

        configurarSetor(R.id.btnOmbros, "Ombros",
                "Elevação lateral\nDesenvolvimento\nElevação frontal");

        configurarSetor(R.id.btnBiceps, "Bíceps",
                "Rosca direta\nRosca alternada\nRosca martelo");

        configurarSetor(R.id.btnTriceps, "Tríceps",
                "Tríceps na polia\nTríceps francês\nExtensão de tríceps");

        configurarSetor(R.id.btnPernas, "Pernas",
                "Agachamento\nLeg press\nCadeira extensora\nMesa flexora");

        configurarSetor(R.id.btnAbdomen, "Abdômen",
                "Abdominal tradicional\nPrancha\nAbdominal bicicleta");

        // Voltar para a lista de setores

        btnVoltarSetores.setOnClickListener(v -> {
            layoutExercicios.setVisibility(View.GONE);
            layoutSetores.setVisibility(View.VISIBLE);
        });

        // Voltar para a Home

        btnVoltarHome.setOnClickListener(v -> {
            finish();
        });
    }

    private void configurarSetor(int idBotao, String setor, String exercicios) {

        Button botao = findViewById(idBotao);

        botao.setOnClickListener(v -> {

            txtTituloSetor.setText("Treino de " + setor);
            txtListaExercicios.setText(exercicios);

            layoutSetores.setVisibility(View.GONE);
            layoutExercicios.setVisibility(View.VISIBLE);
        });
    }
}
