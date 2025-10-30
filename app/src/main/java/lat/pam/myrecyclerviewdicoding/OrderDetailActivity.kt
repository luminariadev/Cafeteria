package lat.pam.myrecyclerviewdicoding

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.setPadding

class OrderDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_detail)
        supportActionBar?.hide()

        val orderList = intent.getParcelableArrayListExtra<Hero>("EXTRA_ORDER_LIST")

        val container = findViewById<LinearLayout>(R.id.container_order)
        val title = findViewById<TextView>(R.id.tvTitle)
        val btnConfirm = findViewById<Button>(R.id.btnConfirmOrder)

        if (orderList.isNullOrEmpty()) {
            title.text = "Tidak ada pesanan 😅"
        } else {
            title.text = "🍴 Detail Pesanan Kamu"
            orderList.forEachIndexed { index, food ->
                val tv = TextView(this)
                tv.text = "${index + 1}. ${food.name}\n${food.description}\n"
                tv.textSize = 16f
                tv.setPadding(12)
                container.addView(tv)
            }
        }

        btnConfirm.setOnClickListener {
            val intent = Intent(this, AddressFormActivity::class.java)
            intent.putParcelableArrayListExtra("EXTRA_ORDER_LIST", orderList)
            startActivity(intent)
        }
    }
}
