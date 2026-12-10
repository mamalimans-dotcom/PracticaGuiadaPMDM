package es.mjsplayground.pmdm.planes.ui

import androidx.lifecycle.ViewModel
import com.example.practicaguiada.model.Plan
import com.example.practicaguiada.model.planes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.collections.map

data class PlanesUiState(
    val planes: List<Plan> = planes(),
    val formulario: FormularioUiState = FormularioUiState()
)

class PlanesViewModel : ViewModel() {
    private val _estado = MutableStateFlow(PlanesUiState())
    val estado: StateFlow<PlanesUiState> = _estado.asStateFlow()

    fun prepararNuevo() {
        _estado.update { it.copy(formulario = FormularioUiState()) }
    }

    fun cambiarTitulo(valor: String) {
        _estado.update { it.copy(formulario = it.formulario.copy(titulo = valor)) }
    }

    fun cambiarDescripcion(valor: String) {
        _estado.update { it.copy(formulario = it.formulario.copy(descripcion = valor)) }
    }

    fun cambiarEstado(id: Long) {
        _estado.update { actual ->
            actual.copy(planes = actual.planes.map { plan ->
                if (plan.id == id) plan.copy(realizado = !plan.realizado)
                else plan
            })
        }
    }

    // Operación síncrona en memoria, llamada desde la UI.
    fun guardar(): Boolean {
        val actual = _estado.value
        val borrador = actual.formulario.copy(intentoGuardar = true)
        if (!borrador.valido) {
            _estado.value = actual.copy(formulario = borrador)
            return false
        }
        val id = (actual.planes.maxOfOrNull { it.id } ?: 0L) + 1L
        val nuevo = Plan(id, borrador.titulo.trim(), borrador.descripcion.trim())
        _estado.value = actual.copy(planes = actual.planes + nuevo,
            formulario = FormularioUiState())
        return true
    }
}