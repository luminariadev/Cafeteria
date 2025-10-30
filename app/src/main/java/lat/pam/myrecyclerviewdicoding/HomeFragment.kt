package lat.pam.myrecyclerviewdicoding

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeFragment : Fragment() {

    private lateinit var rvFoods: RecyclerView
    private lateinit var btnViewOrder: Button
    private lateinit var adapter: ListHeroAdapter
    private val list = ArrayList<Hero>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)
        rvFoods = view.findViewById(R.id.rv_heroes)
        btnViewOrder = view.findViewById(R.id.btn_view_order)

        list.addAll(getListFoods())
        rvFoods.layoutManager = LinearLayoutManager(requireContext())
        adapter = ListHeroAdapter(list)
        rvFoods.adapter = adapter

        btnViewOrder.setOnClickListener {
            val selectedItems = adapter.getSelectedItems()
            if (selectedItems.isEmpty()) {
                Toast.makeText(requireContext(), "Pilih minimal satu menu!", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(requireContext(), OrderDetailActivity::class.java)
                intent.putParcelableArrayListExtra("EXTRA_ORDER_LIST", selectedItems)
                startActivity(intent)
            }
        }

        return view
    }

    private fun getListFoods(): ArrayList<Hero> {
        val dataName = resources.getStringArray(R.array.data_name)
        val dataDescription = resources.getStringArray(R.array.data_description)
        val dataPhoto = arrayOf(
            R.drawable.donut_circle,
            R.drawable.froyo_circle,
            R.drawable.icecream_circle,
            R.drawable.coffe_circle,
            R.drawable.matcha_circle,
            R.drawable.mango_circle,
            R.drawable.strawberry_circle,
            R.drawable.steak_circle,
            R.drawable.burger_circle,
            R.drawable.kebab_circle
        )

        val listFood = ArrayList<Hero>()
        for (i in dataName.indices) {
            val food = Hero(
                dataName[i],
                dataDescription[i],
                dataPhoto.getOrNull(i) ?: R.drawable.ic_launcher_foreground
            )
            listFood.add(food)
        }
        return listFood
    }
}
