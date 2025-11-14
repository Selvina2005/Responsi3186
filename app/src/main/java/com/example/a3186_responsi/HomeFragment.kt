class HomeFragment : Fragment() {

    private lateinit var adapter: NoteAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        val recycler = view.findViewById<RecyclerView>(R.id.rvNotes)
        val fab = view.findViewById<FloatingActionButton>(R.id.fabAdd)

        recycler.layoutManager = LinearLayoutManager(requireContext())

        adapter = NoteAdapter(NoteRepository.notes) { note ->
            val intent = Intent(requireContext(), DetailActivity::class.java)
            intent.putExtra("judul", note.title)
            intent.putExtra("isi", note.content)
            intent.putExtra("prioritas", note.priority)
            startActivity(intent)
        }

        recycler.adapter = adapter

        fab.setOnClickListener {
            startActivity(Intent(requireContext(), AddNoteActivity::class.java))
        }

        return view
    }

    override fun onResume() {
        super.onResume()
        adapter.notifyDataSetChanged()
    }
}
