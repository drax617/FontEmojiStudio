package com.fontemoji.studio.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.fontemoji.studio.FontStyles
import com.fontemoji.studio.R
import com.fontemoji.studio.databinding.FragmentFontsBinding
import com.fontemoji.studio.databinding.ItemFontStyleBinding

class FontsFragment : Fragment() {

    private var _binding: FragmentFontsBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: FontStyleAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFontsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = FontStyleAdapter(binding.inputText.text?.toString().orEmpty())
        binding.fontsRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.fontsRecyclerView.adapter = adapter

        binding.inputText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                adapter.updateInput(s?.toString().orEmpty())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

class FontStyleAdapter(private var input: String) :
    RecyclerView.Adapter<FontStyleAdapter.VH>() {

    private val styles = FontStyles.styles

    fun updateInput(newInput: String) {
        input = newInput
        notifyDataSetChanged()
    }

    inner class VH(val binding: ItemFontStyleBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemFontStyleBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val style = styles[position]
        val text = if (input.isEmpty()) "Vivo" else input
        val converted = FontStyles.convert(text, style)
        holder.binding.styleName.text = style.name
        holder.binding.styleResult.text = converted
        holder.binding.copyButton.setOnClickListener {
            copyToClipboard(holder.itemView.context, converted)
        }
        holder.itemView.setOnClickListener {
            copyToClipboard(holder.itemView.context, converted)
        }
    }

    override fun getItemCount() = styles.size

    private fun copyToClipboard(context: Context, text: String) {
        val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        cm.setPrimaryClip(ClipData.newPlainText("fancy_text", text))
        Toast.makeText(context, R.string.copied, Toast.LENGTH_SHORT).show()
    }
}
