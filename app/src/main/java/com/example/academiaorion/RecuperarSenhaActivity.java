
package com.example.academiaorion;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.InputType;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.security.SecureRandom;
import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class RecuperarSenhaActivity extends AppCompatActivity {

    private CountDownTimer timer;
    private String codigoGerado;
    private String emailDigitado;

    // Configure estas duas informações localmente.
    // Não compartilhe nem publique suas credenciais.
    private static final String REMETENTE = "kiwicato130@gmail.com";
    private static final String SENHA_APP = "xitknmawywpwtrda";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mostrarDialogEmail();
    }

    private void mostrarDialogEmail() {

        EditText campoEmail = new EditText(this);
        campoEmail.setHint("Digite seu e-mail cadastrado");
        campoEmail.setInputType(
                InputType.TYPE_CLASS_TEXT |
                        InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
        );

        new AlertDialog.Builder(this)
                .setTitle("Recuperar senha")
                .setMessage("Informe o e-mail cadastrado no Oryon Academy.")
                .setView(campoEmail)
                .setPositiveButton("Enviar código", (dialog, which) -> {

                    emailDigitado = campoEmail.getText()
                            .toString().trim();

                    SharedPreferences preferencias =
                            getSharedPreferences("dados_usuario", MODE_PRIVATE);

                    String emailSalvo =
                            preferencias.getString("email", "");

                    if (emailDigitado.isEmpty()) {
                        Toast.makeText(this,
                                "Digite seu e-mail!",
                                Toast.LENGTH_SHORT).show();
                        mostrarDialogEmail();
                        return;
                    }

                    if (emailSalvo.isEmpty() ||
                            !emailDigitado.equalsIgnoreCase(emailSalvo)) {

                        Toast.makeText(this,
                                "E-mail não encontrado!",
                                Toast.LENGTH_SHORT).show();
                        mostrarDialogEmail();
                        return;
                    }

                    if (REMETENTE.equals("SEU_EMAIL_GMAIL") ||
                            SENHA_APP.equals("SUA_SENHA_DE_APLICATIVO")) {
                        Toast.makeText(this,
                                "Configure o Gmail no código primeiro!",
                                Toast.LENGTH_LONG).show();
                        mostrarDialogEmail();
                        return;
                    }

                    codigoGerado = gerarCodigo();

                    enviarEmailRecuperacao(emailDigitado, codigoGerado);
                })
                .setNegativeButton("Voltar", (dialog, which) -> finish())
                .show();
    }

    private String gerarCodigo() {

        String caracteres =
                "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz23456789";

        SecureRandom random = new SecureRandom();
        StringBuilder codigo = new StringBuilder();

        for (int i = 0; i < 8; i++) {
            codigo.append(
                    caracteres.charAt(
                            random.nextInt(caracteres.length())
                    )
            );
        }

        return codigo.toString();
    }

    private void enviarEmailRecuperacao(
            String destinatario,
            String codigo
    ) {

        Toast.makeText(this,
                "Enviando código para seu e-mail...",
                Toast.LENGTH_SHORT).show();

        new Thread(() -> {

            try {

                Properties props = new Properties();

                props.put("mail.smtp.host", "smtp.gmail.com");
                props.put("mail.smtp.port", "587");
                props.put("mail.smtp.auth", "true");
                props.put("mail.smtp.starttls.enable", "true");
                props.put("mail.smtp.connectiontimeout", "15000");
                props.put("mail.smtp.timeout", "15000");
                props.put("mail.smtp.writetimeout", "15000");

                Session session = Session.getInstance(
                        props,
                        new Authenticator() {
                            @Override
                            protected PasswordAuthentication
                            getPasswordAuthentication() {

                                return new PasswordAuthentication(
                                        REMETENTE,
                                        SENHA_APP
                                );
                            }
                        }
                );

                Message mensagem = new MimeMessage(session);

                mensagem.setFrom(new InternetAddress(REMETENTE));

                mensagem.setRecipients(
                        Message.RecipientType.TO,
                        InternetAddress.parse(destinatario)
                );

                mensagem.setSubject("Oryon Academy - Recuperação de senha");

                mensagem.setText(
                        "Olá!\n\n" +
                                "Recebemos uma solicitação de recuperação " +
                                "de senha para sua conta Oryon Academy.\n\n" +
                                "Seu código de verificação é: " + codigo + "\n\n" +
                                "Você tem 60 segundos para utilizar este código.\n\n" +
                                "Se você não solicitou essa recuperação, ignore este e-mail."
                );

                Transport.send(mensagem);

                runOnUiThread(() -> {
                    Toast.makeText(this,
                            "Código enviado para seu e-mail!",
                            Toast.LENGTH_LONG).show();

                    mostrarDialogCodigo();
                });

            } catch (Exception e) {

                e.printStackTrace();

                runOnUiThread(() -> {
                    Toast.makeText(this,
                            "Erro ao enviar e-mail. Confira as configurações.",
                            Toast.LENGTH_LONG).show();
                });
            }

        }).start();
    }

    private void mostrarDialogCodigo() {

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(48, 24, 48, 0);

        TextView textoTimer = new TextView(this);
        textoTimer.setText("Tempo restante: 60 segundos");
        textoTimer.setTextSize(16);

        EditText campoCodigo = new EditText(this);
        campoCodigo.setHint("Código recebido por e-mail");

        layout.addView(textoTimer);
        layout.addView(campoCodigo);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Verificação")
                .setMessage("Digite o código enviado para seu e-mail.")
                .setView(layout)
                .setPositiveButton("Confirmar", null)
                .setNegativeButton("Cancelar", (d, w) -> finish())
                .create();

        dialog.show();

        timer = new CountDownTimer(60000, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {

                textoTimer.setText(
                        "Tempo restante: " +
                                millisUntilFinished / 1000 +
                                " segundos"
                );
            }

            @Override
            public void onFinish() {

                dialog.dismiss();

                Toast.makeText(
                        RecuperarSenhaActivity.this,
                        "Tempo esgotado. Solicite outro código.",
                        Toast.LENGTH_LONG
                ).show();

                mostrarDialogEmail();
            }
        };

        timer.start();

        dialog.setOnDismissListener(d -> {
            if (timer != null) {
                timer.cancel();
            }
        });

        dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener(v -> {

                    String digitado =
                            campoCodigo.getText().toString().trim();

                    if (digitado.equals(codigoGerado)) {

                        timer.cancel();
                        dialog.dismiss();

                        mostrarDialogNovaSenha();

                    } else {

                        Toast.makeText(this,
                                "Código incorreto!",
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void mostrarDialogNovaSenha() {

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(48, 24, 48, 0);

        EditText campoNovaSenha = new EditText(this);
        campoNovaSenha.setHint("Nova senha");
        campoNovaSenha.setInputType(
                InputType.TYPE_CLASS_TEXT |
                        InputType.TYPE_TEXT_VARIATION_PASSWORD
        );

        EditText campoConfirmacao = new EditText(this);
        campoConfirmacao.setHint("Confirmar nova senha");
        campoConfirmacao.setInputType(
                InputType.TYPE_CLASS_TEXT |
                        InputType.TYPE_TEXT_VARIATION_PASSWORD
        );

        layout.addView(campoNovaSenha);
        layout.addView(campoConfirmacao);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Definir nova senha")
                .setMessage("Escolha sua nova senha.")
                .setView(layout)
                .setPositiveButton("Salvar", null)
                .setNegativeButton("Cancelar", (d, w) -> finish())
                .create();

        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener(v -> {

                    String novaSenha =
                            campoNovaSenha.getText().toString();

                    String confirmarSenha =
                            campoConfirmacao.getText().toString();

                    if (novaSenha.length() < 6) {

                        Toast.makeText(this,
                                "A senha deve ter pelo menos 6 caracteres!",
                                Toast.LENGTH_SHORT).show();

                    } else if (!novaSenha.equals(confirmarSenha)) {

                        Toast.makeText(this,
                                "As senhas não coincidem!",
                                Toast.LENGTH_SHORT).show();

                    } else {

                        SharedPreferences preferencias =
                                getSharedPreferences(
                                        "dados_usuario",
                                        MODE_PRIVATE
                                );

                        preferencias.edit()
                                .putString("senha", novaSenha)
                                .apply();

                        Toast.makeText(this,
                                "Senha alterada com sucesso!",
                                Toast.LENGTH_LONG).show();

                        dialog.dismiss();
                        finish();
                    }
                });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (timer != null) {
            timer.cancel();
        }
    }
}
