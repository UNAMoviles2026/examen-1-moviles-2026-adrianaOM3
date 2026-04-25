package com.moviles.examenmoviles.ui.theme.screen

import android.widget.Space
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SpacesScreen(
    modifier: Modifier = Modifier,
    spaces: List<Space> = mockSpaces,
    onSpaceClick: (String) -> Unit = {},
    onLogoutClick: () -> Unit = {}
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = "Coworking Spaces", style = MaterialTheme.typography.headlineMedium) },
                actions = {
                    IconButton(onClick = onLogoutClick) {
                        Icon(imageVector = Icons.AutoMirrored.Outlined.Logout, contentDescription = "Logout", tint = AppPrimary)
                    }
                }
            )
        },
        bottomBar = { AppBottomBar() }
    ) { paddingValues ->
        if (spaces.isEmpty()) {
            EmptySpacesView(Modifier.padding(paddingValues))
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                contentPadding = PaddingValues(14.dp, 12.dp, 14.dp, 96.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(spaces) { space ->
                    SpaceCard(
                        space = space,
                        onClick = { onSpaceClick(space.id) }
                    )
                }
            }
        }
    }
}

