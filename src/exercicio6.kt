fun main() {

    fun maiorNumero(){
        val numeros = arrayOf(5, 124, 5, 87)

        var maiorValor = numeros[0]

        for (numero in numeros) {
            if (numero > maiorValor) {
                maiorValor = numero
            }
        }
         println("O maior número é $maiorValor")
    }

    maiorNumero()
}