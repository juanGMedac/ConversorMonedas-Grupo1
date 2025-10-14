package es.medac.miedadcanina;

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

import es.medac.miedadcanina.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        //Lógica de App


        //Creamos el listener para el botón
        binding.button.setOnClickListener(view -> {
        String ageString = binding.yourAge.getText().toString();
        if (!ageString.isEmpty()) {
            int age = Integer.parseInt(ageString);
            int dogAge = age * 7;
            binding.resultText.setText(getString(R.string.edad_perro, dogAge));
        } else {
            binding.resultText.setText(R.string.introduzca_su_edad);
            Toast.makeText(this, getString(R.string.introduzca_su_edad),
                    Toast.LENGTH_LONG).show();
        }


        });
    }
}
//TestRepositorio