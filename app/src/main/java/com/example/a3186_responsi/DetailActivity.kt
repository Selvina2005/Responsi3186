class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        findViewById<TextView>(R.id.tvJudul).text =
            intent.getStringExtra("judul")

        findViewById<TextView>(R.id.tvIsi).text =
            intent.getStringExtra("isi")

        findViewById<TextView>(R.id.tvPrioritas).text =
            intent.getStringExtra("prioritas")
    }
}
