package com.example.appsumar;
// Karen Noemy Mejia Hernández (9) 5to compu "B"
// Importamos las herramientas que necesitamos para que funcione la aplicación
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;

// Esta es la pantalla principal de nuestra aplicación
public class MainActivity extends AppCompatActivity {

    // Estos son los espacios donde el usuario va a escribir los números
    private EditText et1;
    private EditText et2;

    // Aquí se va a mostrar el resultado de las operaciones
    private TextView tv1;

    // Esta parte se ejecuta cuando se abre la aplicación
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Permite que la aplicación utilice toda la pantalla
        EdgeToEdge.enable(this);

        // Conectamos esta pantalla con el diseño que hicimos en activity_main.xml
        setContentView(R.layout.activity_main);

        // Buscamos los espacios donde se van a introducir los números
        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);

        // Buscamos el lugar donde se mostrará el resultado
        tv1 = findViewById(R.id.tv1);
    }

    // Esta función se utiliza para sumar los dos números
    public void sumar(View view) {

        // Tomamos el primer número que escribió el usuario
        String valor1 = et1.getText().toString();

        // Tomamos el segundo número que escribió el usuario
        String valor2 = et2.getText().toString();

        // Convertimos los valores escritos a números enteros
        int nro1 = Integer.parseInt(valor1);
        int nro2 = Integer.parseInt(valor2);

        // Realizamos la suma
        int suma = nro1 + nro2;

        // Convertimos el resultado a texto para poder mostrarlo
        String resu = String.valueOf(suma);

        // Mostramos el resultado en pantalla
        tv1.setText(resu);
    }

    // Esta función se utiliza para restar los dos números
    public void resta(View view) {

        // Tomamos los dos números escritos
        String valor1 = et1.getText().toString();
        String valor2 = et2.getText().toString();

        // Convertimos los valores a números
        int nro1 = Integer.parseInt(valor1);
        int nro2 = Integer.parseInt(valor2);

        // Realizamos la resta
        int suma = nro1 - nro2;

        // Convertimos el resultado a texto
        String resu = String.valueOf(suma);

        // Mostramos el resultado
        tv1.setText(resu);
    }
    // Esta función se utiliza para multiplicar los dos números
    public void Multi(View view) {

        // Tomamos los dos números escritos
        String valor1 = et1.getText().toString();
        String valor2 = et2.getText().toString();

        // Convertimos los valores a números
        int nro1 = Integer.parseInt(valor1);
        int nro2 = Integer.parseInt(valor2);

        // Realizamos la multiplicación
        int suma = nro1 * nro2;

        // Convertimos el resultado a texto
        String resu = String.valueOf(suma);

        // Mostramos el resultado
        tv1.setText(resu);
    }

    // Esta función se utiliza para dividir los dos números
    public void Divi(View view) {

        // Tomamos los dos números escritos
        String valor1 = et1.getText().toString();
        String valor2 = et2.getText().toString();

        // Convertimos los valores a números
        int nro1 = Integer.parseInt(valor1);
        int nro2 = Integer.parseInt(valor2);

        // Realizamos la división
        int suma = nro1 / nro2;

        // Convertimos el resultado a texto
        String resu = String.valueOf(suma);

        // Mostramos el resultado
        tv1.setText(resu);
    }

    // Esta función sirve para borrar los números y el resultado
    public void limpiar(View view) {

        // Borramos el primer número
        et1.setText("");

        // Borramos el segundo número
        et2.setText("");

        // Borramos el resultado
        tv1.setText("");
    }

    // Esta función sirve para cerrar la aplicación
    public void Salir(View view) {

        // Cerramos la pantalla actual
        finish();
    }
}

