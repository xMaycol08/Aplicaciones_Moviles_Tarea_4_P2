package com.example.aplicaciones_moviles_tarea_4_p2;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView txtSaldo;
    private TextView txtIngresos;
    private TextView txtGastos;
    private EditText edtMonto;
    private Button btnIngreso;
    private Button btnGasto;
    private Button btnReiniciar;
    private float saldo;
    private float totalIngresos;
    private float totalGastos;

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

        // Mapear los objetos de la vista
        txtSaldo = findViewById(R.id.txtSaldo);
        txtIngresos = findViewById(R.id.txtIngresos);
        txtGastos = findViewById(R.id.txtGastos);
        edtMonto = findViewById(R.id.edtMonto);
        btnIngreso = findViewById(R.id.btnIngreso);
        btnGasto = findViewById(R.id.btnGasto);
        btnReiniciar = findViewById(R.id.btnReiniciar);

        // Recuperar el saldo guardado
        SharedPreferences preferencias =
                getSharedPreferences("datos_widget", MODE_PRIVATE);

        saldo = preferencias.getFloat("saldo", 0f);
        totalIngresos = preferencias.getFloat("total_ingresos", 0f);
        totalGastos = preferencias.getFloat("total_gastos", 0f);

        mostrarSaldo();

        btnIngreso.setOnClickListener(v -> {

            // Leer el monto ingresado
            float monto = leerMonto();

            // Validar el monto
            if (monto <= 0) {
                Toast.makeText(this, "Ingresa un monto válido", Toast.LENGTH_SHORT).show();
                return;
            }

            // Sumar el ingreso al saldo
            saldo += monto;
            totalIngresos += monto;

            // Guardar en SharedPreferences
            preferencias.edit()
                    .putFloat("saldo", saldo)
                    .putFloat("total_ingresos", totalIngresos)
                    .apply();

            // Limpiar el campo de monto
            edtMonto.setText("");

            mostrarSaldo();

            // Actualizar los widgets instalados
            actualizarWidgets();
        });

        btnGasto.setOnClickListener(v -> {

            // Leer el monto ingresado
            float monto = leerMonto();

            // Validar el monto
            if (monto <= 0) {
                Toast.makeText(this, "Ingresa un monto válido", Toast.LENGTH_SHORT).show();
                return;
            }

            // Restar el gasto del saldo
            saldo -= monto;
            totalGastos += monto;

            // Guardar en SharedPreferences
            preferencias.edit()
                    .putFloat("saldo", saldo)
                    .putFloat("total_gastos", totalGastos)
                    .apply();

            // Limpiar el campo de monto
            edtMonto.setText("");

            mostrarSaldo();

            // Actualizar los widgets instalados
            actualizarWidgets();
        });

        btnReiniciar.setOnClickListener(v -> {
            saldo = 0f;
            totalIngresos = 0f;
            totalGastos = 0f;
            edtMonto.setText("");

            preferencias.edit()
                    .putFloat("saldo", saldo)
                    .putFloat("total_ingresos", totalIngresos)
                    .putFloat("total_gastos", totalGastos)
                    .apply();

            mostrarSaldo();
            actualizarWidgets();
            Toast.makeText(this, "Valores reiniciados", Toast.LENGTH_SHORT).show();
        });
    }

    private float leerMonto() {

        // Obtener el texto del campo de monto
        String texto = edtMonto.getText().toString().trim();

        // Reemplazar la coma por punto
        texto = texto.replace(",", ".");

        // Convertir el texto a número (0 si no es válido)
        try {
            return Float.parseFloat(texto);
        } catch (NumberFormatException e) {
            return 0f;
        }
    }

    private void mostrarSaldo() {
        txtSaldo.setText(
                "Saldo: $" + String.format("%.2f", saldo)
        );
        txtIngresos.setText(
                "Ingresos: $" + String.format("%.2f", totalIngresos)
        );
        txtGastos.setText(
                "Gastos: $" + String.format("%.2f", totalGastos)
        );
    }

    private void actualizarWidgets() {

        AppWidgetManager manager =
                AppWidgetManager.getInstance(this);

        ComponentName componente =
                new ComponentName(
                        this,
                        GastosWidget.class
                );

        int[] widgets = manager.getAppWidgetIds(componente);

        for (int widgetId : widgets) {

            GastosWidget.actualizarWidget(
                    this,
                    manager,
                    widgetId
            );
        }
    }
}
