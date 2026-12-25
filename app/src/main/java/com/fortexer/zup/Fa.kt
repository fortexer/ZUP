package com.fortexer.zup

/** Persian text helpers (digits, script detection, line wrapping). */
object Fa {

    private val digits = charArrayOf('۰', '۱', '۲', '۳', '۴', '۵', '۶', '۷', '۸', '۹')

    /** Converts ASCII digits to Persian digits. */
    var en = false
    private fun t(fa: String, english: String) = if (en) english else fa
    fun bought(name: String) = t("«$name» خریداری شد", "$name purchased")
    fun of(a: Int, b: Int) = t("$a از $b", "$a of $b")
    val TITLE get() = t("زوپ", "ZUP")
    val LANGUAGE get() = t("زبان", "Language")
    val LANGUAGE_NAME get() = t("فارسی", "English")
    val DAILY get() = t("جایزه روزانه", "Daily gift")
    fun gift(n: Int) = t("$n سکه جایزه گرفتی", "You got $n coins")
    val RECORD_BONUS get() = t("پاداش رکورد", "Record bonus")
    val powerNames get() = if (en) arrayOf("Shield", "Magnet", "Slow time") else arrayOf("سپر", "آهنربا", "زمان کند")

    fun d(s: String): String {
        if (en) return s
        var needs = false
        for (ch in s) if (ch in '0'..'9') { needs = true; break }
        if (!needs) return s
        val sb = StringBuilder(s.length)
        for (ch in s) sb.append(if (ch in '0'..'9') digits[ch - '0'] else ch)
        return sb.toString()
    }

    fun d(n: Int): String = d(n.toString())

    /** True when the text contains Arabic-script characters (so it needs the Persian font, no letter spacing). */
    fun hasArabic(s: String): Boolean {
        for (ch in s) if (ch in '\u0600'..'\u06FF' || ch in '\uFB50'..'\uFEFF') return true
        return false
    }

    /** True when the text contains Persian/Arabic LETTERS (digits alone stay left-to-right). */
    fun hasLetters(s: String): Boolean {
        for (ch in s) if (ch in '\u0600'..'\u065F' || ch in '\u066E'..'\u06D5' || ch in '\uFB50'..'\uFEFF') return true
        return false
    }

    // ---- UI strings ----
    val TAGLINE get() = t("با لمس صفحه جهت توپ را عوض کن، از موانع بگذر و کریستال جمع کن.", "Tap to switch direction, dodge the barriers and collect crystals.")
    val PLAY get() = t("شروع بازی", "Play")
    val SHOP get() = t("فروشگاه", "Shop")
    val SETTINGS get() = t("تنظیمات", "Settings")
    val GUIDE get() = t("راهنمای بازی", "How to play")
    val RECORDS get() = t("امتیازات و رکوردها", "Scores and records")
    val EXIT get() = t("خروج از بازی", "Exit game")
    val MENU_GUIDE get() = t("راهنما", "Guide")
    val MENU_RECORDS get() = t("رکوردها", "Records")
    val MENU_EXIT get() = t("خروج", "Exit")
    val BEST_SCORE get() = t("بهترین امتیاز", "Best score")
    val BEST get() = t("رکورد", "Best")
    val SCORE get() = t("امتیاز", "Score")
    val TAP_TO_FLIP get() = t("برای تغییر جهت لمس کن", "Tap to turn")
    val PAUSED get() = t("توقف بازی", "Paused")
    val RESUME get() = t("ادامه", "Resume")
    val RESTART get() = t("شروع دوباره", "Restart")
    val MENU get() = t("منوی اصلی", "Main menu")
    val GAME_OVER get() = t("بازی تمام شد", "Game over")
    val NEW_RECORD get() = t("رکورد جدید!", "New record!")
    val RETRY get() = t("تلاش دوباره", "Try again")
    val SKINS get() = t("ظاهر توپ", "Balls")
    val TRAILS get() = t("رد حرکت", "Trails")
    val EQUIPPED get() = t("فعال است", "Equipped")
    val UNEQUIP get() = t("غیرفعال کن", "Unequip")
    val EQUIP get() = t("فعال کن", "Equip")
    val NOT_ENOUGH get() = t("سکه کافی نیست", "Not enough coins")
    val SOUND get() = t("افکت‌های صوتی", "Sound effects")
    val MUSIC get() = t("موسیقی", "Music")
    val VIBRATION get() = t("لرزش", "Vibration")
    val FX get() = t("کیفیت جلوه‌ها", "Effects quality")
    val FX_HIGH get() = t("بالا", "High")
    val FX_LOW get() = t("کم", "Low")
    val RESET_SETTINGS get() = t("بازگرداندن تنظیمات", "Reset settings")
    val RESET_SETTINGS_BTN get() = t("بازگردانی", "Reset")
    val ERASE_DATA get() = t("پاک کردن اطلاعات بازی", "Erase game data")
    val ERASE_BTN get() = t("پاک کردن", "Erase")
    val VERSION get() = t("نسخه", "Version")
    val CONFIRM_TITLE get() = t("همه اطلاعات بازی پاک شود؟", "Erase all game data?")
    val CONFIRM_BODY get() = t("سکه‌ها، رکوردها، ظاهرهای خریداری‌شده و تنظیمات از بین می‌رود.", "Coins, records, purchases and settings will be lost.")
    val CANCEL get() = t("انصراف", "Cancel")
    val ERASE_NOW get() = t("پاک کن", "Erase")
    val ERASED get() = t("اطلاعات بازی پاک شد", "Game data erased")
    val SETTINGS_RESET get() = t("تنظیمات به حالت اولیه برگشت", "Settings restored")
    val CRYSTALS get() = t("کریستال", "Crystals")
    val BONUS get() = t("جایزه", "Bonus")
    val GAMES_PLAYED get() = t("تعداد بازی‌ها", "Games played")
    val TOTAL_CRYSTALS get() = t("کریستال‌های جمع‌شده", "Crystals collected")
    val COINS get() = t("سکه‌ها", "Coins")
    val SKINS_OWNED get() = t("ظاهرهای خریداری‌شده", "Balls owned")
    val TRAILS_OWNED get() = t("ردهای خریداری‌شده", "Trails owned")
    val MYKET_COMMENT get() = t("امتیاز و نظر در مایکت", "Rate us on Myket")
    val MYKET_MISSING get() = t("برنامه مایکت روی این دستگاه نصب نیست", "Myket is not installed")
    val MYKET_FAILED get() = t("باز کردن مایکت ممکن نشد", "Could not open Myket")

    val skinNames get() = if (en) arrayOf("Neon Blue", "Violet Core", "Toxic Green", "Solar Gold", "Crimson", "Ice", "Galaxy", "Shadow", "Saturn", "Uranus", "Striped", "Candy", "Night Star", "Violet Star", "Pink Heart", "Ruby Heart", "White Eye", "Monster Eye", "Half Moon", "Fire Half", "Atom", "Black Hole", "Urchin", "Gold Crown", "Bullseye", "Lagoon Target", "Blue Vortex", "Amber Vortex", "Red Bolt", "Forest Bolt", "Purple Orbit", "Aqua Orbit", "Sun Core", "Steel Core", "Pearl Gyro", "Midnight Gyro") else arrayOf("آبی نئونی", "هسته بنفش", "سبز سمی", "طلایی خورشیدی", "سرخ", "یخی", "کهکشان", "سایه",
        "زحل", "اورانوس", "توپ راه‌راه", "آبنبات", "ستاره شب", "ستاره بنفش", "قلب صورتی", "قلب یاقوتی",
        "چشم سفید", "چشم هیولا", "نیمه‌ماه", "نیمه آتشین", "اتم", "سیاهچاله", "خارپشت", "تاج طلایی", "هدف سرخ", "هدف مرداب", "گرداب آبی", "گرداب کهربایی", "آذرخش سرخ", "آذرخش جنگل", "مدار بنفش", "مدار فیروزه‌ای", "هسته خورشید", "هسته فولادی", "ژیروسکوپ مروارید", "ژیروسکوپ نیمه‌شب")
    val trailNames get() = if (en) arrayOf("Classic", "Blue Flame", "Violet", "Electric", "Rainbow", "Plasma", "Starfall", "Bubbles", "Hearts", "Pixels", "Snow", "Confetti", "Sparks", "Twin Laser", "Color Stars", "Sound Wave", "Double Helix", "Spinning Stars", "Triple Beam", "Ripples", "Fire", "Love Wave", "Comet", "Gold Dust") else arrayOf("کلاسیک", "شعله آبی", "رد بنفش", "برقی", "رنگین‌کمان", "پلاسما",
        "ستاره‌باران", "حباب", "قلب‌ها", "پیکسل", "برف", "کاغذرنگی", "جرقه", "دوخط لیزری", "ستاره رنگی", "موج صوتی", "مارپیچ دوگانه", "ستاره چرخان", "سه پرتو", "موجک", "آتش", "موج عشق", "دنباله‌دار", "غبار طلا")
    val themeNames get() = if (en) arrayOf("Neon Night", "Deep Ocean", "Volcano", "Toxic Jungle", "Desert Dusk", "Arctic", "Pink Dream", "Golden Night", "Sakura", "Cyber Lagoon", "Aurora", "Red Planet", "Summer Sea", "Synthwave") else arrayOf("شب نئونی", "اعماق اقیانوس", "سرخ آتشفشان", "جنگل سمی", "غروب کویر", "قطب یخی", "رؤیای صورتی", "شب طلایی", "شکوفه گیلاس", "مرداب سایبری", "شفق قطبی", "سیاره سرخ", "دریای تابستان", "سینث‌ویو")
    fun level(n: Int) = t("مرحله $n", "Level $n")
    fun combo(n: Int) = t("کمبو ×$n", "Combo ×$n")
    val tiers get() = if (en) arrayOf("Common", "Rare", "Epic", "Legendary") else arrayOf("معمولی", "کمیاب", "حماسی", "افسانه‌ای")
    val THEMES get() = t("محیط", "Worlds")
    val THEMES_OWNED get() = t("محیط‌های خریداری‌شده", "Worlds owned")

    val guideTitles get() = if (en) arrayOf("Moving", "Barriers and speed", "Crystals", "Coins and shop", "Pause", "Power-ups") else arrayOf("حرکت توپ", "موانع و سرعت", "کریستال‌ها", "سکه و فروشگاه", "توقف بازی", "قدرت‌ها")
    val guideBodies get() = if (en) arrayOf("The ball moves left and right by itself. Tap to reverse it.", "Slip through the gaps. Hitting a barrier ends the run. Speed rises with your score.", "Each crystal gives 5 points and 3 coins. Chain them quickly for up to 4x points.", "Every 20 points earns a bonus coin. Spend coins on balls, trails and worlds.", "The top-left button pauses. A short countdown follows when you resume.", "Shield saves you from one hit. Magnet pulls crystals. Clock slows time.") else arrayOf(
        "توپ خودکار به چپ و راست می‌رود. با لمس صفحه، جهت حرکتش برعکس می‌شود.",
        "از شکاف بین موانع نئونی عبور کن؛ برخورد با مانع یعنی پایان بازی. هرچه امتیاز بالاتر برود، سرعت بیشتر می‌شود.",
        "هر کریستال ۵ امتیاز و ۳ سکه می‌دهد. کریستال‌ها را پشت‌سرهم بگیر تا امتیازشان تا ۴ برابر شود.",
        "در پایان هر بازی، به‌ازای هر ۲۰ امتیاز یک سکه جایزه می‌گیری. با سکه‌ها در فروشگاه، ظاهر توپ، رد حرکت و محیط بازی را می‌خری.",
        "دکمه بالا سمت چپ بازی را متوقف می‌کند. پس از ادامه دادن، یک شمارش معکوس کوتاه نمایش داده می‌شود.",
        "سپر یک برخورد را خنثی می‌کند. آهنربا کریستال‌ها را می‌کشد. ساعت زمان را کند می‌کند.")
}
