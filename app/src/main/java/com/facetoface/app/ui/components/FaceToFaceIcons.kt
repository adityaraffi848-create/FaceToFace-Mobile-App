package com.facetoface.app.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Lucide-faithful 24x24 vector icons with 2dp stroke width, round caps and joins,
 * matching the Design System specification: "Icons Lucide 24 / 2px stroke".
 */
object F2FIcons {

    private fun lucideIcon(
        name: String,
        block: androidx.compose.ui.graphics.vector.ImageVector.Builder.() -> Unit
    ): ImageVector = ImageVector.Builder(
        name = name,
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f
    ).apply(block).build()

    private fun androidx.compose.ui.graphics.vector.ImageVector.Builder.strokePath(
        strokeWidth: Float = 2f,
        block: androidx.compose.ui.graphics.vector.PathBuilder.() -> Unit
    ) {
        path(
            fill = null,
            stroke = SolidColor(Color.Black),
            strokeLineWidth = strokeWidth,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            pathFillType = PathFillType.NonZero,
            pathBuilder = block
        )
    }

    val ChevronLeft: ImageVector by lazy {
        lucideIcon("ChevronLeft") {
            strokePath {
                moveTo(15f, 18f)
                lineTo(9f, 12f)
                lineTo(15f, 6f)
            }
        }
    }

    val ChevronRight: ImageVector by lazy {
        lucideIcon("ChevronRight") {
            strokePath {
                moveTo(9f, 18f)
                lineTo(15f, 12f)
                lineTo(9f, 6f)
            }
        }
    }

    val Home: ImageVector by lazy {
        lucideIcon("Home") {
            strokePath {
                moveTo(3f, 9f)
                lineTo(12f, 2f)
                lineTo(21f, 9f)
                verticalLineTo(20f)
                arcTo(2f, 2f, 0f, false, true, 19f, 22f)
                horizontalLineTo(5f)
                arcTo(2f, 2f, 0f, false, true, 3f, 20f)
                close()
            }
            strokePath {
                moveTo(9f, 22f)
                verticalLineTo(12f)
                horizontalLineTo(15f)
                verticalLineTo(22f)
            }
        }
    }

    val Search: ImageVector by lazy {
        lucideIcon("Search") {
            strokePath {
                moveTo(19f, 11f)
                arcTo(8f, 8f, 0f, true, true, 3f, 11f)
                arcTo(8f, 8f, 0f, true, true, 19f, 11f)
            }
            strokePath {
                moveTo(21f, 21f)
                lineTo(16.65f, 16.65f)
            }
        }
    }

    val Plus: ImageVector by lazy {
        lucideIcon("Plus") {
            strokePath {
                moveTo(12f, 5f)
                verticalLineTo(19f)
            }
            strokePath {
                moveTo(5f, 12f)
                horizontalLineTo(19f)
            }
        }
    }

    val Bell: ImageVector by lazy {
        lucideIcon("Bell") {
            strokePath {
                moveTo(6f, 8f)
                arcTo(6f, 6f, 0f, false, true, 18f, 8f)
                curveTo(18f, 15f, 21f, 17f, 21f, 17f)
                horizontalLineTo(3f)
                reflectiveCurveTo(6f, 15f, 6f, 8f)
            }
            strokePath {
                moveTo(10.3f, 21f)
                arcTo(1.94f, 1.94f, 0f, false, false, 13.7f, 21f)
            }
        }
    }

    val User: ImageVector by lazy {
        lucideIcon("User") {
            strokePath {
                moveTo(19f, 21f)
                verticalLineTo(19f)
                arcTo(4f, 4f, 0f, false, false, 15f, 15f)
                horizontalLineTo(9f)
                arcTo(4f, 4f, 0f, false, false, 5f, 19f)
                verticalLineTo(21f)
            }
            strokePath {
                moveTo(16f, 7f)
                arcTo(4f, 4f, 0f, true, true, 8f, 7f)
                arcTo(4f, 4f, 0f, true, true, 16f, 7f)
            }
        }
    }

    val Heart: ImageVector by lazy {
        lucideIcon("Heart") {
            strokePath {
                moveTo(19f, 14f)
                curveTo(20.49f, 12.54f, 22f, 10.79f, 22f, 8.5f)
                arcTo(5.5f, 5.5f, 0f, false, false, 16.5f, 3f)
                curveTo(14.74f, 3f, 13.5f, 3.5f, 12f, 5f)
                curveTo(10.5f, 3.5f, 9.26f, 3f, 7.5f, 3f)
                arcTo(5.5f, 5.5f, 0f, false, false, 2f, 8.5f)
                curveTo(2f, 10.8f, 3.5f, 12.55f, 5f, 14f)
                lineTo(12f, 21f)
                close()
            }
        }
    }

    val Send: ImageVector by lazy {
        lucideIcon("Send") {
            strokePath {
                moveTo(22f, 2f)
                lineTo(11f, 13f)
            }
            strokePath {
                moveTo(22f, 2f)
                lineTo(15f, 22f)
                lineTo(11f, 13f)
                lineTo(2f, 9f)
                close()
            }
        }
    }

    val MessageCircle: ImageVector by lazy {
        lucideIcon("MessageCircle") {
            strokePath {
                moveTo(7.9f, 20f)
                arcTo(9f, 9f, 0f, true, false, 4f, 16.1f)
                lineTo(2f, 22f)
                close()
            }
        }
    }

    val Bookmark: ImageVector by lazy {
        lucideIcon("Bookmark") {
            strokePath {
                moveTo(19f, 21f)
                lineTo(12f, 17f)
                lineTo(5f, 21f)
                verticalLineTo(5f)
                arcTo(2f, 2f, 0f, false, true, 7f, 3f)
                horizontalLineTo(17f)
                arcTo(2f, 2f, 0f, false, true, 19f, 5f)
                close()
            }
        }
    }

    val MoreHorizontal: ImageVector by lazy {
        lucideIcon("MoreHorizontal") {
            strokePath {
                moveTo(12f, 12f)
                arcTo(1f, 1f, 0f, true, true, 11.99f, 12f)
            }
            strokePath {
                moveTo(19f, 12f)
                arcTo(1f, 1f, 0f, true, true, 18.99f, 12f)
            }
            strokePath {
                moveTo(5f, 12f)
                arcTo(1f, 1f, 0f, true, true, 4.99f, 12f)
            }
        }
    }

    val Lock: ImageVector by lazy {
        lucideIcon("Lock") {
            strokePath {
                moveTo(5f, 11f)
                horizontalLineTo(19f)
                arcTo(2f, 2f, 0f, false, true, 21f, 13f)
                verticalLineTo(20f)
                arcTo(2f, 2f, 0f, false, true, 19f, 22f)
                horizontalLineTo(5f)
                arcTo(2f, 2f, 0f, false, true, 3f, 20f)
                verticalLineTo(13f)
                arcTo(2f, 2f, 0f, false, true, 5f, 11f)
                close()
            }
            strokePath {
                moveTo(7f, 11f)
                verticalLineTo(7f)
                arcTo(5f, 5f, 0f, false, true, 17f, 7f)
                verticalLineTo(11f)
            }
        }
    }

    val MapPin: ImageVector by lazy {
        lucideIcon("MapPin") {
            strokePath {
                moveTo(20f, 10f)
                curveTo(20f, 16f, 12f, 22f, 12f, 22f)
                reflectiveCurveTo(4f, 16f, 4f, 10f)
                arcTo(8f, 8f, 0f, true, true, 20f, 10f)
                close()
            }
            strokePath {
                moveTo(15f, 10f)
                arcTo(3f, 3f, 0f, true, true, 9f, 10f)
                arcTo(3f, 3f, 0f, true, true, 15f, 10f)
            }
        }
    }

    val Hash: ImageVector by lazy {
        lucideIcon("Hash") {
            strokePath {
                moveTo(4f, 9f)
                horizontalLineTo(20f)
            }
            strokePath {
                moveTo(4f, 15f)
                horizontalLineTo(20f)
            }
            strokePath {
                moveTo(10f, 3f)
                lineTo(8f, 21f)
            }
            strokePath {
                moveTo(16f, 3f)
                lineTo(14f, 21f)
            }
        }
    }

    val Users: ImageVector by lazy {
        lucideIcon("Users") {
            strokePath {
                moveTo(16f, 21f)
                verticalLineTo(19f)
                arcTo(4f, 4f, 0f, false, false, 12f, 15f)
                horizontalLineTo(6f)
                arcTo(4f, 4f, 0f, false, false, 2f, 19f)
                verticalLineTo(21f)
            }
            strokePath {
                moveTo(13f, 7f)
                arcTo(4f, 4f, 0f, true, true, 5f, 7f)
                arcTo(4f, 4f, 0f, true, true, 13f, 7f)
            }
            strokePath {
                moveTo(22f, 21f)
                verticalLineTo(19f)
                arcTo(4f, 4f, 0f, false, false, 19f, 15.13f)
            }
            strokePath {
                moveTo(16f, 3.13f)
                arcTo(4f, 4f, 0f, false, true, 16f, 10.87f)
            }
        }
    }

    val Ban: ImageVector by lazy {
        lucideIcon("Ban") {
            strokePath {
                moveTo(22f, 12f)
                arcTo(10f, 10f, 0f, true, true, 2f, 12f)
                arcTo(10f, 10f, 0f, true, true, 22f, 12f)
            }
            strokePath {
                moveTo(4.93f, 4.93f)
                lineTo(19.07f, 19.07f)
            }
        }
    }

    val Shield: ImageVector by lazy {
        lucideIcon("Shield") {
            strokePath {
                moveTo(20f, 13f)
                curveTo(20f, 18f, 16.5f, 20.5f, 12.34f, 21.95f)
                arcTo(1f, 1f, 0f, false, true, 11.66f, 21.95f)
                curveTo(7.5f, 20.5f, 4f, 18f, 4f, 13f)
                verticalLineTo(6f)
                arcTo(1f, 1f, 0f, false, true, 5f, 5f)
                curveTo(7f, 5f, 9.5f, 3.8f, 11.24f, 2.28f)
                arcTo(1.18f, 1.18f, 0f, false, true, 12.76f, 2.28f)
                curveTo(14.51f, 3.81f, 17f, 5f, 19f, 5f)
                arcTo(1f, 1f, 0f, false, true, 20f, 6f)
                close()
            }
        }
    }

    val HelpCircle: ImageVector by lazy {
        lucideIcon("HelpCircle") {
            strokePath {
                moveTo(22f, 12f)
                arcTo(10f, 10f, 0f, true, true, 2f, 12f)
                arcTo(10f, 10f, 0f, true, true, 22f, 12f)
            }
            strokePath {
                moveTo(9.09f, 9f)
                arcTo(3f, 3f, 0f, false, true, 14.92f, 10f)
                curveTo(14.92f, 12f, 11.92f, 13f, 11.92f, 13f)
            }
            strokePath {
                moveTo(12f, 17f)
                horizontalLineTo(12.01f)
            }
        }
    }

    val LogOut: ImageVector by lazy {
        lucideIcon("LogOut") {
            strokePath {
                moveTo(9f, 21f)
                horizontalLineTo(5f)
                arcTo(2f, 2f, 0f, false, true, 3f, 19f)
                verticalLineTo(5f)
                arcTo(2f, 2f, 0f, false, true, 5f, 3f)
                horizontalLineTo(9f)
            }
            strokePath {
                moveTo(16f, 17f)
                lineTo(21f, 12f)
                lineTo(16f, 7f)
            }
            strokePath {
                moveTo(21f, 12f)
                horizontalLineTo(9f)
            }
        }
    }

    val Sparkles: ImageVector by lazy {
        lucideIcon("Sparkles") {
            strokePath {
                moveTo(12f, 3f)
                verticalLineTo(6f)
            }
            strokePath {
                moveTo(12f, 18f)
                verticalLineTo(21f)
            }
            strokePath {
                moveTo(3f, 12f)
                horizontalLineTo(6f)
            }
            strokePath {
                moveTo(18f, 12f)
                horizontalLineTo(21f)
            }
            strokePath {
                moveTo(12f, 12f)
                arcTo(1.5f, 1.5f, 0f, true, true, 11.99f, 12f)
            }
        }
    }

    val LayoutGrid: ImageVector by lazy {
        lucideIcon("LayoutGrid") {
            strokePath {
                moveTo(14f, 4f)
                lineTo(10f, 12f)
                lineTo(16f, 12f)
                lineTo(12f, 20f)
            }
            strokePath {
                moveTo(4f, 18f)
                lineTo(9f, 13f)
            }
        }
    }
}
