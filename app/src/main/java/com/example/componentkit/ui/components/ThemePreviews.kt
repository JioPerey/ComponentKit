package com.example.componentkit.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.theme.AppTheme

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
annotation class ThemePreviews

@ThemePreviews
@Composable
private fun KitButtonPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                KitButton("Filled", onClick = {})
                KitButton("Tonal", onClick = {}, style = KitButtonStyle.Tonal)
                KitButton("Outlined", onClick = {}, style = KitButtonStyle.Outlined)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitTextFieldPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                KitTextField(
                    value = "Navy Blue Jeans",
                    onValueChange = {},
                    label = "Garment name",
                )
                KitTextField(
                    value = "Very long text.......................",
                    onValueChange = {},
                    label = "Garment name",
                    errorMessage = "Maximum 20 characters"
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun StatusChipPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatusChip(
                    status = Status.Pending,
                )
                StatusChip(
                    status = Status.Active,
                )
                StatusChip(
                    status = Status.Done,
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitCardPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                KitCard(
                    title = "Preen",
                    subtitle = "Wear it more. Wash it right",
                    expanded = false,
                    onExpandedChange = { },
                ) { }
                KitCard(
                    title = "Preen",
                    subtitle = "Wear it more. Wash it right",
                    expanded = true,
                    onExpandedChange = { },
                ) { }
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitSearchBarPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                KitSearchBar(value = "", onValueChange = {})
                KitSearchBar(value = "Compose", onValueChange = {})
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitRatingBarPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(Modifier.padding(16.dp)) {
                KitRatingBar(rating = 0, onRatingChange = {})
                KitRatingBar(rating = 3, onRatingChange = {})
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitBadgedAvatarPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                KitBadgedAvatar(initials = "JP", online = true)
                KitBadgedAvatar(initials = "AB", online = false)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitSegmentedTogglePreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                KitSegmentedToggle(options = listOf("Day", "Week"), selectedIndex = 0, onSelect = {})
                KitSegmentedToggle(options = listOf("Day", "Week", "Month"), selectedIndex = 1, onSelect = {})
            }
        }
    }
}
