package com.game.simpsonslemas;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.game.simpsonslemas.models.Personajes;
import com.squareup.picasso.Picasso;

public class DetailsActivity extends AppCompatActivity {

    ImageView imgPersonaje;
    TextView tvNombrePersonaje;
    TextView tvOcupacionPersonaje;
    TextView tvEdadPersonaje;
    TextView tvEstadoPersonaje;
    TextView tvFrasePersonaje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        imgPersonaje         = findViewById(R.id.img_detalle_personaje);
        tvNombrePersonaje    = findViewById(R.id.tv_detalle_nombre);
        tvOcupacionPersonaje = findViewById(R.id.tv_detalle_ocupacion);
        tvEdadPersonaje      = findViewById(R.id.tv_detalle_edad);
        tvEstadoPersonaje    = findViewById(R.id.tv_detalle_estado);
        tvFrasePersonaje     = findViewById(R.id.tv_detalle_frase);

        // TODO: Implementar la lógica para mostrar los datos del personaje
        // 1. Obtener el objeto Personajes del Intent usando getIntent().getParcelableExtra() o getSerializableExtra()
        // 2. Validar que el objeto no sea null
        // 3. Cargar la imagen del personaje usando Picasso con la URL: "https://cdn.thesimpsonsapi.com/200" + portrait_path
        // 4. Mostrar el nombre del personaje en tvNombrePersonaje
        // 5. Mostrar la ocupación en tvOcupacionPersonaje
        // 6. Mostrar la edad en tvEdadPersonaje (si la edad es 0, ocultar el TextView)
        // 7. Mostrar el estado (status) en tvEstadoPersonaje
        //    - Si el estado es "Deceased", usar fondo rectangle_deceased_textview y color rojo
        //    - Si el estado es diferente, usar fondo rectangle_alive_textview y color verde
        // 8. Mostrar la primera frase del array de phrases en tvFrasePersonaje (si no hay frases, mostrar "Sin frase")
    }
}