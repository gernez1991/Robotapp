
package com.example.robotshop.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun BuyerFormScreen(
    vm: BuyerViewModel,
    onSaved: () -> Unit
) {
    val state by vm.uiState.collectAsState()
    val focus = LocalFocusManager.current
    val scroll = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Enregistrer l'acheteur", style = MaterialTheme.typography.titleMedium) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 16.dp, vertical = 16.dp)
                .verticalScroll(scroll),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = state.name,
                onValueChange = vm::onNameChange,
                label = { Text("Nom complet") },
                textStyle = MaterialTheme.typography.bodyMedium,
                isError = state.errors.containsKey("name"),
                supportingText = { Text(state.errors["name"] ?: "", style = MaterialTheme.typography.bodySmall) },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Next)
            )

            OutlinedTextField(
                value = state.address,
                onValueChange = vm::onAddressChange,
                label = { Text("Adresse") },
                textStyle = MaterialTheme.typography.bodyMedium,
                isError = state.errors.containsKey("address"),
                supportingText = { Text(state.errors["address"] ?: "", style = MaterialTheme.typography.bodySmall) },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Next)
            )

            OutlinedTextField(
                value = state.email,
                onValueChange = vm::onEmailChange,
                label = { Text("Email") },
                textStyle = MaterialTheme.typography.bodyMedium,
                isError = state.errors.containsKey("email"),
                supportingText = { Text(state.errors["email"] ?: "", style = MaterialTheme.typography.bodySmall) },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                )
            )

            OutlinedTextField(
                value = state.phone,
                onValueChange = vm::onPhoneChange,
                label = { Text("Téléphone") },
                textStyle = MaterialTheme.typography.bodyMedium,
                isError = state.errors.containsKey("phone"),
                supportingText = { Text(state.errors["phone"] ?: "", style = MaterialTheme.typography.bodySmall) },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Phone,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(onDone = { focus.clearFocus() })
            )

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = { vm.save(onSaved) },
                enabled = !state.saving,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
            ) {
                Text(
                    if (state.saving) "Enregistrement..." else "Enregistrer",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            if (state.saved) {
                Text(
                    text = "Acheteur enregistré avec succès.",
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
