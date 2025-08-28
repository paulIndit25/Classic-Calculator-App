package com.paul.classiccalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.paul.classiccalculator.ui.theme.ClassicCalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ClassicCalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ClassicCalculatorApp()
                }
            }
        }
    }
}

val buttonList= listOf("AC","clean","%","÷","7","8","9","x","4","5","6","-","1","2","3","+","00","0",".","=")


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClassicCalculatorApp(calViewModel: CalViewModel = viewModel(),modifier: Modifier=Modifier) {
    val calUiState by calViewModel.uiState.collectAsState()
    var isDarkTheme = calUiState.darkMode
    MaterialTheme(
        colorScheme = if (isDarkTheme) darkColorScheme() else lightColorScheme()
    ) {
    Surface(modifier = modifier.fillMaxSize().statusBarsPadding()) {
        Column(modifier = modifier) {
            Row(modifier = modifier.padding(top = 12.dp)) {
                Spacer(modifier = Modifier.weight(1f))
                if (isDarkTheme) {
                    IconButton(onClick = {calViewModel.toggleTheme()}) {

                        Icon(
                            imageVector = Icons.Outlined.LightMode,
                            contentDescription = null,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    IconButton(onClick = {calViewModel.toggleTheme()}, modifier = Modifier.padding(end = 12.dp)) {
                        Icon(
                            imageVector = Icons.Filled.DarkMode,
                            contentDescription = null,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                } else {
                    IconButton(onClick = {calViewModel.toggleTheme()}) {

                        Icon(
                            imageVector = Icons.Filled.LightMode,
                            contentDescription = null,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    IconButton(onClick = {calViewModel.toggleTheme()}, modifier = Modifier.padding(end = 12.dp)) {
                        Icon(
                            imageVector = Icons.Outlined.DarkMode,
                            contentDescription = null,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                }
            }
            Spacer(modifier = Modifier.height(52.dp))
            Column(
                verticalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxSize()
            ) {
                DisplayRes(calUiState = calUiState)
                DisplayButtons(calViewModel = calViewModel)
            }

        }
    }
}
}

@Composable
fun DisplayRes(calUiState: CalUiState,modifier: Modifier=Modifier){
    Column(modifier=modifier) {
       Text(text=calUiState.computationField,
            textAlign = TextAlign.End,
           fontWeight = FontWeight.Bold,
            fontSize =32.sp,
            modifier=Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp).height(36.dp) )
        Text(text=calUiState.resultField,
            textAlign = TextAlign.End,
            fontWeight = FontWeight.Bold,
            fontSize =32.sp,
            modifier=Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp).height(36.dp))
    }
}

@Composable
fun DisplayButtons(calViewModel: CalViewModel,modifier: Modifier=Modifier){
    LazyVerticalGrid(
        columns = GridCells.Fixed(4),
        contentPadding= PaddingValues(12.dp),
        verticalArrangement=Arrangement.spacedBy(28.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(buttonList){ button ->
            CalButton(symbol=button,btnOnClick={calViewModel.onButtonClick(button)})

        }

    }

}

@Composable
fun CalButton(symbol: String,btnOnClick: () -> Unit,modifier: Modifier=Modifier) {
    val buttonColors = when (symbol) {
        "AC" -> ButtonDefaults.buttonColors(
            containerColor = Color(0xffc92a2a),
        )
        "+", "-", "x", "÷", "%" -> ButtonDefaults.buttonColors(
            contentColor = Color(0xff216b2e),
            containerColor = Color(0xffb2f2bb)
        )
        "=" -> ButtonDefaults.buttonColors(
            containerColor = Color(0xff216b2e),
            contentColor = Color.White
        )
        else -> ButtonDefaults.buttonColors(
            containerColor = Color(0xffb2f2bb),
            contentColor = Color(0xff495057)
        )
    }
    Button(onClick = btnOnClick,
        shape = MaterialTheme.shapes.medium,
        colors = buttonColors,
        modifier=Modifier.size(56.dp)) {
        when(symbol){
            "clean" -> Icon(imageVector = Icons.AutoMirrored.Filled.Backspace,
                            contentDescription = null,
                            modifier=Modifier.size(22.dp)
                            )
            "AC" -> Text(text=symbol, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            else -> Text(text=symbol, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }

    }

}


@Preview
@Composable
fun ClassicCalPreview() {
    ClassicCalculatorTheme(darkTheme = false) {
        ClassicCalculatorApp()
    }
}

@Preview
@Composable
fun ClassicCalDarkThemePreview() {
    ClassicCalculatorTheme(darkTheme = true) {
        ClassicCalculatorApp()

    }
}

