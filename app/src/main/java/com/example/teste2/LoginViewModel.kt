import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.teste2.DatabaseHelper
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class LoginViewModel(private val sessionManager: SessionManager, private val databaseHelper: DatabaseHelper) : ViewModel() {
    fun verificarSessaoValida(onSessaoValida: () -> Unit, onSessaoExpirada: () -> Unit) {
        viewModelScope.launch {
            val logadoNoDataStore = sessionManager.isLoggedIn.first()
            val token = sessionManager.userToken.first()
            if (logadoNoDataStore && token != null) {
                val tokenAindaValido = databaseHelper.checkSessao(token, System.currentTimeMillis())

                if (tokenAindaValido) {
                    onSessaoValida()
                } else {
                    sessionManager.clearSession()
                    onSessaoExpirada()
                }
            } else {
                onSessaoExpirada()
            }
        }
    }



    fun realizarLogin(email: String, token: String, onSucesso: () -> Unit) {
        // O viewModelScope gerencia o ciclo de vida da coroutine automaticamente
        viewModelScope.launch {
            try {
                // Salva a sessão de forma assíncrona
                sessionManager.saveSession(token, email)
                // Atualize o estado da tela aqui (ex: Login com sucesso)
                onSucesso()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}