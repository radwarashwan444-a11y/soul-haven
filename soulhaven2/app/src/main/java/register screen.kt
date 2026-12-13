class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val email = findViewById<EditText>(R.id.etRegEmail)
        val pass = findViewById<EditText>(R.id.etRegPassword)
        val confirm = findViewById<EditText>(R.id.etRegConfirm)
        val registerBtn = findViewById<Button>(R.id.btnRegister)

        registerBtn.setOnClickListener {
            if (!Utils.isValidEmail(email.text.toString())) {
                email.error = "Invalid Email"
                return@setOnClickListener
            }

            if (!Utils.isValidPassword(pass.text.toString())) {
                pass.error = "Minimum 6 characters"
                return@setOnClickListener
            }

            if (pass.text.toString() != confirm.text.toString()) {
                confirm.error = "Passwords do not match"
                return@setOnClickListener
            }

            startActivity(Intent(this, HomeActivity::class.java))
            setContentView(R.layout.activity_register)
            val email = etRegEmail.text.toString()
            val password = etRegPassword.text.toString()
            val confirm = etRegConfirm.text.toString()

            if (!Utils.isValidEmail(email)) {
                etRegEmail.error = "Invalid Email"
            } else if (!Utils.isValidPassword(password)) {
                etRegPassword.error = "Password must be at least 6 characters"
            } else if (!Utils.isPasswordMatch(password, confirm)) {
                etRegConfirm.error = "Passwords do not match"
            } else {
                // Proceed with registration
            }


        }
    }
}
