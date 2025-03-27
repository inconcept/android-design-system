package com.inconceptlabs.designsystem.modifiers

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode
import androidx.compose.ui.node.DelegatingNode
import androidx.compose.ui.node.ModifierNodeElement
import androidx.compose.ui.node.ObserverModifierNode
import androidx.compose.ui.node.currentValueOf
import androidx.compose.ui.node.observeReads
import androidx.compose.ui.platform.InspectorInfo
import androidx.compose.ui.platform.LocalFocusManager

/**
 * Modifier that clears focus when a tap or
 * vertical drag gesture is detected.
 */
fun Modifier.clearFocusOnGesture(): Modifier {
    return this then ClearFocusElement()
}

fun Modifier.clearFocusOnGesture2(): Modifier {
    return this.composed {
        val focusManager = LocalFocusManager.current

        pointerInput(Unit) {
            detectVerticalDragGestures { _, _ ->
                focusManager.clearFocus()
            }
        }.pointerInput(Unit) {
            detectTapGestures {
                focusManager.clearFocus()
            }
        }
    }
}

private class ClearFocusElement : ModifierNodeElement<ClearFocusNode>() {

    override fun create(): ClearFocusNode {
        return ClearFocusNode()
    }

    override fun update(node: ClearFocusNode) = Unit

    override fun equals(other: Any?): Boolean {
        return other is ClearFocusElement
    }

    override fun hashCode(): Int {
        return ClearFocusElement::class.hashCode()
    }

    override fun InspectorInfo.inspectableProperties() {
        name = "ClearFocusOnGesture"
    }
}

private class ClearFocusNode : DelegatingNode(),
    CompositionLocalConsumerModifierNode,
    ObserverModifierNode {

    private var focusManager: FocusManager? = null

    override fun onAttach() {
        onObservedReadsChanged()
    }

    override fun onDetach() {
        focusManager = null
    }

    override fun onObservedReadsChanged() {
        observeReads {
            focusManager = currentValueOf(LocalFocusManager)

            Modifier
                .pointerInput(Unit) {
                    detectVerticalDragGestures { _, _ ->
                        focusManager?.clearFocus()
                    }
                }
                .pointerInput(Unit) {
                    detectTapGestures {
                        focusManager?.clearFocus()
                    }
                }
        }
    }
}