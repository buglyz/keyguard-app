package com.artemchep.keyguard.feature.home.settings

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.dp
import com.artemchep.keyguard.feature.home.vault.component.FlatItemLayoutExpressive
import com.artemchep.keyguard.feature.home.vault.component.rememberFlatSurfaceExpressiveColor
import com.artemchep.keyguard.feature.home.vault.component.surfaceShape
import com.artemchep.keyguard.feature.localization.textResource
import com.artemchep.keyguard.ui.FlatItemTextContent
import com.artemchep.keyguard.ui.icons.ChevronIcon
import com.artemchep.keyguard.ui.shape.LerpCornerShape
import com.artemchep.keyguard.ui.theme.LocalExpressive
import com.artemchep.keyguard.ui.theme.selectedContainer

/**
 * A settings category: a colored icon tile and a title. A selected row,
 * the one shown in the detail pane, morphs into a pill.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SettingListItem(
    item: SettingsItem,
    selected: Boolean,
    showChevron: Boolean,
    onClick: () -> Unit,
) {
    // Starts at its target, so a row that is selected
    // on first composition does not animate.
    val progress by animateFloatAsState(
        targetValue = if (selected) 1f else 0f,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec(),
    )
    val fraction = progress.coerceIn(0f, 1f)
    val backgroundColor = lerp(
        start = rememberFlatSurfaceExpressiveColor(),
        stop = MaterialTheme.colorScheme.selectedContainer,
        fraction = fraction,
    )
    val contentColor = lerp(
        start = LocalContentColor.current,
        stop = contentColorFor(MaterialTheme.colorScheme.selectedContainer),
        fraction = fraction,
    )
    val shape = LerpCornerShape(
        start = surfaceShape(
            shapeState = item.shapeState,
            expressive = LocalExpressive.current,
        ),
        stop = CircleShape,
        fraction = progress,
    )
    FlatItemLayoutExpressive(
        backgroundColor = backgroundColor,
        contentColor = contentColor,
        shapeState = item.shapeState,
        shape = shape,
        leading = {
            SettingsIconTile(
                icon = item.icon,
                color = item.iconColor.resolve(),
                shape = item.iconShape?.toShape(),
            )
        },
        trailing = if (showChevron) {
            // composable
            {
                ChevronIcon(
                    modifier = Modifier
                        .size(20.dp),
                )
            }
        } else {
            null
        },
        content = {
            FlatItemTextContent(
                title = {
                    Text(
                        text = textResource(item.title),
                        style = MaterialTheme.typography.titleMedium,
                    )
                },
                text = item.subtitle,
            )
        },
        onClick = onClick,
    )
}
