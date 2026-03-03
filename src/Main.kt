fun main () {
    print("Digite a soma")
    val entrada = readLine()!!

    val resultado = entrada.split("+").sumOf{it.toInt()}

    println("resultado $resultado")
}