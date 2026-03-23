import android.content.Context
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import subdomain.reverse.domain.listview.Note
import java.io.File
import android.os.Environment;

object NotesPersistence {
    private const val FILE_NAME = "notes.json"
    private val gson: Gson = GsonBuilder().setPrettyPrinting().create()
    data class NotesFile(
        val nextId: Long,
        val notes: List<Note>
    )

    private fun file(context: Context): File {
        val dir = context.getExternalFilesDir(null) ?: context.filesDir
        return File(dir, FILE_NAME)

    }

    fun save(context:Context, notes:List<Note>, nextId: Long) {
        val f = file(context)
        val json = gson.toJson(NotesFile(nextId = nextId, notes = notes))
        f.writeText(json)
    }

    fun load(context: Context): NotesFile? {
        val f = file(context)
        if (!f.exists()) return null
        val json = f.readText()
        return gson.fromJson<NotesFile>(json, NotesFile::class.java)
    }
}