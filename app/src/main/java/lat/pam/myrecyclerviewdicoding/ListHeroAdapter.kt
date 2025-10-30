package lat.pam.myrecyclerviewdicoding

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ListHeroAdapter(private val listHero: ArrayList<Hero>) :
    RecyclerView.Adapter<ListHeroAdapter.ListViewHolder>() {

    class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgPhoto: ImageView = itemView.findViewById(R.id.img_item_photo)
        val tvName: TextView = itemView.findViewById(R.id.tv_item_name)
        val tvDescription: TextView = itemView.findViewById(R.id.tv_item_description)
        val cbSelect: CheckBox = itemView.findViewById(R.id.cb_select)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View =
            LayoutInflater.from(parent.context).inflate(R.layout.item_row_hero, parent, false)
        return ListViewHolder(view)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val hero = listHero[position]
        holder.imgPhoto.setImageResource(hero.photo)
        holder.tvName.text = hero.name
        holder.tvDescription.text = hero.description
        holder.cbSelect.isChecked = hero.isSelected

        holder.cbSelect.setOnCheckedChangeListener { _, isChecked ->
            hero.isSelected = isChecked
        }
    }

    override fun getItemCount(): Int = listHero.size

    fun getSelectedItems(): ArrayList<Hero> {
        return ArrayList(listHero.filter { it.isSelected })
    }
}
