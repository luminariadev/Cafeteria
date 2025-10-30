package lat.pam.myrecyclerviewdicoding

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_splash)

        val imgLogo: ImageView = findViewById(R.id.imgLogo)
        val tvAppName: TextView = findViewById(R.id.tvAppName)
        val tvTagline: TextView = findViewById(R.id.tvTagline)
        val btnStart: Button = findViewById(R.id.btnStart)

        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        imgLogo.startAnimation(fadeIn)
        tvAppName.startAnimation(fadeIn)
        tvTagline.startAnimation(fadeIn)
        btnStart.startAnimation(fadeIn)

        btnStart.setOnClickListener {
            val intent = Intent(this, AuthChoiceActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
