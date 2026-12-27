package com.fontemoji.studio

/**
 * Converts plain ASCII text into "fancy" Unicode look-alike characters.
 * This is the same public Unicode-mapping technique used by every
 * non-root "fancy text / font" app. It works everywhere because the
 * result is still plain Unicode text — no custom font file or system
 * modification is needed, so it renders correctly on any Vivo device,
 * in any app, on any Android version.
 */
object FontStyles {

    data class Style(val name: String, val map: Map<Char, String>)

    private val lower = "abcdefghijklmnopqrstuvwxyz"
    private val upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    private val digits = "0123456789"

    private fun build(lowerStart: Int, upperStart: Int, digitStart: Int? = null): Map<Char, String> {
        val map = HashMap<Char, String>()
        lower.forEachIndexed { i, c -> map[c] = String(Character.toChars(lowerStart + i)) }
        upper.forEachIndexed { i, c -> map[c] = String(Character.toChars(upperStart + i)) }
        if (digitStart != null) {
            digits.forEachIndexed { i, c -> map[c] = String(Character.toChars(digitStart + i)) }
        }
        return map
    }

    private fun buildFromTable(lowerTable: String, upperTable: String, digitTable: String? = null): Map<Char, String> {
        val map = HashMap<Char, String>()
        lower.forEachIndexed { i, c -> if (i < lowerTable.length) map[c] = lowerTable[i].toString() }
        upper.forEachIndexed { i, c -> if (i < upperTable.length) map[c] = upperTable[i].toString() }
        if (digitTable != null) {
            digits.forEachIndexed { i, c -> if (i < digitTable.length) map[c] = digitTable[i].toString() }
        }
        return map
    }

    val styles: List<Style> by lazy {
        listOf(
            Style("Bold", build(0x1D41A, 0x1D400, 0x1D7CE)),
            Style("Italic", build(0x1D44E, 0x1D434)),
            Style("Bold Italic", build(0x1D482, 0x1D468)),
            Style("Script", build(0x1D4B6, 0x1D49C)),
            Style("Bold Script", build(0x1D4EA, 0x1D4D0)),
            Style("Fraktur", build(0x1D51E, 0x1D504)),
            Style("Bold Fraktur", build(0x1D586, 0x1D56C)),
            Style("Double-Struck", build(0x1D552, 0x1D538, 0x1D7D8)),
            Style("Sans Serif", build(0x1D5BA, 0x1D5A0, 0x1D7E2)),
            Style("Sans Bold", build(0x1D5EE, 0x1D5D4, 0x1D7EC)),
            Style("Sans Italic", build(0x1D622, 0x1D608)),
            Style("Monospace", build(0x1D68A, 0x1D670, 0x1D7F6)),
            Style(
                "Circled",
                buildFromTable(
                    "ⓐⓑⓒⓓⓔⓕⓖⓗⓘⓙⓚⓛⓜⓝⓞⓟⓠⓡⓢⓣⓤⓥⓦⓧⓨⓩ",
                    "ⒶⒷⒸⒹⒺⒻⒼⒽⒾⒿⓀⓁⓂⓃⓄⓅⓆⓇⓈⓉⓊⓋⓌⓍⓎⓏ",
                    "⓪①②③④⑤⑥⑦⑧⑨"
                )
            ),
            Style(
                "Negative Circled",
                buildFromTable(
                    "🅐🅑🅒🅓🅔🅕🅖🅗🅘🅙🅚🅛🅜🅝🅞🅟🅠🅡🅢🅣🅤🅥🅦🅧🅨🅩",
                    "🅐🅑🅒🅓🅔🅕🅖🅗🅘🅙🅚🅛🅜🅝🅞🅟🅠🅡🅢🅣🅤🅥🅦🅧🅨🅩"
                )
            ),
            Style(
                "Squared",
                buildFromTable(
                    "🄰🄱🄲🄳🄴🄵🄶🄷🄸🄹🄺🄻🄼🄽🄾🄿🅀🅁🅂🅃🅄🅅🅆🅇🅈🅉",
                    "🄰🄱🄲🄳🄴🄵🄶🄷🄸🄹🄺🄻🄼🄽🄾🄿🅀🅁🅂🅃🅄🅅🅆🅇🅈🅉"
                )
            ),
            Style(
                "Fullwidth",
                build(0xFF41, 0xFF21, 0xFF10)
            ),
            Style(
                "Bubble",
                buildFromTable(
                    "ꋰⴆçꀸꏂᵹꁍꑛꀧﻝꀘꐸꁒꁹꂦṗɋꋪꌚẗꀎᵥẃẍꌩẓ",
                    "ꋰⴆÇꀸꏂᵹꁍꑛꀧﻝꀘꐸꁒꁹꂦṖɊꋪꌚṪꀎṼẆẌꌩẐ"
                )
            ),
            Style(
                "Upside Down",
                buildFromTable(
                    "ɐqɔpǝɟƃɥᴉɾʞlɯnodbɹsʇnʌʍxʎz",
                    "∀qƆᗡƎℲ⅁HIſʞ⅂WNOԀΌᴚS⊥∩ΛMX⅄Z"
                )
            ),
            Style(
                "Small Caps",
                buildFromTable(
                    "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘQʀꜱᴛᴜᴠᴡxʏᴢ",
                    "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘQʀꜱᴛᴜᴠᴡxʏᴢ"
                )
            ),
            Style(
                "Strikethrough",
                lower.associateWith { "$it\u0336" } + upper.associateWith { "$it\u0336" } + digits.associateWith { "$it\u0336" }
            ),
            Style(
                "Underline",
                lower.associateWith { "$it\u0332" } + upper.associateWith { "$it\u0332" } + digits.associateWith { "$it\u0332" }
            )
        )
    }

    fun convert(input: String, style: Style): String {
        val sb = StringBuilder()
        for (ch in input) {
            sb.append(style.map[ch] ?: ch.toString())
        }
        return sb.toString()
    }
}
