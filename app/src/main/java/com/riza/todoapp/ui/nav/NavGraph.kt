package com.riza.todoapp.ui.nav

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.navigation.navArgument
import com.riza.todoapp.ui.detail.TodoDetailScreen
import com.riza.todoapp.ui.list.TodoListScreen
import com.riza.todoapp.vm.TodoDetailViewModel
import com.riza.todoapp.vm.TodoListViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNav(windowWidthSizeClass: WindowWidthSizeClass) {
    val navController = rememberNavController()
    val isExpanded = windowWidthSizeClass >= WindowWidthSizeClass.Expanded

    val listVm: TodoListViewModel = viewModel()
    val detailVm: TodoDetailViewModel = viewModel()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Todo App • Riza Zamzami") },
                navigationIcon = {
                    Icon(imageVector = Icons.Default.Person, contentDescription = null)
                }
            )
        }
    ) { padding ->
        if (isExpanded) {
            // Tablet: two-pane
            Row(Modifier.fillMaxSize().padding(padding)) {
                TodoListScreen(
                    modifier = Modifier.weight(1f),
                    vm = listVm,
                    onClick = { id ->
                        listVm.select(id)
                        detailVm.load(id)
                    }
                )
                HorizontalDivider(thickness = 1.dp, color = DividerDefaults.color)
                TodoDetailScreen(
                    modifier = Modifier.weight(1f),
                    vm = detailVm,
                    selectedIdFromList = listVm.state.collectAsState().value.selectedId
                )
            }
        } else {
            NavHost(
                modifier = Modifier.padding(padding),
                navController = navController,
                startDestination = "list"
            ) {
                composable("list") {
                    TodoListScreen(
                        vm = listVm,
                        onClick = { id -> navController.navigate("detail/$id") }
                    )
                }
                composable(
                    route = "detail/{id}",
                    arguments = listOf(navArgument("id") { type = NavType.IntType })
                ) { backStackEntry ->
                    val id = backStackEntry.arguments?.getInt("id")!!
                    LaunchedEffect(id) { detailVm.load(id) }
                    TodoDetailScreen(vm = detailVm)
                }
            }
        }
    }
}
