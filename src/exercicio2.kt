fun main(){

    fun negativoOuPositivo(){
        val numero = 5

        if(numero > 0) {
            println("O número $numero é positivo!")
        } else if (numero < 0) {
            println("O número $numero é negativo!")
        } else {
            println("O número $numero é zero!")
        }
    }

    negativoOuPositivo()
}