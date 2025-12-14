package com.example.chattask.ui.theme

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Object to hold all dimension values used in the application.
 * This provides a centralized and organized way to manage spacing,
 * sizes, and font sizes, making the UI more consistent and adaptable.
 */
object Dimens {

    /**
     * Standardized padding values.
     */
    object Padding {
        val extraSmall: Dp = 2.dp
        val small: Dp = 4.dp
        val medium: Dp = 8.dp
        val large: Dp = 12.dp
        val extraLarge: Dp = 16.dp
        val extraLarge2: Dp = 32.dp
        val extraLarge3: Dp = 52.dp
    }

    /**
     * Standardized icon sizes.
     */
    object IconSize {
        val small: Dp = 20.dp
        val medium: Dp = 22.dp
        val large: Dp = 24.dp
        val extraLarge: Dp = 26.dp
        val extraLarge2: Dp = 36.dp
        val extraLarge3: Dp = 48.dp
    }

    /**
     * Standardized font sizes.
     */
    object FontSize {
        val small: TextUnit = 10.sp
        val medium: TextUnit = 11.sp
        val large: TextUnit = 15.sp
        val extraLarge: TextUnit = 16.sp
        val extraLarge2: TextUnit = 17.sp
    }

    /**
     * Dimensions related to specific UI components or general measurements.
     */
    object ComponentSize {
        val textFieldHeight: Dp = 36.dp
        val textFieldCornerRadius: Dp = 10.dp
        val dividerThickness: Dp = 0.5.dp
        val chatItemRowHeight: Dp = 10.dp
        val bubbleCornerRadius: Dp = 18.dp
        val reactionHeight: Dp = 70.dp
        val menuItemHeight: Dp = 50.dp
        val menuSpacing: Dp = 10.dp
        val menuSpacing2: Dp = 50.dp
        val topBarHeight: Dp = 56.dp
        val shadowElevation: Dp = 1.dp
        val bubbleMaxWidthFactor: Float = 0.75f
        val reactionOffsetY: Dp = (-10).dp
        val reactionBorderThickness: Dp = 1.dp
        val reactionsRowCornerRadius: Dp = 40.dp
        val actionListWidth: Dp = 250.dp
        val actionListCornerRadius: Dp = 14.dp
        val menuDividerThickness: Dp = 0.5.dp
        val galleryGridMinSize: Dp = 128.dp
        val galleryGridHeight: Dp = 300.dp
        val galleryItemHeight: Dp = 128.dp
        val cameraCaptureButtonSize: Dp = 100.dp
        val cameraCaptureButtonBorderSize: Dp = 1.dp
    }

    /**
     * Dimensions specific to the Top Bar component.
     */
    object TopBar {
        val horizontalPadding: Dp = 8.dp
        val iconSize: Dp = 20.dp
        val avatarSize: Dp = 36.dp
        val spacerWidth: Dp = 10.dp
        val titleSize: TextUnit = 16.sp
        val subtitleSize: TextUnit = 12.sp
        val videoIconSize: Dp = 21.dp
        val callIconSize: Dp = 21.dp
    }

    /**
     * Dimensions specific to the Message Input component.
     */
    object MessageInput {
        val horizontalPadding: Dp = 12.dp
        val verticalPadding: Dp = 10.dp
        val iconSize: Dp = 32.dp
        val iconPadding: Dp = 8.dp
        val spacerWidth: Dp = 12.dp
        val textFieldCornerRadius: Dp = 20.dp
        val textFieldHorizontalPadding: Dp = 16.dp
        val textFieldVerticalPadding: Dp = 10.dp
        val textFieldFontSize: TextUnit = 16.sp
        val maxLines: Int = 5
    }

    /**
     * Dimensions specific to chat bubbles and reactions within them.
     */
    object BubbleContent {
        val padding: Dp = 12.dp
        val imageCornerRadius: Dp = 12.dp
        val spacerWidth: Dp = 8.dp
        val spacerHeight: Dp = 4.dp
        val editedFontSize: TextUnit = 10.sp
        val timestampFontSize: TextUnit = 11.sp
        val textFontSize: TextUnit = 16.sp
    }

    /**
     * Dimensions specific to the Reactions Row component.
     */
    object ReactionsRow {
        val horizontalPadding: Dp = 16.dp
        val verticalPadding: Dp = 10.dp
        val spacing: Dp = 16.dp
        val emojiSize: TextUnit = 28.sp
    }

    /**
     * Dimensions specific to Action Menu Items.
     */
    object ActionMenuItem {
        val horizontalPadding: Dp = 16.dp
        val verticalPadding: Dp = 14.dp
        val fontSize: TextUnit = 17.sp
    }

    /**
     * Dimensions specific to Menu Dividers.
     */
    object MenuDivider {
        val startPadding: Dp = 16.dp
    }

    /**
     * Dimensions specific to Gallery components.
     */
    object Gallery {
        val itemPadding: Dp = 1.dp
        val actionsRowPadding: Dp = 16.dp
        val actionsRowSpacerWidth: Dp = 8.dp
    }

    /**
     * Dimensions specific to Camera Capture Button.
     */
    object CameraCaptureButton {
        val padding: Dp = 16.dp
        val iconPadding: Dp = 1.dp
    }
}
