package subdomain.reverse.domain.listview

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class NotesAdapter(
    context: Context,
    private val items: List<Note>

) : ArrayAdapter<Note> (context, 0, items) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_note, parent, false)

        val note = items[position]
        val titleView = view.findViewById<TextView>(R.id.itemTitle)
        val previewView = view.findViewById<TextView>(R.id.itemPreview)

        titleView.text = note.title.ifBlank { "(No Title)" }
        previewView.text = note.body

        return view
    }

}