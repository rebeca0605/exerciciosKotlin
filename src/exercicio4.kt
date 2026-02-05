fun main() {

    fun tabuada(){
        val multiplicador = 5

        for (multiplicando in 1..10) {
            val result = multiplicador * multiplicando

            println("$multiplicador * $multiplicando = $result")
        }
    }

    tabuada()
}