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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.electricista.R
import com.example.electricista.viewmodel.AppViewModel
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.ui.graphics.vector.ImageVector

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroScreen(
    onRegisterSuccess: () -> Unit,
    onGoLogin: () -> Unit,
    viewModel: AppViewModel = hiltViewModel()
) {
    val nombre by remember { mutableStateOf("") }
    val email by remember { mutableStateOf("") }
    val telefono by remember { mutableStateOf("") }
    val password by remember { mutableStateOf("") }
    var rol by remember { mutableStateOf("cliente") }
    val error by remember { mutableStateOf("") }

    val cs = MaterialTheme.colorScheme
    val lblName = stringResource(id = R.string.name)
    val lblEmail = stringResource(id = R.string.email)
    val lblPhone = stringResource(id = R.string.phone)
    val lblPassword = stringResource(id = R.string.password)
    val lblRoleClient = stringResource(id = R.string.role_client)
    val lblRoleElectrician = stringResource(id = R.string.role_electrician)
    val btnRegister = stringResource(id = R.string.register_button)
    val lblHaveAccount = stringResource(id = R.string.have_account)
    val lblGoLogin = stringResource(id = R.string.go_login)
    val errRequired = stringResource(id = R.string.error_required)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(id = R.string.register_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        TextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text(lblName) },
            placeholder = { Text(stringResource(id = R.string.name_hint)) },
            leadingIcon = {
                val icon: ImageVector = Icons.Default.Person
                androidx.compose.material3.Icon(imageVector = icon, contentDescription = null)
            },
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
        )

        TextField(
            value = email,
            onValueChange = { email = it },
            label = { Text(lblEmail) },
            placeholder = { Text(stringResource(id = R.string.email_hint)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            leadingIcon = {
                val icon: ImageVector = Icons.Default.Email
                androidx.compose.material3.Icon(imageVector = icon, contentDescription = null)
            },
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
        )

        TextField(
            value = telefono,
            onValueChange = { telefono = it },
            label = { Text(lblPhone) },
            placeholder = { Text(stringResource(id = R.string.phone_hint)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            leadingIcon = {
                val icon: ImageVector = Icons.Default.Phone
                androidx.compose.material3.Icon(imageVector = icon, contentDescription = null)
            },
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
        )

        TextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(lblPassword) },
            placeholder = { Text(stringResource(id = R.string.password_hint)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = androidx.compose.ui.text.input.VisualTransformation.Password,
            leadingIcon = {
                val icon: ImageVector = Icons.Default.Lock
                androidx.compose.material3.Icon(imageVector = icon, contentDescription = null)
            },
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
        )

        Text(
            text = stringResource(id = R.string.role_client),
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(bottom = 4.dp, start = 4.dp)
        )
        Button(
            onClick = { rol = "cliente" },
            modifier = Modifier.padding(bottom = 12.dp),
            colors = if (rol == "cliente") ButtonDefaults.buttonColors() else ButtonDefaults.outlinedButtonColors(),
            shape = androidx.compose.material3.RoundedCornerShape(8.dp)
        ) {
            Text(text = lblRoleClient)
        }

        Text(
            text = stringResource(id = R.string.role_electrician),
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(bottom = 12.dp, start = 4.dp)
        )
        Button(
            onClick = { rol = "electricista" },
            modifier = Modifier.padding(bottom = 16.dp),
            colors = if (rol == "electricista") ButtonDefaults.buttonColors() else ButtonDefaults.outlinedButtonColors(),
            shape = androidx.compose.material3.RoundedCornerShape(8.dp)
        ) {
            Text(text = lblRoleElectrician)
        }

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
                if (nombre.isBlank() || email.isBlank() || telefono.isBlank() || password.length < 6) {
                    error = errRequired
                } else if (viewModel.registrar(nombre, email, telefono, rol, password)) {
                    error = ""
                    onRegisterSuccess()
                } else {
                    error = stringResource(id = R.string.error_email)
                }
            },
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = cs.primary)
        ) {
            Text(text = btnRegister)
        }

        FilledTonalButton(
            onClick = onGoLogin,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "$lblHaveAccount  $lblGoLogin")
        }
    }
}
