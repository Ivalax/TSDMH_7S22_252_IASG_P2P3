package mx.edu.tesoem.isc.tsdmh_7s22_252_iasg_p2p3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ColorActivity extends AppCompatActivity {

    EditText txtNombre, txtHex;
    Button btnGuardar, btnCancelar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_color);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtNombre = findViewById(R.id.txtNombre);
        txtHex = findViewById(R.id.txtHex);

        btnGuardar = findViewById(R.id.btnGuardar);
        btnCancelar = findViewById(R.id.btnCancelar);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nombre = txtNombre.getText().toString().trim();
                String hex = txtHex.getText().toString().trim();

                if (nombre.isEmpty()) {
                    Toast.makeText(ColorActivity.this, "Escribe un nombre", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!hex.matches("^#[0-9A-Fa-f]{6}$")) {
                    Toast.makeText(ColorActivity.this, "Hex inválido. Usa hex (#RRGGBB)", Toast.LENGTH_SHORT).show();
                    return;
                }

                Bundle paquete = new Bundle();
                paquete.putString("nombreColor", nombre);
                paquete.putString("valorHex", hex);

                Intent data = new Intent();
                data.putExtra("nombreColor", nombre);
                data.putExtra("valorHex", hex);

                setResult(RESULT_OK, data);
                finish();
            }
        });

        btnCancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setResult(RESULT_CANCELED);
                finish();
            }
        });
    }
}
