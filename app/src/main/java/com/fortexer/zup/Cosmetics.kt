package com.fortexer.zup

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.Shader
import kotlin.math.sqrt
import kotlin.math.cos
import kotlin.math.sin

/** Ball skins and trail effects: data, prices and all drawing code. */
object Cosmetics {
    const val SKIN_COUNT = 36
    const val TRAIL_COUNT = 24
    const val THEME_COUNT = 14
    val themeNames get() = Fa.themeNames
    val themePrices = intArrayOf(0, 200, 300, 400, 500, 650, 800, 1000, 900, 1000, 1100, 1250, 1400, 1600)
    /** top, bottom, upper glow, lower glow */
    val themes = arrayOf(
        intArrayOf(0x16043A, 0x03030C, 0xB14DFF, 0x00F0FF), intArrayOf(0x032B45, 0x01070F, 0x1E90FF, 0x00FFC8),
        intArrayOf(0x3A0A1E, 0x0C0206, 0xFF2E63, 0xFF9E1B), intArrayOf(0x06301C, 0x010A06, 0x2BFF88, 0xC8FF3A),
        intArrayOf(0x4A1C05, 0x0D0401, 0xFF7A1B, 0xFFD83D), intArrayOf(0x101A3D, 0x02030A, 0x9BD8FF, 0xFFFFFF),
        intArrayOf(0x33063F, 0x08010D, 0xFF4DE1, 0x7A5CFF), intArrayOf(0x141414, 0x000000, 0xFFD83D, 0xB8B8B8),
        intArrayOf(0x3D1030, 0x0B020A, 0xFF9EC7, 0xFFD1DC), intArrayOf(0x00262B, 0x000708, 0x00FFD5, 0x7CFF3A),
        intArrayOf(0x25104F, 0x04020D, 0x3DFFB5, 0xB14DFF), intArrayOf(0x2B0000, 0x050000, 0xFF2B2B, 0xFF7A1B),
        intArrayOf(0x002A5C, 0x000611, 0x00C2FF, 0xFFE94D), intArrayOf(0x1F1147, 0x05030F, 0xFF3DCB, 0x00F0FF))

    val skinNames get() = Fa.skinNames
    val skinPrices = intArrayOf(0, 120, 160, 220, 280, 350, 500, 650,
        300, 340, 380, 420, 460, 500, 540, 580, 700, 760, 820, 880, 940, 1000, 1100, 1200,
        600, 700, 800, 900, 1000, 1100, 1200, 1300, 1400, 1600, 1800, 2000)
    val trailNames get() = Fa.trailNames
    val trailPrices = intArrayOf(0, 150, 220, 320, 450, 600,
        250, 300, 350, 400, 450, 500, 600, 700, 850, 1000,
        500, 650, 800, 950, 1100, 1300, 1500, 1800)

    private val skinCore = intArrayOf(
        0xFF00F0FF.toInt(), 0xFFB14DFF.toInt(), 0xFF7CFF3A.toInt(), 0xFFFFD83D.toInt(),
        0xFFFF2B4D.toInt(), 0xFFBDF4FF.toInt(), 0xFF3B1FA8.toInt(), 0xFF0B0B18.toInt(),
        0xFFE8A33D.toInt(), 0xFF2E7BFF.toInt(), 0xFFF2F2F2.toInt(), 0xFFD7263D.toInt(), 0xFF222A55.toInt(), 0xFF7A1FA2.toInt(), 0xFFFF5FA2.toInt(), 0xFF8E1230.toInt(), 0xFFF4F4F4.toInt(), 0xFFC9F31D.toInt(), 0xFFEDEDED.toInt(), 0xFFFF6B1A.toInt(), 0xFF0F9D8A.toInt(), 0xFF3B3B46.toInt(), 0xFF5B2BD9.toInt(), 0xFFB8860B.toInt(),
        0xFFFF3D7F.toInt(), 0xFF00C2A8.toInt(), 0xFF4361EE.toInt(), 0xFFF77F00.toInt(), 0xFF9D0208.toInt(), 0xFF2D6A4F.toInt(), 0xFF7209B7.toInt(), 0xFF00B4D8.toInt(), 0xFFFFBE0B.toInt(), 0xFF495057.toInt(), 0xFFE5E5E5.toInt(), 0xFF14213D.toInt()
    )
    private val skinGlow = intArrayOf(
        0xFF00F0FF.toInt(), 0xFFB14DFF.toInt(), 0xFF7CFF3A.toInt(), 0xFFFF9E1B.toInt(),
        0xFFFF2B4D.toInt(), 0xFF7FD8FF.toInt(), 0xFF8A4DFF.toInt(), 0xFF6A2BFF.toInt(),
        0xFFE8A33D.toInt(), 0xFF2E7BFF.toInt(), 0xFFF2F2F2.toInt(), 0xFFD7263D.toInt(), 0xFF222A55.toInt(), 0xFF7A1FA2.toInt(), 0xFFFF5FA2.toInt(), 0xFF8E1230.toInt(), 0xFFF4F4F4.toInt(), 0xFFC9F31D.toInt(), 0xFFEDEDED.toInt(), 0xFFFF6B1A.toInt(), 0xFF0F9D8A.toInt(), 0xFF3B3B46.toInt(), 0xFF5B2BD9.toInt(), 0xFFB8860B.toInt(),
        0xFFFF3D7F.toInt(), 0xFF00C2A8.toInt(), 0xFF4361EE.toInt(), 0xFFF77F00.toInt(), 0xFF9D0208.toInt(), 0xFF2D6A4F.toInt(), 0xFF7209B7.toInt(), 0xFF00B4D8.toInt(), 0xFFFFBE0B.toInt(), 0xFF495057.toInt(), 0xFFE5E5E5.toInt(), 0xFF14213D.toInt()
    )

    private val white = 0xFFFFFFFF.toInt()
    private val cyan = 0xFF00F0FF.toInt()
    private val magenta = 0xFFFF2E93.toInt()
    private val violet = 0xFFB14DFF.toInt()
    private val softViolet = 0xFFD9B8FF.toInt()
    private val rainbow = IntArray(24) { Color.HSVToColor(floatArrayOf(it * 15f, 1f, 1f)) }

    private val fp = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val sp = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
    }

    private fun al(color: Int, a: Float): Int {
        val ia = (a.coerceIn(0f, 1f) * 255f).toInt()
        return (color and 0x00FFFFFF) or (ia shl 24)
    }

    private val shade = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        shader = RadialGradient(-35f, -40f, 160f, intArrayOf(0xB0FFFFFF.toInt(), 0x00FFFFFF, 0xB0000000.toInt()),
            floatArrayOf(0f, 0.35f, 1f), Shader.TileMode.CLAMP)
    }
    private val shape = Path()

    /** kind: 0 star, 1 heart, 2 square */
    private fun icon(c: Canvas, kind: Int, x: Float, y: Float, r: Float, color: Int, rot: Float) {
        shape.reset()
        when (kind) {
            0 -> for (i in 0 until 10) {
                val a = i * 0.6283f - 1.5708f
                val d = if (i % 2 == 0) 100f else 45f
                if (i == 0) shape.moveTo(cos(a) * d, sin(a) * d) else shape.lineTo(cos(a) * d, sin(a) * d)
            }
            1 -> {
                shape.moveTo(0f, 80f)
                shape.cubicTo(-160f, -20f, -60f, -130f, 0f, -45f)
                shape.cubicTo(60f, -130f, 160f, -20f, 0f, 80f)
            }
            else -> shape.addRect(-70f, -70f, 70f, 70f, Path.Direction.CW)
        }
        shape.close()
        c.save()
        c.translate(x, y)
        c.rotate(rot)
        c.scale(r / 100f, r / 100f)
        fp.color = color
        c.drawPath(shape, fp)
        c.restore()
    }

    /** Patterns for skins 8..23 (8 patterns, two colourways each). */
    private fun pattern(c: Canvas, p: Int, x: Float, y: Float, r: Float, t: Float) {
        sp.strokeWidth = r * 0.18f
        sp.color = al(white, 0.9f)
        fp.color = al(0xFF0B0B18.toInt(), 0.9f)
        when (p) {
            0 -> { c.save(); c.rotate(-20f, x, y); c.drawOval(x - r * 1.6f, y - r * 0.4f, x + r * 1.6f, y + r * 0.4f, sp); c.restore() }
            1 -> for (i in -1..1) {
                val dx = r * 0.5f * i
                val half = sqrt(r * r - dx * dx) * 0.9f
                c.drawLine(x + dx, y - half, x + dx, y + half, sp)
            }
            2 -> icon(c, 0, x, y, r * 0.75f, al(0xFFFFE94D.toInt(), 1f), t * 60f)
            3 -> icon(c, 1, x, y, r * (0.6f + 0.06f * sin(t * 6f)), al(white, 0.95f), 0f)
            4 -> {
                val look = sin(t * 1.7f) * r * 0.2f
                fp.color = white; c.drawCircle(x, y, r * 0.6f, fp)
                fp.color = 0xFF0B0B18.toInt(); c.drawCircle(x + look, y, r * 0.3f, fp)
            }
            5 -> {
                c.drawArc(x - r, y - r, x + r, y + r, t * 90f, 180f, true, fp)
                fp.color = white; c.drawCircle(x, y, r * 0.3f, fp)
            }
            6 -> for (i in 0 until 3) {
                val a = t * 3f + i * 2.094f
                fp.color = white
                c.drawCircle(x + cos(a) * r * 1.5f, y + sin(a) * r * 1.5f, r * 0.18f, fp)
            }
            else -> for (i in 0 until 10) {
                val a = i * 0.6283f + t
                c.drawLine(x + cos(a) * r, y + sin(a) * r, x + cos(a) * r * 1.45f, y + sin(a) * r * 1.45f, sp)
            }
        }
    }

    /** Patterns for skins 24..35. */
    private fun pattern2(c: Canvas, p: Int, x: Float, y: Float, r: Float, t: Float) {
        sp.strokeWidth = r * 0.16f
        sp.color = al(white, 0.92f)
        fp.color = al(white, 0.92f)
        when (p) {
            0 -> { c.drawCircle(x, y, r * 0.65f, sp); c.drawCircle(x, y, r * 0.22f, fp) }
            1 -> for (i in 0 until 3) c.drawArc(x - r * (0.3f + i * 0.25f), y - r * (0.3f + i * 0.25f), x + r * (0.3f + i * 0.25f), y + r * (0.3f + i * 0.25f), t * 120f + i * 120f, 200f, false, sp)
            2 -> { c.drawLine(x + r * 0.2f, y - r * 0.75f, x - r * 0.3f, y + r * 0.1f, sp); c.drawLine(x - r * 0.3f, y + r * 0.1f, x + r * 0.3f, y - r * 0.1f, sp); c.drawLine(x + r * 0.3f, y - r * 0.1f, x - r * 0.2f, y + r * 0.75f, sp) }
            3 -> for (i in 0 until 6) { val a = i * 1.047f + t; c.drawCircle(x + cos(a) * r * 0.6f, y + sin(a) * r * 0.6f, r * 0.14f, fp) }
            4 -> { icon(c, 2, x, y, r * 0.5f, al(white, 0.9f), t * 90f); icon(c, 2, x, y, r * 0.3f, al(0xFF0B0B18.toInt(), 0.9f), -t * 90f) }
            else -> for (i in 0 until 2) { c.save(); c.rotate(t * 80f + i * 90f, x, y); c.drawOval(x - r * 1.6f, y - r * 0.5f, x + r * 1.6f, y + r * 0.5f, sp); c.restore() }
        }
    }

    fun glowColor(skin: Int): Int = skinGlow[if (skin in 0 until SKIN_COUNT) skin else 0]

    private fun highlight(c: Canvas, x: Float, y: Float, r: Float) {
        fp.color = al(white, 0.85f)
        c.drawCircle(x - r * 0.25f, y - r * 0.25f, r * 0.42f, fp)
    }

    fun drawBall(c: Canvas, skin: Int, x: Float, y: Float, r: Float, t: Float, high: Boolean) {
        val s = if (skin in 0 until SKIN_COUNT) skin else 0
        val glow = skinGlow[s]
        if (high) {
            fp.color = al(glow, 0.08f); c.drawCircle(x, y, r * 2.8f, fp)
            fp.color = al(glow, 0.14f); c.drawCircle(x, y, r * 2.0f, fp)
            fp.color = al(glow, 0.28f); c.drawCircle(x, y, r * 1.5f, fp)
        } else {
            fp.color = al(glow, 0.22f); c.drawCircle(x, y, r * 1.7f, fp)
        }
        fp.color = skinCore[s]
        c.drawCircle(x, y, r, fp)
        when (s) {
            0 -> highlight(c, x, y, r)
            1 -> {
                fp.color = al(0xFFFFD6FF.toInt(), 0.95f)
                c.drawCircle(x, y, r * (0.45f + 0.1f * sin(t * 4f)), fp)
            }
            2 -> {
                sp.strokeWidth = r * 0.3f
                sp.color = al(0xFF1B6B00.toInt(), 0.9f)
                c.drawCircle(x, y, r * 0.62f, sp)
                highlight(c, x, y, r)
            }
            3 -> {
                fp.color = al(0xFFFFF3B0.toInt(), 0.95f)
                c.drawCircle(x, y, r * 0.55f, fp)
                sp.strokeWidth = r * 0.16f
                sp.color = al(0xFFFFD83D.toInt(), 0.9f)
                for (i in 0 until 8) {
                    val a = t * 2f + i * 0.7854f
                    c.drawLine(x + cos(a) * r * 1.25f, y + sin(a) * r * 1.25f, x + cos(a) * r * 1.6f, y + sin(a) * r * 1.6f, sp)
                }
            }
            4 -> {
                fp.color = al(0xFF8A0020.toInt(), 0.85f)
                c.drawCircle(x + r * 0.15f, y + r * 0.15f, r * 0.55f, fp)
                highlight(c, x, y, r)
            }
            5 -> {
                sp.strokeWidth = r * 0.14f
                sp.color = al(white, 0.9f)
                c.drawLine(x - r * 0.7f, y, x + r * 0.7f, y, sp)
                c.drawLine(x, y - r * 0.7f, x, y + r * 0.7f, sp)
                highlight(c, x, y, r)
            }
            6 -> {
                val cols = intArrayOf(white, magenta, cyan)
                for (i in 0 until 3) {
                    val a = t * 2.5f + i * 2.094f
                    fp.color = al(cols[i], 0.95f)
                    c.drawCircle(x + cos(a) * r * 0.55f, y + sin(a) * r * 0.55f, r * 0.2f, fp)
                }
            }
            7 -> {
                sp.strokeWidth = r * 0.28f
                sp.color = al(violet, 0.95f)
                c.drawCircle(x, y, r * 0.86f, sp)
                fp.color = al(violet, 0.7f)
                c.drawCircle(x - r * 0.2f, y - r * 0.2f, r * 0.2f, fp)
            }
        }
        // 3D sphere lighting
        c.save()
        c.translate(x, y)
        c.scale(r / 100f, r / 100f)
        c.drawCircle(0f, 0f, 100f, shade)
        c.restore()
        if (s >= 24) pattern2(c, (s - 24) % 6, x, y, r, t) else if (s >= 8) pattern(c, (s - 8) % 8, x, y, r, t)
    }

    fun trailLife(style: Int): Float = when (style) {
        0 -> 0.28f
        1 -> 0.38f
        2 -> 0.45f
        3 -> 0.30f
        4 -> 0.50f
        5 -> 0.40f
        else -> 0.45f
    }

    fun drawTrail(
        c: Canvas, style: Int, skin: Int, x: Float, y: Float, px: Float, py: Float, hasPrev: Boolean,
        age: Float, idx: Int, r: Float, t: Float, high: Boolean
    ) {
        val k = 1f - age / trailLife(style)
        if (k <= 0f) return
        if (style >= 16) {
            val wave = sin(idx * 0.7f + t * 8f) * r
            fp.color = al(rainbow[(idx * 2) % rainbow.size], k)
            sp.strokeWidth = r * 0.22f * k
            sp.color = fp.color
            when (style) {
                16 -> { c.drawCircle(x + wave, y, r * 0.35f * k, fp); c.drawCircle(x - wave, y, r * 0.35f * k, fp) }
                17 -> if (idx % 3 == 0) icon(c, 0, x + wave, y, r * k, al(white, k), t * 200f)
                18 -> if (hasPrev) for (i in -1..1) { sp.color = al(rainbow[(i + 1) * 8], k); c.drawLine(px + i * r * 0.6f, py, x + i * r * 0.6f, y, sp) }
                19 -> if (idx % 3 == 0) c.drawCircle(x, y, r * (1.6f - k), sp)
                20 -> { fp.color = al(if (idx % 2 == 0) 0xFFFF7A1B.toInt() else 0xFFFFD83D.toInt(), k); c.drawCircle(x + wave * (1f - k), y, r * 0.8f * k, fp) }
                21 -> if (idx % 3 == 0) icon(c, 1, x + wave * 0.6f, y, r * 0.8f * k, fp.color, wave * 10f)
                22 -> if (hasPrev) { sp.strokeWidth = r * 1.8f * k; sp.color = al(glowColor(skin), 0.4f * k); c.drawLine(px, py, x, y, sp); sp.strokeWidth = r * 0.4f * k; sp.color = al(white, k); c.drawLine(px, py, x, y, sp) }
                else -> if (idx % 2 == 0) icon(c, 2, x + wave, y, r * 0.5f * k, al(0xFFFFE94D.toInt(), k), 45f)
            }
            return
        }
        if (style >= 6) {
            if (idx % 2 != 0 && style != 13) return
            val wob = sin(idx * 2.3f + t * 6f) * r * 0.6f
            val a = al(rainbow[(idx * 5) % rainbow.size], k)
            when (style) {
                6 -> icon(c, 0, x, y + wob, r * k, al(0xFFFFE94D.toInt(), k), idx * 20f)
                7 -> { sp.strokeWidth = r * 0.15f; sp.color = al(0xFFBDF4FF.toInt(), k); c.drawCircle(x, y + wob, r * (1.2f - 0.7f * k), sp) }
                8 -> icon(c, 1, x, y + wob, r * k, al(0xFFFF4D7A.toInt(), k), 0f)
                9 -> icon(c, 2, x, y, r * 0.8f * k, al(cyan, k), idx * 15f + t * 90f)
                10 -> { fp.color = al(white, k); c.drawCircle(x + wob, y + wob, r * 0.3f * k + r * 0.1f, fp) }
                11 -> icon(c, 2, x + wob, y - wob, r * 0.45f, a, idx * 40f + t * 200f)
                12 -> for (i in -1..1) { fp.color = al(0xFFFFB02E.toInt(), k); c.drawCircle(x, y + i * r * 1.6f * (1f - k), r * 0.25f * k, fp) }
                13 -> if (hasPrev) for (i in -1..1 step 2) {
                    sp.strokeWidth = r * 0.35f * k
                    sp.color = al(if (i < 0) cyan else magenta, k)
                    c.drawLine(px, py + i * r * 0.7f, x, y + i * r * 0.7f, sp)
                }
                14 -> icon(c, 0, x, y + wob, r * 0.9f * k, a, t * 120f)
                else -> { sp.strokeWidth = r * 0.3f * k; sp.color = al(glowColor(skin), k); c.drawCircle(x, y, r * (0.4f + 1.2f * (1f - k)), sp) }
            }
            return
        }
        when (style) {
            1 -> {
                val col = if (k > 0.66f) 0xFFD6F6FF.toInt() else if (k > 0.33f) 0xFF00F0FF.toInt() else 0xFF2A5BFF.toInt()
                val yy = y - (1f - k) * r * 1.8f + sin(idx * 1.7f + t * 20f) * r * 0.25f
                fp.color = al(col, 0.6f * k + 0.1f)
                c.drawCircle(x, yy, r * (0.35f + 0.75f * k), fp)
                if (high) {
                    fp.color = al(0xFF2A5BFF.toInt(), 0.18f * k)
                    c.drawCircle(x, yy, r * 1.5f * k, fp)
                }
            }
            2 -> {
                if (hasPrev) {
                    sp.strokeWidth = r * 1.4f * k
                    sp.color = al(violet, 0.5f * k)
                    c.drawLine(px, py, x, y, sp)
                }
                fp.color = al(softViolet, 0.35f * k)
                c.drawCircle(x, y, r * 0.5f * k, fp)
            }
            3 -> {
                if (hasPrev) {
                    val j = sin(idx * 12.9898f + t * 40f) * r * 1.3f
                    val jp = sin((idx - 1) * 12.9898f + t * 40f) * r * 1.3f
                    sp.strokeWidth = r * 0.55f
                    sp.color = al(cyan, 0.35f * k)
                    c.drawLine(px, py + jp, x, y + j, sp)
                    sp.strokeWidth = r * 0.22f
                    sp.color = al(white, k)
                    c.drawLine(px, py + jp, x, y + j, sp)
                }
            }
            4 -> {
                val col = rainbow[(idx + (t * 20f).toInt()) % rainbow.size]
                if (hasPrev) {
                    sp.strokeWidth = r * 1.2f * k
                    sp.color = al(col, 0.85f * k)
                    c.drawLine(px, py, x, y, sp)
                } else {
                    fp.color = al(col, 0.85f * k)
                    c.drawCircle(x, y, r * 0.6f * k, fp)
                }
            }
            5 -> {
                val rad = r * (0.5f + 0.6f * k) * (1f + 0.25f * sin(idx * 0.9f + t * 12f))
                val col = if (idx % 2 == 0) magenta else cyan
                if (high) {
                    fp.color = al(col, 0.15f * k)
                    c.drawCircle(x, y, rad * 1.8f, fp)
                }
                fp.color = al(col, 0.55f * k)
                c.drawCircle(x, y, rad, fp)
            }
            else -> {
                fp.color = al(glowColor(skin), 0.35f * k)
                c.drawCircle(x, y, r * (0.4f + 0.6f * k), fp)
            }
        }
    }

    /** Animated ball + trail used by the shop cards. */
    fun drawPreview(c: Canvas, skin: Int, trail: Int, cx: Float, cy: Float, halfW: Float, r: Float, t: Float, high: Boolean) {
        val life = trailLife(trail)
        val n = 18
        var px = cx
        for (i in n downTo 1) {
            val age = life * i / n
            val x = cx + halfW * sin((t - age) * 2.4f)
            drawTrail(c, trail, skin, x, cy, px, cy, i < n, age, n - i, r, t, high)
            px = x
        }
        drawBall(c, skin, cx + halfW * sin(t * 2.4f), cy, r, t, high)
    }
}
