package com.riza.todoapp.ui.detail

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.riza.todoapp.vm.TodoDetailState
import com.riza.todoapp.vm.TodoDetailViewModel

@Composable
fun TodoDetailScreen(
    vm: TodoDetailViewModel,
    modifier: Modifier = Modifier,
    selectedIdFromList: Int? = null
) {
    val state by vm.state.collectAsState()

    Box(modifier.fillMaxSize().padding(16.dp)) {
        when {
            state.loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
            state.error != null -> Text("Failed: ${state.error}", Modifier.align(Alignment.Center))
            state.data != null -> DetailCard(state)
            else -> {
                if (selectedIdFromList == null)
                    Text("Select a todo from the list →", Modifier.align(Alignment.Center))
            }
        }
    }
}

@Composable
private fun DetailCard(state: TodoDetailState) {
    val t = state.data!!
    ElevatedCard(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Todo #${t.id}", style = MaterialTheme.typography.headlineSmall)
            AssistChip(
                onClick = {},
                label = { Text(if (t.completed) "Completed" else "Pending") },
                leadingIcon = {
                    Icon(
                        if (t.completed) Icons.Outlined.CheckCircle else Icons.Outlined.PlayArrow
                        , contentDescription = null
                    )
                }
            )
            Divider()
            Text("Title")
            Text(t.title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            Text("User ID: ${t.userId}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
