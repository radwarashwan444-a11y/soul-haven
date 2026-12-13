class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val moodBtn = findViewById<Button>(R.id.btnMood)
        moodBtn.setOnClickListener {
            startActivity(Intent(this, MoodActivity::class.java))
            setContentView(R.layout.activity_home)

        }
    }
}
