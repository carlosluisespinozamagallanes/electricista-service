package com.example.electricista.ui.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.electricista.R
import com.example.electricista.data.ElectricistaDatabase
import com.example.electricista.viewmodel.AppViewModel
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.ui.graphics.vector.ImageVector

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onGoRegister: () -> Unit,
    viewModel: AppViewModel = hiltViewModel()
) {
    val email by remember { mutableStateOf("") }
    val password by remember { mutableStateOf("") }
    val error by remember { mutableStateOf("") }

    val cs = MaterialTheme.colorScheme
    val lblEmail = stringResource(id = R.string.email)
    val lblPassword = stringResource(id = R.string.password)
    val btnLogin = stringResource(id = R.string.login_button)
    val lblNoAccount = stringResource(id = R.string.no_account)
    val lblGoRegister = stringResource(id = R.string.go_register)
    val errRequired = stringResource(id = R.string.error_required)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(id = R.string.login_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        TextField(
            value = email,
            onValueChange = { email = it },
            label = { Text(lblEmail) },
            placeholder = { Text(stringResource(id = R.string.email_hint)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            leadingIcon = {
                val icon: ImageVector = Icons.Default.Email
                androidx.compose.material3.Icon(
                    imageVector = icon,
                    contentDescription = null
                )
            },
            colors = TextFieldDefaults.textFieldColors(
                focusedContainerColor = cs.surfaceContainerHighest.copy(alpha = 0.3f)
            ),
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
        )

        TextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(lblPassword) },
            placeholder = { Text(stringResource(id = R.string.password_hint)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = VisualTransformation.Password,
            leadingIcon = {
                val icon: ImageVector = Icons.Default.Lock
                androidx.compose.material3.Icon(
                    imageVector = icon,
                    contentDescription = null
                )
            },
            colors = TextFieldDefaults.textFieldColors(
                focusedContainerColor = cs.surfaceContainerHighest.copy(alpha = 0.3f)
            ),
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
        )

        if (error.isNotEmpty()) {
            Text(
                text = error,
                color = cs.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(bottom = 12.dp)
            )
        }

        Button(
            onClick = {
                if (email.isBlank() || password.isBlank()) {
                    error = errRequired
                } else if (viewModel.login(email, password)) {
                    error = ""
                    onLoginSuccess()
                } else {
                    error = stringResource(id = R.string.error_email)
                }
            },
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = cs.primary)
        ) {
            Text(text = btnLogin)
        }

        FilledTonalButton(
            onClick = onGoRegister,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "$lblNoAccount  $lblGoRegister")
        }
    }
}
