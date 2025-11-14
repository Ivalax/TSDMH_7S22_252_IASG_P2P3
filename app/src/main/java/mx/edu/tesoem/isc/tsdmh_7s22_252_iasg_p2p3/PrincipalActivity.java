package mx.edu.tesoem.isc.tsdmh_7s22_252_iasg_p2p3;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class PrincipalActivity extends AppCompatActivity {

    Spinner spcolores;
    ArrayList<String> ListaColores;
    ArrayList<String> ListaHex;
    ArrayAdapter<String> adaptador;

    Button btnAgregar, btnAplicar;
    View layoutPrincipal;

    ActivityResultLauncher<Intent> ColorLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {

                if (result.getResultCode() == RESULT_OK) {

                    Intent data = result.getData();
                    if (data != null) {
                        String nombre = data.getStringExtra("nombreColor");
                        String hex = data.getStringExtra("valorHex");

                        if (nombre != null && hex != null) {
                            ListaColores.add(nombre);
                            ListaHex.add(hex);
                            adaptador.notifyDataSetChanged();
                        }
                    }

                } else {
                    Toast.makeText(this, "Cancelado por el usuario", Toast.LENGTH_LONG).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spcolores = findViewById(R.id.spcolores);
        btnAgregar = findViewById(R.id.btnAgregar);
        btnAplicar = findViewById(R.id.btnAplicar);
        layoutPrincipal = findViewById(R.id.main);
        ListaColores = new ArrayList<>();
        ListaHex = new ArrayList<>();
        adaptador = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, ListaColores);
        spcolores.setAdapter(adaptador);

        btnAgregar.setOnClickListener(v -> {
            Intent i = new Intent(PrincipalActivity.this, ColorActivity.class);
            ColorLauncher.launch(i);
        });

        btnAplicar.setOnClickListener(v -> {
            if (ListaHex.isEmpty()) return;
            int pos = spcolores.getSelectedItemPosition();
            String hex = ListaHex.get(pos);
            try {
                layoutPrincipal.setBackgroundColor(Color.parseColor(hex));
            } catch (Exception ignored) { }
        });

        spcolores.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {}
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });
    }
}
