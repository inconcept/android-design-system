package com.inconceptlabs.designsystem.modifiers

import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.node.DrawModifierNode
import androidx.compose.ui.node.ModifierNodeElement
import androidx.compose.ui.platform.InspectorInfo
import androidx.compose.ui.unit.Dp

/**
 * Modifier that draws a dashed border around the layout.
 *
 * @param color The color of the border.
 * @param cornerRadius The corner radius of the border.
 * @param strokeWidth The width of the border.
 * @param dashWidth The width of the dashes.
 * @param dashGap The gap between the dashes.
 */
fun Modifier.dashedBorder(
    color: Color,
    cornerRadius: Dp,
    strokeWidth: Dp,
    dashWidth: Dp,
    dashGap: Dp = dashWidth,
): Modifier {
    return this then DashedBorderElement(
        color = color,
        cornerRadius = cornerRadius,
        strokeWidth = strokeWidth,
        dashWidth = dashWidth,
        dashGap = dashGap,
    )
}

data class DashedBorderElement(
    private val color: Color,
    private val cornerRadius: Dp,
    private val strokeWidth: Dp,
    private val dashWidth: Dp,
    private val dashGap: Dp,
) : ModifierNodeElement<DashedBorderNode>() {

    override fun create(): DashedBorderNode {
        return DashedBorderNode(
            color = color,
            cornerRadius = cornerRadius,
            strokeWidth = strokeWidth,
            dashWidth = dashWidth,
            dashGap = dashGap,
        )
    }

    override fun update(node: DashedBorderNode) {
        node.color = color
        node.cornerRadius = cornerRadius
        node.strokeWidth = strokeWidth
        node.dashWidth = dashWidth
        node.dashGap = dashGap
    }

    override fun InspectorInfo.inspectableProperties() {
        name = this::class.simpleName
        properties["color"] = color
        properties["cornerRadius"] = cornerRadius
        properties["strokeWidth"] = strokeWidth
        properties["dashWidth"] = dashWidth
        properties["dashGap"] = dashGap
    }
}

class DashedBorderNode(
    var color: Color,
    var cornerRadius: Dp,
    var strokeWidth: Dp,
    var dashWidth: Dp,
    var dashGap: Dp,
) : Modifier.Node(), DrawModifierNode {

    override fun ContentDrawScope.draw() {
        drawContent()

        drawRoundRect(
            color = color,
            cornerRadius = CornerRadius(
                x = cornerRadius.toPx()
            ),
            style = Stroke(
                width = strokeWidth.toPx(),
                pathEffect = PathEffect.dashPathEffect(
                    intervals = floatArrayOf(
                        dashWidth.toPx(),
                        dashGap.toPx()
                    ),
                )
            )
        )
    }
}