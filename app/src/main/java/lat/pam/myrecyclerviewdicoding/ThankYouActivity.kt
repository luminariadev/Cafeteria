package lat.pam.myrecyclerviewdicoding

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ThankYouActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_thank_you)
        supportActionBar?.hide()

        val name = intent.getStringExtra("EXTRA_NAME") ?: "Rizkia"
        val tvMessage = findViewById<TextView>(R.id.tvMessage)

        tvMessage.text = "Terima kasih, $name! 🙏\n\nPesananmu sedang diproses. Mohon tunggu beberapa saat 😊"
    }
}
