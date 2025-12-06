
package com.example.robotshop.ui

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.robotshop.data.Buyer
import com.example.robotshop.data.BuyerRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class BuyerFormState(
    val name: String = "",
    val address: String = "",
    val email: String = "",
    val phone: String = "",
    val errors: Map<String, String> = emptyMap(),
    val saving: Boolean = false,
    val saved: Boolean = false
)

class BuyerViewModel(private val repo: BuyerRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(BuyerFormState())
    val uiState: StateFlow<BuyerFormState> = _uiState.asStateFlow()

    fun onNameChange(value: String)   { _uiState.value = _uiState.value.copy(name = value, saved = false) }
    fun onAddressChange(value: String){ _uiState.value = _uiState.value.copy(address = value, saved = false) }
    fun onEmailChange(value: String)  { _uiState.value = _uiState.value.copy(email = value, saved = false) }
    fun onPhoneChange(value: String)  { _uiState.value = _uiState.value.copy(phone = value, saved = false) }

    private fun validate(): Map<String, String> {
        val e = mutableMapOf<String, String>()
        if (_uiState.value.name.isBlank()) e["name"] = "Le nom est requis."
        if (_uiState.value.address.isBlank()) e["address"] = "L'adresse est requise."
        if (_uiState.value.email.isBlank()) {
            e["email"] = "L'email est requis."
        } else if (!Patterns.EMAIL_ADDRESS.matcher(_uiState.value.email).matches()) {
            e["email"] = "Email invalide."
        }
        val phone = _uiState.value.phone.trim()
        if (phone.isBlank()) {
            e["phone"] = "Le numéro de téléphone est requis."
        } else if (!Regex("""^\+?\d{6,15}$""").matches(phone)) {
            e["phone"] = "Téléphone invalide (utilise chiffres, éventuellement préfixe +)."
        }
        return e
    }

    fun save(onSuccess: () -> Unit = {}) {
        val errors = validate()
        if (errors.isNotEmpty()) {
            _uiState.value = _uiState.value.copy(errors = errors)
            return
        }
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(saving = true, errors = emptyMap())
            repo.addBuyer(
                Buyer(
                    name = _uiState.value.name.trim(),
                    address = _uiState.value.address.trim(),
                    email = _uiState.value.email.trim(),
                    phone = _uiState.value.phone.trim()
                )
            )
            _uiState.value = BuyerFormState(saved = true)
            _uiState.value = _uiState.value.copy(saving = false)
            onSuccess()
        }
    }
}
