package br.edu.ifsp.scl.sc3044254.pedrapapeltesoura

import java.util.Vector
import kotlin.random.Random

class JkpLogic {

    private val msgs: List<String> = listOf("Você venceu", "Empatou", "Você Perdeu");

    public fun jogadaAleatoria  (): Jogadas {
        return Jogadas.entries[Random.nextInt(0,3)]
    }

    fun res (J: Jogadas, B: Jogadas): Int {
        if (J == B) return 0;
        if (J == Jogadas.PAPEL) return if (B == Jogadas.PEDRA) 1 else -1;
        if (J == Jogadas.PEDRA) return if (B == Jogadas.TESOURA) 1 else -1;
        if (B == Jogadas.PAPEL) return 1;
        return -1;
    }

     fun resultado (J: Jogadas, B: List<Jogadas>): String {
        val x: Int = res(J, B[0]) + res(J, B[B.size - 1])
        if (x > 1) return msgs.get(0)
        if (x < 0) return msgs.get(2)
        return msgs.get(1)
    }
}