class AddNoteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        val title = findViewById<EditText>(R.id.edtTitle)
        val content = findViewById<EditText>(R.id.edtContent)
        val rg = findViewById<RadioGroup>(R.id.rgPriority)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val checkedId = rg.checkedRadioButtonId
            val priority = findViewById<RadioButton>(checkedId).text.toString()

            val note = Note(title.text.toString(), content.text.toString(), priority)
            NoteRepository.notes.add(note)

            finish()
        }
    }
}
