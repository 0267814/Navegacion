package com.example.peliculas

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import androidx.activity.addCallback
import com.google.firebase.database.database
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DataSnapshot
import android.util.Log
import android.content.ContentValues.TAG
import android.view.Menu
import android.view.MenuItem
import android.widget.ListView
import androidx.appcompat.widget.Toolbar

class Home : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth


    val database = Firebase.database
    val myRef = database.getReference("peliculas")

    lateinit var peliculas: ArrayList<Peliculas>


    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }
        val extras = intent.extras
        auth = Firebase.auth
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        val lista = findViewById<ListView>(R.id.lista)

        lista.setOnItemClickListener{ parent, view, position, id ->
            val item = parent .getItemAtPosition(position)
            Toast.makeText(this, peliculas[position].nombre.toString(), Toast.LENGTH_LONG)

        }



    onBackPressedDispatcher.addCallback(this)
        {
            Toast.makeText(this@Home, "backPressed", Toast.LENGTH_LONG).show()
        }

        // Read from the database
        myRef.addValueEventListener(object: ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                peliculas = ArrayList<Peliculas>()
                val value = snapshot.value;
                Log.d("base-tiempo-real", "Value is: " + value)

                snapshot.children.forEach { peli ->

                    var pelicula = Peliculas(peli.child("nombre").value.toString(),
                     peli.child("genero").value.toString(),
                     peli.child("Anio").value.toString(),
                     peli.key.toString())

                    peliculas.add(pelicula)

                }

                llenaListView()

            }

            override fun onCancelled(error: DatabaseError) {
                Log.w("base-tiempo-real", "Failed to read value.", error.toException())
            }

        })
    }

    fun llenaListView()
    {
        val listView = findViewById<ListView>(R.id.lista)
        val adaptador = PeliAdapter(this, peliculas)
        listView.adapter = adaptador
    }

    fun logout(view: View)
    {
        auth.signOut()
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        if (item.itemId == R.id.logout) {

            auth.signOut()
            val intent = Intent(this, MainActivity::class.java)


            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)
            finish()

            return true
        }

        return super.onOptionsItemSelected(item)
    }
}