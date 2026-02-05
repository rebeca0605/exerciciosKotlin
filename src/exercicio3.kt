fun main(){

    fun criancaAdultoAdolescente() {
        val idade = 567

        when {
            idade in 0 .. 11 -> println("Você é uma criança!")
            idade in 12 .. 17 -> println("Você é um adolescente!")
            idade in 18 .. 59 -> println("Você é um adulto!")
            idade >= 60 -> println("Você é um idoso!")

            else -> println("idade inválida!")
        }
    }

    criancaAdultoAdolescente()
}