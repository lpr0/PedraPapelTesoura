package br.edu.ifsp.scl.sc3044254.pedrapapeltesoura

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.toLowerCase
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.edu.ifsp.scl.sc3044254.pedrapapeltesoura.ui.theme.PedraPapelTesouraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PedraPapelTesouraTheme {
                Tela()
            }
        }
    }
}

fun jogadas (bots: Int, logic: JkpLogic): List<Jogadas> {
    if (bots > 1) return listOf(logic.jogadaAleatoria(), logic.jogadaAleatoria())
    return listOf(logic.jogadaAleatoria())
}

fun recurso (j: Jogadas): Int {
    if (j == Jogadas.PAPEL) return R.drawable.papel
    if (j == Jogadas.TESOURA) return R.drawable.tesoura
    return R.drawable.pedra
}

@Composable
fun Tela () {

    var msg by remember { mutableStateOf("teste") }
    var bots by remember { mutableIntStateOf(1) }
    val logic: JkpLogic = JkpLogic()
    var B1 by remember { mutableIntStateOf(R.drawable.pedra) }
    var B2 by remember { mutableIntStateOf(R.drawable.pedra) }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp, 30.dp, 10.dp)
    ) { innerPadding ->
        Column() {
            Row(Modifier) {
                var selec by remember { mutableStateOf(false) }
                Text(
                    text = "2J",
                    modifier = Modifier.padding(innerPadding)
                )
                RadioButton(!selec, {
                    bots = 1
                    selec = false
                },
                    modifier = Modifier.padding(20.dp, 5.dp)
                )
                RadioButton(selec, {
                    bots = 2
                    selec = true
                },
                    modifier = Modifier.padding(20.dp, 5.dp)
                )
                Text(
                    text = "3J",
                    modifier = Modifier.padding(innerPadding)
                )
            }

            // ========================
            Column() {
                Row() {
                    Image(
                        painter = painterResource(id = B1),
                        contentDescription = "Pedra"
                    )
                    Image(
                        painter = painterResource(id = B2),
                        contentDescription = "Pedra"
                    )
                }
                Text(
                    text = msg,
                    modifier = Modifier.padding(innerPadding)
                )
            }

            // =======================
            Row() {
                Button({
                    val jogs: List<Jogadas> = jogadas(bots, logic)
                    B1 = recurso(jogs[0])
                    B2 = recurso(jogs[jogs.size - 1])
                    msg = logic.resultado(Jogadas.PAPEL, jogs)
                } ) {
                    Image(
                        painter = painterResource(id = R.drawable.papel),
                        contentDescription = "Papel",
                        modifier = Modifier.size(40.dp)
                    )
                }
                Button({
                    val jogs: List<Jogadas> = jogadas(bots, logic)
                    B1 = recurso(jogs[0])
                    B2 = recurso(jogs[jogs.size - 1])
                    msg = logic.resultado(Jogadas.PEDRA, jogs)
                }) {
                    Image(
                        painter = painterResource(id = R.drawable.pedra),
                        contentDescription = "Pedra",
                        modifier = Modifier.size(40.dp)
                    )
                }
                Button({
                    val jogs: List<Jogadas> = jogadas(bots, logic)
                    B1 = recurso(jogs[0])
                    B2 = recurso(jogs[jogs.size - 1])
                    msg = logic.resultado(Jogadas.TESOURA, jogs)
                }) {
                    Image(
                        painter = painterResource(id = R.drawable.tesoura),
                        contentDescription = "Tesoura",
                        modifier = Modifier.size(40.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PedraPapelTesouraTheme {
        Tela()
    }
}