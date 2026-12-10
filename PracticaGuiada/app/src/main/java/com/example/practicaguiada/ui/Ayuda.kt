package es.mjsplayground.pmdm.planes.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import es.mjsplayground.pmdm.planes.R

@Composable
fun Ayuda(modifier: Modifier = Modifier) {
    var visible by rememberSaveable { mutableStateOf(false) }
    Column(modifier = modifier) {
        TextButton(onClick = { visible = !visible }) {
            Text(stringResource(if (visible) R.string.ocultar_ayuda
            else R.string.mostrar_ayuda))
        }
        if (visible) {
            Text(stringResource(R.string.ayuda))
        }
    }
}