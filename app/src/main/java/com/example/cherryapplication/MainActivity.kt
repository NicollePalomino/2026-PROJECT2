package com.example.cherryapplication

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.media.MediaPlayer

class MainActivity : AppCompatActivity() {

    private lateinit var listaPersonas: List<Persona>
    private var mediaPlayer: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        try {
            mediaPlayer = MediaPlayer.create(this, R.raw.go)
            mediaPlayer?.isLooping = true
            mediaPlayer?.start()
        } catch (e: Exception) {
            Toast.makeText(this, "Error al cargar música", Toast.LENGTH_SHORT).show()
        }

        // 2. LISTA DE PERSONAS
        listaPersonas = listOf(
            Persona("1", "Jennie", "Kim Jennie conocida simplemente como Jennie, es una cantante, rapera y bailarina surcoreana.Hizo su debut como miembro del grupo femenino surcoreano Blackpink, en agosto de 2016", R.drawable.jennie),
            Persona("2", "Lisa", "Lalisa Manobal, más conocida por su nombre artístico Lisa, es una rapera, cantante, modelo, actriz y bailarina tailandesa. Es integrante del grupo femenino Blackpink, formado en 2016", R.drawable.lisa),
            Persona("3", "Rosé", "Roseanne Park, más conocida por su nombre artístico Rosé, es una cantante surcoreana-neozelandesa. En agosto de 2016, debutó como miembro del grupo femenino Blackpink", R.drawable.rose),
            Persona("4", "Jisoo", "Kim Ji-soo, más conocida como Jisoo, es una cantante, actriz, modelo, bailarina y presentadora de televisión surcoreana, conocida por ser miembro del grupo femenino surcoreano Blackpink", R.drawable.jisoo),
            Persona("5", "Bang Chan", "Christopher Bang, más conocido como Bang Chan, es un cantante, compositor, rapero y productor surcoreano-australiano. Forma parte de Stray Kids desde 2018", R.drawable.bangchan),
            Persona("6", "Lee Know", "Lee Min-ho, más conocido como Lee Know, es un cantante y bailarín surcoreano. Es popularmente conocido por ser parte del grupo Stray Kids", R.drawable.leeknow),
            Persona("7", "Changbin", "Seo Chang-bin, más conocido como Changbin, es un rapero, compositor y productor surcoreano. Es popularmente conocido por ser miembro del grupo Stray Kids", R.drawable.changbin),
            Persona("8", "Seungmin", "Kim Seung-min, más conocido como Seungmin, es un vocalista y bailarín surcoreano. Es popularmente conocido por ser miembro del grupo Stray Kids", R.drawable.seungmin),
            Persona("9", "Han Jisung", "Han Ji-sung, más conocido como Han, es un rapero, cantante, compositor y productor surcoreano. Es popularmente conocido por ser miembro del grupo Stray Kids", R.drawable.jisung),
            Persona("10", "Hyunjin", "Hwang Hyun-jin, más conocido como Hyunjin es un cantante y bailarín surcoreano. Es popularmente conocido por ser miembro del grupo de K-pop Stray Kids", R.drawable.hyunjin),
            Persona("11", "Felix", "Felix Lee, más conocido como Felix, es un cantante y bailarín australiano. Es popularmente conocido por ser miembro del grupo Stray Kids", R.drawable.felix),
            Persona("12", "Jeongin", "Yang Jeong-in, más conocido como I.N, es un cantante, bailarín y modelo surcoreano integrante del grupo masculino de K-pop, Stray Kids", R.drawable.jeongin)
        )

        // 3. REFERENCIAS DE UI
        val etBuscador = findViewById<EditText>(R.id.etBuscador)
        val lytResultado = findViewById<LinearLayout>(R.id.lytResultado)
        val ivFoto = findViewById<ImageView>(R.id.ivResultadoFoto)
        val tvNombre = findViewById<TextView>(R.id.tvResultadoNombre)
        val tvBio = findViewById<TextView>(R.id.tvResultadoBio)

        // 4. LÓGICA DEL BUSCADOR
        etBuscador.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                val consulta = s.toString().trim()

                if (consulta.isNotEmpty()) {
                    val encontrado = listaPersonas.find {
                        it.nombre.contains(consulta, ignoreCase = true) || it.id == consulta
                    }

                    if (encontrado != null) {
                        lytResultado.visibility = View.VISIBLE
                        ivFoto.setImageResource(encontrado.foto)
                        tvNombre.text = encontrado.nombre
                        tvBio.text = encontrado.biografia
                    } else {
                        lytResultado.visibility = View.GONE
                    }
                } else {
                    lytResultado.visibility = View.GONE
                }
            }
        })
    }

    // 5. LIBERAR MÚSICA AL CERRAR
    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}