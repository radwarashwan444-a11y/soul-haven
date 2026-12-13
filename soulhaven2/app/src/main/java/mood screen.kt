class MoodActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mood)

        findViewById<Button>(R.id.btnBackHome).setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            setContentView(R.layout.activity_mood)

        }
    }
}
