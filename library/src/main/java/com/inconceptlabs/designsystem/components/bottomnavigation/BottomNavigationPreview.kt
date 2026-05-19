package com.inconceptlabs.designsystem.components.bottomnavigation

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.inconceptlabs.designsystem.theme.AppTheme

@Preview(showBackground = true)
@Composable
private fun ComponentPreview() {
    val items = listOf(
        BottomNavigationItem(
            icon = painterResource(id = android.R.drawable.ic_input_add),
            text = "Home",
            isSelected = true,
        ),
        BottomNavigationItem(
            icon = painterResource(id = android.R.drawable.ic_input_add),
            text = "Search"
        ),
        BottomNavigationItem(
            icon = painterResource(id = android.R.drawable.ic_input_add),
            text = "Bookmarks"
        )
    )

    AppTheme {
        BottomNavigation(
            items = items,
            isLabeled = true,
            modifier = Modifier.fillMaxWidth()
        )
    }
}