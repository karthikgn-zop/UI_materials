package com.example.uimaterial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.uimat.NavDrawer

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {

                val navController = rememberNavController()

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    NavHost(
                        navController = navController,
                        startDestination = "menu",
                        modifier = Modifier.padding(innerPadding)
                    ) {

                        composable("menu") {
                            MainMenu(navController)
                        }

                        composable("topbar") {
                            TopBarNavigationScreen(navController)
                        }

                        composable("appbar") {
                            AppBarSelectionScreen(navController)
                        }

                        composable("bottomnav") {
                            PartialBottomSheet(navController)
                        }

                        composable("cardcarousel") {
                            CardCarouselScreen(navController)
                        }

                        composable("checkbox") {
                            CheckboxParentExample(navController)
                        }

                        composable("chip") {
                            chip()
                        }

                        composable("dialog") {
                            DialogExamples(navController)
                        }

                        composable("vdivider") {
                            verticald(navController)
                        }

                        composable("hdivider") {
                            horizontald(navController)
                        }

                        composable("menus") {
                            menuScreen(navController)
                        }

                        composable("navbarr") {
                            BottomNavScreen()
                        }

                        composable("radio") {
                            radioScreen()
                        }

                        composable("slider") {
                            sliderScreen()
                        }

                        composable("snackbar") {
                            snackbar()
                        }

                        composable("switch") {
                            switchScreen()
                        }
                        composable("datepicker") {
                            dpmodel()
                        }
                        composable("searchbar") {
                            SearchBarScreen()
                        }
                        composable("navdraw") {
                            NavDrawer()
                        }
                        composable("timepicker") {
                            TimePickerScreen()
                        }
                        composable("tooltip") {
                            tooltip()
                        }
                        composable("chip") {
                            chip()
                        }
                        composable("pi") {
                            progressi()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MainMenu(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        Button(onClick = { navController.navigate("topbar") }) {
            Text("Top Bar Navigation Screen")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { navController.navigate("appbar") }) {
            Text("App Bar Selection Screen")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { navController.navigate("bottomnav") }) {
            Text("Bottom Navigation Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("cardcarousel") }) {
            Text("Cards and Carousels")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("checkbox") }) {
            Text("CheckBox Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("chip") }) {
            Text("Chip Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("dialog") }) {
            Text("Dialog Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("vdivider") }) {
            Text("Vertical Divider Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("hdivider") }) {
            Text("Horizontal Divider Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("menus") }) {
            Text("Menu Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("navbarr") }) {
            Text("Navbar Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("radio") }) {
            Text("Radio Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("slider") }) {
            Text("Slider Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("snackbar") }) {
            Text("Snack bar Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("switch") }) {
            Text("Switch Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("datepicker") }) {
            Text("DatePicker Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("searchbar") }) {
            Text("SearchBar Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("navdraw") }) {
            Text("Navigation Drawer Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("timepicker") }) {
            Text("Time Picker Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("tooltip") }) {
            Text("Tooltip Screen")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("pi") }) {
            Text("Progress Indicator Screen")
        }
    }
}