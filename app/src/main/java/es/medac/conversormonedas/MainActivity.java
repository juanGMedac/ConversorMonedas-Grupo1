package es.medac.conversormonedas;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;

import es.medac.conversormonedas.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding; // View binding para el layout
    private Map<String, Double> exchangeRates = new HashMap<>(); // Mapa para las tasas de cambio.
    private Map<String, Integer> currencyFlags = new HashMap<>(); // Mapa para las banderas de las divisas
    private Map<String, String> currencySymbols = new HashMap<>(); // Mapa para los símbolos de las divisas

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // nicializar los datos (tasas, banderas, símbolos)
        initializeData();

        // Configurar los selectores (menús desplegables)
        setupSpinners();

        // Configurar el listener del botón
        binding.button.setOnClickListener(view -> convertCurrency());
    }

    private void initializeData() {
        // Cambios tomando como referencia el euro
        exchangeRates.put("EUR", 1.0); // Euro
        exchangeRates.put("USD", 1.10); // Dólar
        exchangeRates.put("GBP", 0.85); // Libra
        exchangeRates.put("JPY", 162.50); // Yen


        // Relaciona los códigos de cada divisa con su imagen estática
        currencyFlags.put("EUR", R.drawable.flag_eur);
        currencyFlags.put("USD", R.drawable.flag_usd);
        currencyFlags.put("GBP", R.drawable.flag_gbp);
        currencyFlags.put("JPY", R.drawable.flag_jpy);

        // Símbolos para las divisas
        currencySymbols.put("EUR", "€");
        currencySymbols.put("USD", "$");
        currencySymbols.put("GBP", "£");
        currencySymbols.put("JPY", "¥");
    }

    private void setupSpinners() {
        // Crea un adapter con los elementos para las divisas y un layout para el selector
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.currencies, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Aplica el adapter a los selectores
        binding.fromCurrencySpinner.setAdapter(adapter);
        binding.toCurrencySpinner.setAdapter(adapter);

        // Listeners para cambiar las banderas al seleccionar una divisa
        AdapterView.OnItemSelectedListener spinnerListener = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateCurrencyImages();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        };

        // Asigna los listeners a los selectores
        binding.fromCurrencySpinner.setOnItemSelectedListener(spinnerListener);
        binding.toCurrencySpinner.setOnItemSelectedListener(spinnerListener);

        // Establece la seleccion inicial (EUR a USD por defecto)
        binding.fromCurrencySpinner.setSelection(0); // EUR
        binding.toCurrencySpinner.setSelection(1);   // USD
    }
    // Actualiza las banderas según nuestra selección
    private void updateCurrencyImages() {
        String fromCurrency = binding.fromCurrencySpinner.getSelectedItem().toString();
        String toCurrency = binding.toCurrencySpinner.getSelectedItem().toString();

        binding.fromCurrencyImage.setImageResource(currencyFlags.get(fromCurrency));
        binding.toCurrencyImage.setImageResource(currencyFlags.get(toCurrency));
    }

    // Convierte las cantidades
    private void convertCurrency() {
        String amountString = binding.amountEditText.getText().toString();

        if (amountString.isEmpty()) {
            Toast.makeText(this, R.string.introduce_una_cantidad, Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double amountToConvert = Double.parseDouble(amountString);
            String fromCurrency = binding.fromCurrencySpinner.getSelectedItem().toString();
            String toCurrency = binding.toCurrencySpinner.getSelectedItem().toString();

            // Convertir la cantidad a Euros
            double amountInEuros = amountToConvert / exchangeRates.get(fromCurrency);

            // Convertir de Euros a la divisa que seleccionemos
            double convertedAmount = amountInEuros * exchangeRates.get(toCurrency);

            String resultSymbol = currencySymbols.get(toCurrency);

            // Mostrar el resultado formateado
            binding.resultText.setText(getString(R.string.resultado_formateado, convertedAmount, resultSymbol));

        } catch (NumberFormatException e) {
            Toast.makeText(this, R.string.error_numero_invalido, Toast.LENGTH_SHORT).show();
        }
    }
}
