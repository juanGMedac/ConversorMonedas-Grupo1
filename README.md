# 💱 Conversor de Divisas - MONEX

Una aplicación Android nativa desarrollada en Java que permite convertir entre diferentes divisas de forma rápida y sencilla.

## 📱 Descripción

**MONEX** es un conversor de divisas intuitivo que permite realizar conversiones entre Euro (EUR), Dólar Estadounidense (USD), Libra Esterlina (GBP) y Yen Japonés (JPY). La aplicación cuenta con una interfaz limpia y moderna que muestra las banderas de cada divisa para facilitar la identificación visual.

## ✨ Características

- 🔄 Conversión en tiempo real entre 4 divisas principales
- 🎌 Visualización de banderas para cada divisa
- 💰 Símbolos de divisas correctos (€, $, £, ¥)
- 📊 Tasas de cambio basadas en el Euro como referencia
- 🎨 Interfaz moderna y fácil de usar
- ⚡ Respuesta instantánea al pulsar el botón de conversión

## 🛠️ Tecnologías Utilizadas

- **Lenguaje**: Java
- **IDE**: Android Studio
- **SDK Mínimo**: Android 5.0 (API 21)
- **Layout**: ConstraintLayout
- **Componentes**: Spinner, EditText, ImageView, Button, TextView

## 📸 Capturas de Pantalla

![imagen](captura.png)

## 🚀 Instalación

### Requisitos previos
- Android Studio instalado
- JDK 8 o superior
- Dispositivo Android o emulador con API 21+

### Pasos de instalación

1. **Clonar el repositorio**
```bash
git clone [URL_DEL_REPOSITORIO]
cd conversormonedas
```

2. **Abrir en Android Studio**
   - Abre Android Studio
   - Selecciona "Open an existing project"
   - Navega hasta la carpeta del proyecto y ábrela

3. **Sincronizar dependencias**
   - Android Studio sincronizará automáticamente las dependencias de Gradle

4. **Ejecutar la aplicación**
   - Conecta un dispositivo Android o inicia un emulador
   - Haz clic en el botón "Run" (▶️) o presiona `Shift + F10`

## 📖 Uso de la Aplicación

1. **Introduce la cantidad** a convertir en el campo de texto superior
2. **Selecciona la divisa de origen** en el primer selector (Spinner)
3. **Selecciona la divisa de destino** en el segundo selector
4. **Pulsa el botón "Convertir"** para ver el resultado
5. El resultado aparecerá en la parte inferior con el símbolo de la divisa correspondiente

## 💻 Estructura del Proyecto

```
conversormonedas/
├── res/
│   ├── drawable/
│   │   ├── flag_eur.png
│   │   ├── flag_usd.png
│   │   ├── flag_gbp.png
│   │   ├── flag_jpy.png
│   │   └── logo4.png
│   ├── layout/
│   │   └── activity_main.xml
│   └── values/
│       └── strings.xml
├── java/
│   └── es/medac/conversormonedas/
│       └── MainActivity.java
└── AndroidManifest.xml
```

## 🔧 Análisis Técnico del MainActivity

Este proyecto incluye **dos versiones** del archivo `MainActivity.java`, cada una implementando un enfoque diferente para acceder a las vistas:

### 📌 Versión 1: findViewById (Enfoque Tradicional)

**Características:**
- Utiliza el método tradicional `findViewById()` para referenciar vistas
- Cada vista debe ser inicializada manualmente en el método `onCreate()`
- Requiere declarar variables de instancia para cada componente de la UI

**Ventajas:**
- ✅ No requiere configuración adicional en Gradle
- ✅ Enfoque más conocido y compatible con versiones antiguas de Android
- ✅ Ideal para proyectos pequeños y aprendizaje

**Desventajas:**
- ❌ Más código boilerplate
- ❌ Mayor probabilidad de errores en tiempo de ejecución (si el ID no existe)
- ❌ Menos legible en proyectos grandes

**Código ejemplo:**
```java
private EditText amountEditText;
private Spinner fromCurrencySpinner;
private Button button;

@Override
protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);
    
    // Inicialización manual de cada vista
    amountEditText = findViewById(R.id.amount_edit_text);
    fromCurrencySpinner = findViewById(R.id.from_currency_spinner);
    button = findViewById(R.id.button);
}
```

### 📌 Versión 2: View Binding (Enfoque Moderno)

**Características:**
- Utiliza View Binding, una característica introducida en Android Studio 3.6
- Genera automáticamente una clase de binding por cada archivo XML de layout
- Acceso type-safe a las vistas sin necesidad de `findViewById()`

**Ventajas:**
- ✅ **Null safety**: Elimina errores de NullPointerException
- ✅ **Type safety**: Los errores se detectan en tiempo de compilación
- ✅ Código más limpio y conciso
- ✅ Mejor rendimiento que findViewById
- ✅ No requiere anotaciones adicionales (como Butter Knife)

**Desventajas:**
- ❌ Requiere habilitar View Binding en Gradle
- ❌ Genera clases adicionales (aumenta ligeramente el tamaño del APK)

**Configuración necesaria en build.gradle:**
```gradle
android {
    buildFeatures {
        viewBinding true
    }
}
```

**Código ejemplo:**
```java
private ActivityMainBinding binding;

@Override
protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    binding = ActivityMainBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());
    
    // Acceso directo a las vistas sin findViewById
    binding.button.setOnClickListener(view -> convertCurrency());
}
```

### 🔄 Comparación Directa

| Aspecto | findViewById | View Binding |
|---------|-------------|--------------|
| **Configuración** | Ninguna | Habilitar en Gradle |
| **Seguridad de tipos** | No | Sí |
| **Null safety** | No | Sí |
| **Rendimiento** | Búsqueda en tiempo de ejecución | Referencia directa |
| **Legibilidad** | Más verbose | Más concisa |
| **Errores** | Runtime | Compile-time |
| **Recomendación Google** | Legado | ✅ Recomendado |

### 💡 Recomendación

Para proyectos nuevos, **se recomienda usar View Binding** (Versión 2) por las siguientes razones:

1. **Mayor seguridad**: Los errores se detectan durante la compilación
2. **Código más limpio**: Menos líneas de código boilerplate
3. **Mejor mantenibilidad**: Cambios en el XML se reflejan automáticamente
4. **Práctica moderna**: Es el estándar actual recomendado por Google

Sin embargo, **findViewById sigue siendo válido** para:
- Proyectos legacy que no quieres migrar
- Aprendizaje de conceptos básicos de Android
- Proyectos muy pequeños donde la configuración adicional no vale la pena

## 🔢 Tasas de Cambio

Las tasas de cambio están basadas en el Euro (EUR) como referencia:

| Divisa | Código | Tasa respecto a EUR |
|--------|--------|---------------------|
| Euro | EUR | 1.00 |
| Dólar | USD | 1.10 |
| Libra | GBP | 0.85 |
| Yen | JPY | 162.50 |



## 🎨 Personalización

### Añadir nuevas divisas

1. Añade la imagen de la bandera en `res/drawable/`
2. Agrega el código de la divisa en `res/values/strings.xml`:
```xml
<string-array name="currencies">
    <item>EUR</item>
    <item>USD</item>
    <item>GBP</item>
    <item>JPY</item>
    <item>TU_NUEVA_DIVISA</item>
</string-array>
```
3. Actualiza los mapas en `MainActivity.java`:
```java
exchangeRates.put("TU_DIVISA", TASA_CAMBIO);
currencyFlags.put("TU_DIVISA", R.drawable.tu_bandera);
currencySymbols.put("TU_DIVISA", "SIMBOLO");
```

## 🐛 Solución de Problemas

### La aplicación no compila
- Verifica que todas las imágenes estén en la carpeta `res/drawable/`
- Asegúrate de que los IDs en el XML coincidan con los del código Java

### Las banderas no se muestran
- Confirma que los nombres de los archivos de imagen coincidan exactamente con los del código
- Verifica que las imágenes estén en formato PNG

### Error al convertir
- Asegúrate de introducir solo números en el campo de cantidad
- Verifica que hayas seleccionado ambas divisas
