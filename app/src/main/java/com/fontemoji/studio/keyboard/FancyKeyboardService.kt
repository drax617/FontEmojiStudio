package com.fontemoji.studio.keyboard

import android.graphics.Color
import android.graphics.Typeface
import android.inputmethodservice.InputMethodService
import android.view.Gravity
import android.view.KeyEvent
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.core.view.setPadding
import com.fontemoji.studio.EmojiData
import com.fontemoji.studio.FontStyles
import kotlin.math.roundToInt

/**
 * A standard Android IME (soft keyboard). Once the user enables it under
 * Settings > System > Languages & input > On-screen keyboard and switches to
 * it, it inserts text into the currently focused field of ANY app —
 * WhatsApp, Instagram, SMS, a Vivo system app, anything — because every
 * Android keyboard works through the same InputConnection API. OEMs
 * (including Vivo, on every Funtouch OS / OriginOS version) cannot block
 * third-party keyboards, so this is not affected by the fact that Vivo
 * blocks system-wide font replacement.
 */
class FancyKeyboardService : InputMethodService() {

    private var currentStyle: FontStyles.Style = FontStyles.styles.first()
    private var showingEmoji = false
    private var capsOn = false

    private lateinit var lettersPanel: LinearLayout

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).roundToInt()

    override fun onCreateInputView(): View {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#1B1B1F"))
            setPadding(dp(6))
        }

        root.addView(buildStyleStrip())
        root.addView(dividerSpace())

        val stacker = FrameLayout(this)
        val lettersView = buildLettersPanel()
        val emojiView = buildEmojiPanel()
        stacker.addView(lettersView)
        stacker.addView(emojiView)
        emojiView.visibility = View.GONE
        root.addView(
            stacker,
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(170))
        )

        root.addView(dividerSpace())
        root.addView(buildBottomRow(onToggleEmoji = {
            showingEmoji = !showingEmoji
            lettersView.visibility = if (showingEmoji) View.GONE else View.VISIBLE
            emojiView.visibility = if (showingEmoji) View.VISIBLE else View.GONE
        }))

        return root
    }

    private fun dividerSpace(): View = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(6))
    }

    // ---- Style strip: pick which fancy font new letters are typed in ----
    private fun buildStyleStrip(): View {
        val scroll = HorizontalScrollView(this)
        val container = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        FontStyles.styles.forEach { style ->
            val chip = TextView(this).apply {
                text = style.name
                setPadding(dp(14), dp(8), dp(14), dp(8))
                setTextColor(Color.WHITE)
                textSize = 13f
                setBackgroundColor(Color.parseColor("#2E2E38"))
                setOnClickListener {
                    currentStyle = style
                    refreshChipHighlight(container)
                }
            }
            val lp = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT
            )
            lp.marginEnd = dp(6)
            container.addView(chip, lp)
        }
        scroll.addView(container)
        refreshChipHighlight(container)
        return scroll
    }

    private fun refreshChipHighlight(container: LinearLayout) {
        for (i in 0 until container.childCount) {
            val chip = container.getChildAt(i) as TextView
            val isSelected = chip.text == currentStyle.name
            chip.setBackgroundColor(
                if (isSelected) Color.parseColor("#7C4DFF") else Color.parseColor("#2E2E38")
            )
        }
    }

    // ---- QWERTY letter panel ----
    private fun buildLettersPanel(): LinearLayout {
        lettersPanel = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        val rows = listOf("qwertyuiop", "asdfghjkl", "zxcvbnm")
        rows.forEachIndexed { index, rowKeys ->
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER
            }
            if (index == 2) {
                row.addView(makeKey("⇧", flex = 1.5f) {
                    capsOn = !capsOn
                    rebuildLetterKeys(rows)
                })
            }
            rowKeys.forEach { c ->
                row.addView(makeKey(c.uppercaseChar().takeIf { capsOn }?.toString() ?: c.toString()) {
                    commitStyled(if (capsOn) c.uppercaseChar().toString() else c.toString())
                })
            }
            if (index == 2) {
                row.addView(makeKey("⌫", flex = 1.5f) { deleteOne() })
            }
            lettersPanel.addView(
                row,
                LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f)
            )
        }
        return lettersPanel
    }

    private fun rebuildLetterKeys(rows: List<String>) {
        lettersPanel.removeAllViews()
        rows.forEachIndexed { index, rowKeys ->
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER
            }
            if (index == 2) {
                row.addView(makeKey("⇧", flex = 1.5f) {
                    capsOn = !capsOn
                    rebuildLetterKeys(rows)
                })
            }
            rowKeys.forEach { c ->
                row.addView(makeKey(if (capsOn) c.uppercaseChar().toString() else c.toString()) {
                    commitStyled(if (capsOn) c.uppercaseChar().toString() else c.toString())
                })
            }
            if (index == 2) {
                row.addView(makeKey("⌫", flex = 1.5f) { deleteOne() })
            }
            lettersPanel.addView(
                row,
                LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f)
            )
        }
    }

    private fun makeKey(label: String, flex: Float = 1f, onClick: () -> Unit): Button {
        return Button(this).apply {
            text = label
            isAllCaps = false
            textSize = 16f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.parseColor("#2E2E38"))
            setPadding(dp(2), 0, dp(2), 0)
            val lp = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, flex)
            lp.setMargins(dp(2), dp(2), dp(2), dp(2))
            layoutParams = lp
            setOnClickListener { onClick() }
        }
    }

    private fun commitStyled(raw: String) {
        val ic = currentInputConnection ?: return
        val styled = FontStyles.convert(raw, currentStyle)
        ic.commitText(styled, 1)
    }

    private fun deleteOne() {
        currentInputConnection?.deleteSurroundingText(1, 0)
    }

    // ---- Emoji panel ----
    private fun buildEmojiPanel(): View {
        val scroll = ScrollView(this)
        val container = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        EmojiData.categories.forEach { category ->
            val header = TextView(this).apply {
                text = category.title
                setTextColor(Color.parseColor("#B39DDB"))
                textSize = 12f
                setPadding(dp(4), dp(4), dp(4), dp(2))
            }
            container.addView(header)

            val grid = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                // simple wrap using nested rows
            }
            var row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
            container.addView(row)
            var count = 0
            category.emojis.forEach { emoji ->
                if (count == 8) {
                    row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
                    container.addView(row)
                    count = 0
                }
                val tv = TextView(this).apply {
                    text = emoji
                    textSize = 22f
                    gravity = Gravity.CENTER
                    setPadding(dp(6), dp(6), dp(6), dp(6))
                    setOnClickListener { currentInputConnection?.commitText(emoji, 1) }
                }
                row.addView(
                    tv,
                    LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
                )
                count++
            }
            while (count in 1..7) {
                row.addView(View(this), LinearLayout.LayoutParams(0, 1, 1f))
                count++
            }
        }
        scroll.addView(container)
        return scroll
    }

    // ---- Bottom row: space / backspace / emoji toggle / enter ----
    private fun buildBottomRow(onToggleEmoji: () -> Unit): LinearLayout {
        val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        row.addView(makeKey("😊", flex = 1f) { onToggleEmoji() })
        row.addView(makeKey(",", flex = 1f) { commitStyled(",") })
        row.addView(makeKey("space", flex = 4f) { commitStyled(" ") })
        row.addView(makeKey(".", flex = 1f) { commitStyled(".") })
        row.addView(makeKey("⏎", flex = 1.3f) {
            currentInputConnection?.sendKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_ENTER))
            currentInputConnection?.sendKeyEvent(KeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_ENTER))
        })
        row.layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(48))
        return row
    }
}
