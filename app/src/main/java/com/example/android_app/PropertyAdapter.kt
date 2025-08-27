import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.android_app.R

// Data class to hold the information for each item.
// This is a simple data class that helps structure the data.
data class Item(
    val location: String,
    val cost: String,
    val distance: String,
    val available: String,
    val rating: String
)

/**
 * RecyclerView.Adapter class to bind data to the UI.
 * It takes a list of [Item] objects and a layout resource ID for the card view.
 */
class SimplesAdapter(private var itemList: List<Item>) :
    RecyclerView.Adapter<SimplesAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val location: TextView = view.findViewById(R.id.locationTextView)
        val cost: TextView = view.findViewById(R.id.costTextView)
        val distance: TextView = view.findViewById(R.id.distanceTextView)
        val available: TextView = view.findViewById(R.id.availableTextView)
        val rating: TextView = view.findViewById(R.id.ratingTextView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_property, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = itemList[position]
        holder.location.text = item.location
        holder.cost.text = item.cost
        holder.distance.text = item.distance
        holder.available.text = item.available
        holder.rating.text = item.rating
    }

    override fun getItemCount(): Int {
        return itemList.size
    }

    // Method to update the list and notify the adapter of data changes
    fun updateList(newList: List<Item>) {
        itemList = newList
        notifyDataSetChanged()
    }
}