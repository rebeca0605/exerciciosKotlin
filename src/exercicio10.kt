fun main() {

    fun calcularMedia(nota1: Int, nota2: Int, nota3: Int): Double {
        val soma = nota1 + nota2 + nota3

        val media = soma / 3.0

        return media

    }
    println(calcularMedia(7, 9, 5))
}