package app.lawnchair.lawnicons.ui.theme.icon

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val LawnIcons.ApplyIcons: ImageVector
    get() {
        if (_ApplyIcons != null) {
            return _ApplyIcons!!
        }
        _ApplyIcons = ImageVector.Builder(
            name = "ApplyIcons",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(200f, 520f)
                quadTo(167f, 520f, 143.5f, 496.5f)
                quadTo(120f, 473f, 120f, 440f)
                lineTo(120f, 200f)
                quadTo(120f, 167f, 143.5f, 143.5f)
                quadTo(167f, 120f, 200f, 120f)
                lineTo(440f, 120f)
                quadTo(473f, 120f, 496.5f, 143.5f)
                quadTo(520f, 167f, 520f, 200f)
                lineTo(520f, 440f)
                quadTo(520f, 473f, 496.5f, 496.5f)
                quadTo(473f, 520f, 440f, 520f)
                lineTo(200f, 520f)
                close()
                moveTo(200f, 840f)
                quadTo(167f, 840f, 143.5f, 816.5f)
                quadTo(120f, 793f, 120f, 760f)
                lineTo(120f, 600f)
                quadTo(120f, 567f, 143.5f, 543.5f)
                quadTo(167f, 520f, 200f, 520f)
                lineTo(440f, 520f)
                quadTo(473f, 520f, 496.5f, 543.5f)
                quadTo(520f, 567f, 520f, 600f)
                lineTo(520f, 760f)
                quadTo(520f, 793f, 496.5f, 816.5f)
                quadTo(473f, 840f, 440f, 840f)
                lineTo(200f, 840f)
                close()
                moveTo(680f, 480f)
                lineTo(640f, 480f)
                lineTo(640f, 360f)
                lineTo(520f, 360f)
                lineTo(520f, 320f)
                lineTo(640f, 320f)
                lineTo(640f, 200f)
                lineTo(680f, 200f)
                lineTo(680f, 320f)
                lineTo(800f, 320f)
                lineTo(800f, 360f)
                lineTo(680f, 360f)
                lineTo(680f, 480f)
                close()
                moveTo(600f, 840f)
                quadTo(567f, 840f, 543.5f, 816.5f)
                quadTo(520f, 793f, 520f, 760f)
                lineTo(520f, 600f)
                quadTo(520f, 567f, 543.5f, 543.5f)
                quadTo(567f, 520f, 600f, 520f)
                lineTo(760f, 520f)
                quadTo(793f, 520f, 816.5f, 543.5f)
                quadTo(840f, 567f, 840f, 600f)
                lineTo(840f, 760f)
                quadTo(840f, 793f, 816.5f, 816.5f)
                quadTo(793f, 840f, 760f, 840f)
                lineTo(600f, 840f)
                close()
            }
        }.build()

        return _ApplyIcons!!
    }

@Suppress("ObjectPropertyName")
private var _ApplyIcons: ImageVector? = null
