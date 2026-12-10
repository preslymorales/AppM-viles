package com.example.mimenu

import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //cargar menu

        val toolbar: Toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        //cargar contextMenu
        val txt_main: TextView = findViewById<TextView>(R.id.textView)
        registerForContextMenu(txt_main)

        //cargar popmenu
        val imgEpn: ImageView = findViewById<ImageView>(R.id.Img_buhoepn)
        clickBuho(imgEpn)
    }
    //funcion para cargar el menu
    override fun onCreateOptionsMenu(menu: Menu?): Boolean{
        menuInflater.inflate(R.menu.main_menu,menu)
        return super.onCreateOptionsMenu(menu)
    }

    //funcion para cargar menu contextual
    override fun onCreateContextMenu(
        menu: ContextMenu?,
        v: View?,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
        menuInflater.inflate(R.menu.contextual_menu,menu)
        menu?.setHeaderTitle("Opciones del elemento")
    }


    //funcion para actuen los botones

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            R.id.li_perfil -> mostrarMensaje("Perfil")
            R.id.li_cita -> mostrarMensaje("Agendar cita")
            R.id.li_acerca -> mostrarMensaje("Acerca de")
            R.id.li_salir -> mostrarMensaje("Salir")
        }
        return super.onOptionsItemSelected(item)
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.ctx_editar -> {
                mostrarMensaje("Editando ..")
                true
            }
            R.id.ctx_compartir -> {
                mostrarMensaje("Compartiendo ..")
                true
            }
            R.id.ctx_eliminar -> {
                mostrarMensaje("Eliminando ..")
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }


    private fun clickBuho(imagen: ImageView) {
        imagen.setOnClickListener { vistaAncla ->
            val popup = PopupMenu(this, vistaAncla)
            popup.menuInflater.inflate(R.menu.emergente_menu, popup.menu)

            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.pop_copiar_imagen -> {
                        mostrarMensaje("Copiando imagen")
                        true
                    }
                    R.id.pop_guardar_imagen -> {
                        mostrarMensaje("Guardando imagen")
                        true
                    }
                    R.id.pop_herramientas -> {
                        mostrarMensaje("Herramientas")
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }

    private fun mostrarMensaje(mensaje:String){
        Toast.makeText(this,mensaje, Toast.LENGTH_SHORT).show()

    }
}