package com.fortexer.zup

import android.content.Context
import kotlin.math.max
import kotlin.math.min

/** All player data lives here (SharedPreferences, fully local/offline). */
class Store(context: Context) {

    private val p = context.applicationContext.getSharedPreferences("zup_prefs", Context.MODE_PRIVATE)

    var best = 0
        private set
    var coins = 0
        private set
    var skin = 0
        private set
    var trail = 0
        private set
    var sound = true
        private set
    var music = true
        private set
    var vibration = true
        private set
    var fxHigh = true
        private set

    var gamesPlayed = 0
        private set
    var totalCrystals = 0
        private set

    var theme = 0
        private set
    var english = false
        private set

    fun setLanguage(v: Boolean) { english = v; Fa.en = v; p.edit().putBoolean("english", v).apply() }

    private fun today(): Long {
        val now = System.currentTimeMillis()
        return (now + java.util.TimeZone.getDefault().getOffset(now)) / 86_400_000L
    }

    fun dailyReady() = today() > p.getLong("dailyDay", 0L)

    /** Returns the coins granted; consecutive days pay more (50..200). */
    fun claimDaily(): Int {
        if (!dailyReady()) return 0
        val day = today()
        val streak = if (day - p.getLong("dailyDay", 0L) == 1L) p.getInt("streak", 0) + 1 else 1
        val reward = min(200, 25 + 25 * min(streak, 7))
        p.edit().putLong("dailyDay", day).putInt("streak", streak).apply()
        addCoins(reward)
        return reward
    }

    private val ownedThemes = HashSet<Int>()
    private val ownedSkins = HashSet<Int>()
    private val ownedTrails = HashSet<Int>()

    init {
        load()
    }

    private fun parse(s: String?, into: HashSet<Int>) {
        into.clear()
        into.add(0)
        if (s.isNullOrEmpty()) return
        for (part in s.split(",")) {
            val v = part.trim().toIntOrNull()
            if (v != null && v >= 0) into.add(v)
        }
    }

    private fun join(s: Set<Int>): String = s.joinToString(",")

    private fun load() {
        best = max(0, p.getInt("best", 0))
        coins = max(0, p.getInt("coins", 0))
        parse(p.getString("ownedSkins", null), ownedSkins)
        parse(p.getString("ownedTrails", null), ownedTrails)
        skin = p.getInt("skin", 0)
        if (skin < 0 || skin >= Cosmetics.SKIN_COUNT || !ownedSkins.contains(skin)) skin = 0
        trail = p.getInt("trail", 0)
        if (trail < 0 || trail >= Cosmetics.TRAIL_COUNT || !ownedTrails.contains(trail)) trail = 0
        parse(p.getString("ownedThemes", null), ownedThemes)
        theme = p.getInt("theme", 0)
        if (theme !in 0 until Cosmetics.THEME_COUNT || theme !in ownedThemes) theme = 0
        english = p.getBoolean("english", false)
        Fa.en = english
        sound = p.getBoolean("sound", true)
        music = p.getBoolean("music", true)
        vibration = p.getBoolean("vibration", true)
        fxHigh = p.getBoolean("fxHigh", true)
        gamesPlayed = max(0, p.getInt("gamesPlayed", 0))
        totalCrystals = max(0, p.getInt("totalCrystals", 0))
    }

    fun ownedSkinCount() = ownedSkins.size
    fun ownedTrailCount() = ownedTrails.size

    /** Called once per finished run. */
    fun recordRun(crystals: Int) {
        gamesPlayed = min(999_999, gamesPlayed + 1)
        totalCrystals = min(9_999_999, totalCrystals + max(0, crystals))
        p.edit().putInt("gamesPlayed", gamesPlayed).putInt("totalCrystals", totalCrystals).apply()
    }

    /** Restores only the settings (sound, music, vibration, effects) — coins, records and skins stay. */
    fun resetSettings() {
        sound = true; music = true; vibration = true; fxHigh = true
        p.edit().putBoolean("sound", true).putBoolean("music", true)
            .putBoolean("vibration", true).putBoolean("fxHigh", true).apply()
    }

    fun setBest(v: Int) {
        best = max(0, v)
        p.edit().putInt("best", best).apply()
    }

    fun addCoins(n: Int) {
        if (n <= 0) return
        coins = min(999_999, coins + n)
        p.edit().putInt("coins", coins).apply()
    }

    fun ownsSkin(i: Int) = ownedSkins.contains(i)
    fun ownsTrail(i: Int) = ownedTrails.contains(i)

    fun buySkin(i: Int): Boolean {
        if (i < 0 || i >= Cosmetics.SKIN_COUNT) return false
        if (ownedSkins.contains(i)) return true
        val price = Cosmetics.skinPrices[i]
        if (coins < price) return false
        coins -= price
        ownedSkins.add(i)
        p.edit().putInt("coins", coins).putString("ownedSkins", join(ownedSkins)).apply()
        return true
    }

    fun buyTrail(i: Int): Boolean {
        if (i < 0 || i >= Cosmetics.TRAIL_COUNT) return false
        if (ownedTrails.contains(i)) return true
        val price = Cosmetics.trailPrices[i]
        if (coins < price) return false
        coins -= price
        ownedTrails.add(i)
        p.edit().putInt("coins", coins).putString("ownedTrails", join(ownedTrails)).apply()
        return true
    }

    fun equipSkin(i: Int) {
        if (!ownedSkins.contains(i)) return
        skin = i
        p.edit().putInt("skin", i).apply()
    }

    fun equipTrail(i: Int) {
        if (!ownedTrails.contains(i)) return
        trail = i
        p.edit().putInt("trail", i).apply()
    }

    fun ownsTheme(i: Int) = i in ownedThemes
    fun ownedThemeCount() = ownedThemes.size

    fun buyTheme(i: Int): Boolean {
        if (i !in 0 until Cosmetics.THEME_COUNT) return false
        if (i in ownedThemes) return true
        val price = Cosmetics.themePrices[i]
        if (coins < price) return false
        coins -= price
        ownedThemes.add(i)
        p.edit().putInt("coins", coins).putString("ownedThemes", join(ownedThemes)).apply()
        return true
    }

    fun equipTheme(i: Int) {
        if (i !in ownedThemes) return
        theme = i
        p.edit().putInt("theme", i).apply()
    }

    fun setSound(v: Boolean) { sound = v; p.edit().putBoolean("sound", v).apply() }
    fun setMusic(v: Boolean) { music = v; p.edit().putBoolean("music", v).apply() }
    fun setVibration(v: Boolean) { vibration = v; p.edit().putBoolean("vibration", v).apply() }
    fun setFx(v: Boolean) { fxHigh = v; p.edit().putBoolean("fxHigh", v).apply() }

    fun resetAll() {
        // keep the language and today's gift so erasing cannot be used to claim it twice
        val lang = english
        val day = p.getLong("dailyDay", 0L)
        p.edit().clear().putBoolean("english", lang).putLong("dailyDay", day).apply()
        load()
    }
}
