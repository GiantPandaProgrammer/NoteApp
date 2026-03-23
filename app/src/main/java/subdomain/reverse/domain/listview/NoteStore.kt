package subdomain.reverse.domain.listview

import android.content.Context

object NoteStore {
    private var nextId = 1L
    var notes: MutableList<Note> = mutableListOf()

    fun init(context: Context) {
        if (notes.isNotEmpty()) return

        val loaded = NotesPersistence.load(context)

        if (loaded != null)
        {
            nextId = loaded.nextId
            notes.clear()
            notes.addAll(loaded.notes)
        }
        else
        {
            notes.add(Note(nextId++, "Welcome", "This is a simple note. Tap to edit it."))
            NotesPersistence.save(context, notes, nextId)
        }
    }

    fun save(context: Context) {
        NotesPersistence.save(context, notes, nextId)
    }

    fun createNote(title: String = "", body: String = ""): Note {
        val n = Note(nextId++, title, body)
        notes.add(n)
        return n
    }

    fun findById(id: Long): Note? = notes.firstOrNull{it.id == id}
}