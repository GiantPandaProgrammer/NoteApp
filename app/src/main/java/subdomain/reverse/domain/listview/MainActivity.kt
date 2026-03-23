package subdomain.reverse.domain.listview

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_NOTE_ID = "extra_note_id"

    }
    private lateinit var title: EditText
    private lateinit var body: EditText
    private lateinit var doneButton: Button

    private lateinit var currentNote: Note

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }

        title = findViewById<EditText>(R.id.editTitle)
        body = findViewById<EditText>(R.id.editBody)
        doneButton = findViewById<Button>(R.id.buttonDone)

        var noteId = intent.getLongExtra(EXTRA_NOTE_ID, -1L)
        var note = NoteStore.findById(noteId)

        if (note != null)
        {
            currentNote = note
        }

        title.setText(note?.title ?: "")
        body.setText(note?.body ?: "")

        doneButton.setOnClickListener {
            note?.title = title.text.toString()
            note?.body = body.text.toString()
            NoteStore.save(applicationContext)
            finish()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.main_menu_note_list -> {
                currentNote.title = title.text.toString()
                currentNote.body = body.text.toString()
                NoteStore.save(applicationContext)
                val i = Intent(this,NotesList::class.java)
                i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                startActivity(i)
                return true
            }
            R.id.main_menu_new_note -> {
                val created = NoteStore.createNote()
                NoteStore.save(applicationContext)
                val i = Intent(this, MainActivity::class.java)
                i.putExtra(EXTRA_NOTE_ID, created.id)
                startActivity(i)
                return true
            } else -> {
                super.onOptionsItemSelected(item)
            }
        }
    }
}