package com.fontemoji.studio.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.fontemoji.studio.EmojiData
import com.fontemoji.studio.R
import com.fontemoji.studio.databinding.FragmentEmojiBinding

class EmojiFragment : Fragment() {

    private var _binding: FragmentEmojiBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEmojiBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter = EmojiAdapter()
        val spanCount = 7
        val layoutManager = GridLayoutManager(requireContext(), spanCount)
        layoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int) =
                if (adapter.isHeader(position)) spanCount else 1
        }
        binding.emojiRecyclerView.layoutManager = layoutManager
        binding.emojiRecyclerView.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

private sealed class Row {
    data class Header(val title: String) : Row()
    data class Item(val emoji: String) : Row()
}

class EmojiAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val rows: List<Row> = buildList {
        EmojiData.categories.forEach { category ->
            add(Row.Header(category.title))
            category.emojis.forEach { add(Row.Item(it)) }
        }
    }

    fun isHeader(position: Int) = rows.getOrNull(position) is Row.Header

    override fun getItemViewType(position: Int) = if (isHeader(position)) 0 else 1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == 0) {
            val view = inflater.inflate(R.layout.item_emoji_header, parent, false)
            HeaderVH(view as TextView)
        } else {
            val view = inflater.inflate(R.layout.item_emoji, parent, false)
            EmojiVH(view as TextView)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val row = rows[position]) {
            is Row.Header -> (holder as HeaderVH).text.text = row.title
            is Row.Item -> {
                val vh = holder as EmojiVH
                vh.text.text = row.emoji
                vh.text.setOnClickListener {
                    val cm = it.context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    cm.setPrimaryClip(ClipData.newPlainText("emoji", row.emoji))
                    Toast.makeText(it.context, R.string.copied, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun getItemCount() = rows.size

    class HeaderVH(val text: TextView) : RecyclerView.ViewHolder(text)
    class EmojiVH(val text: TextView) : RecyclerView.ViewHolder(text)
}
