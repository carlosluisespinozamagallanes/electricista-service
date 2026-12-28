package com.example.electricista.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.material3.wrapContentSize
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.electricista.ui.theme.AppTheme
import com.example.electricista.ui.theme.DefaultScreenPadding
import com.example.electricista.ui.theme.CenterContent
import com.example.electricista.ui.nav.ElectricistaNavGraph

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = androidx.compose.material3.MaterialTheme.colorScheme.background
                ) {
                    CenterContent {
                        ElectricistaNavGraph()
                    }
                }
            }
        }
    }
}
