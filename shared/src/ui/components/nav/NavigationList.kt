package org.rushmi0.penny.ui.components.nav

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.rushmi0.penny.navigation.Route

@Composable
fun NavigationList(
    isOpen: Boolean,
    currentRoute: Route?,
    onDismiss: () -> Unit,
    onNavigate: (Route) -> Unit
) {
    if (isOpen) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .width(280.dp)
                .background(MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Navigation Menu", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(8.dp))

            }
        }
    }
}
