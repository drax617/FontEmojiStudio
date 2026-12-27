package com.fontemoji.studio

object EmojiData {

    data class Category(val title: String, val emojis: List<String>)

    val categories: List<Category> by lazy {
        listOf(
            Category(
                "Smileys",
                "😀😃😄😁😆😅🤣😂🙂🙃😉😊😇🥰😍🤩😘😗😚😙😋😛😜🤪😝🤑🤗🤭🤫🤔🤐🤨😐😑😶😏😒🙄😬🤥😌😔😪🤤😴😷🤒🤕🤢🤮🤧🥵🥶🥴😵🤯🤠🥳😎🤓🧐".map { it.toString() }
            ),
            Category(
                "Emotions",
                "😕😟🙁☹️😮😯😲😳🥺😦😧😨😰😥😢😭😱😖😣😞😓😩😫🥱😤😡😠🤬😈👿💀☠️💩🤡👹👺👻👽👾🤖😺😸😹😻😼😽🙀😿😾".map { it.toString() }
            ),
            Category(
                "Gestures",
                "👋🤚🖐️✋🖖👌🤌🤏✌️🤞🤟🤘🤙👈👉👆🖕👇☝️👍👎✊👊🤛🤜👏🙌👐🤲🤝🙏✍️💅🤳💪🦾🦿🦵🦶👂👃🧠".map { it.toString() }
            ),
            Category(
                "Hearts",
                "❤️🧡💛💚💙💜🖤🤍🤎💔❣️💕💞💓💗💖💘💝💟♥️💌💋💯💢💥💫💦💨🕳️💣💬👁️‍🗨️🗨️🗯️💭💤".map { it.toString() }
            ),
            Category(
                "Animals",
                "🐶🐱🐭🐹🐰🦊🐻🐼🐨🐯🦁🐮🐷🐸🐵🙈🙉🙊🐒🐔🐧🐦🐤🦆🦅🦉🦇🐺🐗🐴🦄🐝🐛🦋🐌🐞🐜🪲🪳🦟🦗🕷️🕸️🐢🐍🦎🦂🦀🐙🐠🐟🐡🐬🐳🐋🦈🐊".map { it.toString() }
            ),
            Category(
                "Food",
                "🍏🍎🍐🍊🍋🍌🍉🍇🍓🫐🍈🍒🍑🥭🍍🥥🥝🍅🍆🥑🥦🥬🥒🌶️🫑🌽🥕🧄🧅🥔🍠🥐🍞🥖🥨🧀🥚🍳🧈🥞🧇🥓🥩🍗🍖🦴🌭🍔🍟🍕🫓🥪🌮🌯🫔🥙🧆🥘🍝🍜🍲🍛🍣🍱🥟🍤🍙🍚".map { it.toString() }
            ),
            Category(
                "Activities",
                "⚽🏀🏈⚾🥎🎾🏐🏉🥏🎱🪀🏓🏸🏒🏑🥍🏏🪃🥅⛳🪁🏹🎣🤿🥊🥋🎽🛹🛼🛷⛸️🥌🎿⛷️🏂🪂🏋️🤼🤸⛹️🤺🤾🏌️🏇🧘🏄🏊🤽🚣🧗🚵🚴🏆🥇🥈🥉🏅🎖️🏵️🎗️🎫🎟️".map { it.toString() }
            ),
            Category(
                "Travel",
                "🚗🚕🚙🚌🚎🏎️🚓🚑🚒🚐🛻🚚🚛🚜🏍️🛵🚲🛴🚨🚔🚍🚘🚖🚡🚠🚟🚃🚋🚞🚝🚄🚅🚈🚂🚆🚇🚊🚉✈️🛫🛬🛩️💺🛰️🚀🛸🚁🛶⛵🚤🛥️🛳️⛴️🚢⚓🪝⛽🚧".map { it.toString() }
            ),
            Category(
                "Objects",
                "⌚📱💻⌨️🖥️🖨️🖱️🖲️🕹️🗜️💽💾💿📀📼📷📸📹🎥📽️🎞️📞☎️📟📠📺📻🎙️🎚️🎛️🧭⏱️⏲️⏰🕰️⌛⏳📡🔋🪫🔌💡🔦🕯️🪔🧯🛢️💸💵💴💶💷🪙💰💳".map { it.toString() }
            ),
            Category(
                "Symbols",
                "✨🔥💧🌟⭐🌈☀️⛅☁️🌧️⛈️🌩️❄️☃️⛄🌪️🌊💫⚡☄️🌙🌛🌜🌚🌕🌖🌗🌘🌑🌒🌓🌔🪐💎🔔🔕🎵🎶💲💱™️©️®️〰️➰➿✔️☑️✅❌❎➕➖➗♾️‼️⁉️❓❔❕❗".map { it.toString() }
            )
        )
    }
}
