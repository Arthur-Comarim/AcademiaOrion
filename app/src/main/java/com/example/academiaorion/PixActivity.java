
package com.example.academiaorion;

import android.os.Bundle;
import android.content.Intent;
import android.graphics.Bitmap;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;

public class PixActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pix);

        String plano = getIntent().getStringExtra("planoSelecionado");

        TextView txtPlano = findViewById(R.id.txtPlanoPix);
        ImageView imgQrCode = findViewById(R.id.imgQrCode);
        Button btnConfirmar = findViewById(R.id.btnSimularPix);

        txtPlano.setText("Plano " + plano);

        gerarQrCode(imgQrCode);

        btnConfirmar.setOnClickListener(v -> {
            Intent intent = new Intent(this, PagamentoSucessoActivity.class);
            intent.putExtra("planoSelecionado", plano);
            startActivity(intent);
            finish();
        });
    }

    private void gerarQrCode(ImageView imagem) {
        try {
            String texto = "ORYON-ACADEMY-PAGAMENTO-DEMONSTRATIVO";

            BitMatrix matriz = new MultiFormatWriter().encode(
                    texto,
                    BarcodeFormat.QR_CODE,
                    500,
                    500
            );

            Bitmap bitmap = Bitmap.createBitmap(
                    500, 500, Bitmap.Config.RGB_565
            );

            for (int x = 0; x < 500; x++) {
                for (int y = 0; y < 500; y++) {
                    bitmap.setPixel(
                            x, y,
                            matriz.get(x, y) ? 0xFF000000 : 0xFFFFFFFF
                    );
                }
            }

            imagem.setImageBitmap(bitmap);

        } catch (Exception e) {
            Toast.makeText(this,
                    "Erro ao gerar QR Code",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
