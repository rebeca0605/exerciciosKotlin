fun main() {

    fun somaNumerosPares() {
        val numeros = arrayOf(2, 4, 10, 7, 5)
        var somaValores = 0

        for(numero in numeros){
            if (numero % 2 == 0) {
                somaValores += numero
            }
        }
        println("A somativa final é: $somaValores")
    }

    somaNumerosPares()
}