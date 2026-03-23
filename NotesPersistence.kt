object NotesPersistence {
    private const val FILE_NAME = "notes.json"
    private val gson: Gson = GsonBuilder().setPrettyPrinting().create()
    data class NotesFile {
        val nextId: Long,
        val notes: List<Note>
    }

    private fun file(context: Context): File {
        val dir = context.getExternalFileDir(null) ?: context.filesDir
        return File(dir, FILE_NAME)

    }

    fun save(context:Context, notes:List<Note>, nextId: long) {
        val f = file(context)
        val json = gson.toJson(NotesFile(nextId = nextId, notes = notes))
        f.writeText(json)
    }

    fun load(context: Context): NotesFile?: {
        val f = file(context)
        if (!f.exists()) return null
        val json = f.readText()
        return gson.fromJson<NotesFile>(json, NotesFile::class.java)
    }
}