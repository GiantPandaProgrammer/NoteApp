package subdomain.reverse.domain.listview

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class NotesList : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var buttonNew: Button
    private lateinit var adapter: NotesAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_notes_list)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        NoteStore.init(applicationContext)

        listView = findViewById<ListView>(R.id.notesListView)
        buttonNew = findViewById<Button>(R.id.buttonNewNotes)

        adapter = NotesAdapter(this, NoteStore.notes)
        listView.adapter = adapter

        listView.setOnItemClickListener { parent, view, position, id ->
            val note = NoteStore.notes[position]
            openEditor(note.id)

        }

        buttonNew.setOnClickListener {
            val newNote = NoteStore.createNote()
            openEditor(newNote.id)
        }


    }

    override fun onResume() {
        super.onResume()
        adapter.notifyDataSetChanged()
    }

    private fun openEditor(noteId: Long) {
        val i = Intent(this, MainActivity::class.java)
        i.putExtra(MainActivity.EXTRA_NOTE_ID, noteId)
        startActivity(i)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.main_menu_note_list -> {
                return true
            }

            R.id.main_menu_new_note -> {
                val created = NoteStore.createNote()
                NoteStore.save(applicationContext)
                openEditor(created.id)
                return true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}