package ACUARIO
// GARCIA CCENCHO CRISTIAN RUFINO -TECSUP
fun main() {
    /* construirAcuario() */   // ✅ llamada a la función que crea varios acuarios
    /*val acuario7 = Acuario(numeroDePeces = 29)
    acuario7.imprimirTamano()
    acuario7.volumen = 70
    acuario7.imprimirTamano()*/
    /*val acuario1 = Acuario()
    acuario1.imprimirTamano()
    // altura largo
    val acuario2 = Acuario(ancho= 25)
    acuario2.imprimirTamano()
    // ancho defecto
    val acuario3 = Acuario(alto = 35 , largo = 110)
    acuario3.imprimirTamano()
    // personalisado
    val acuario4 = Acuario(ancho = 25 , alto = 35, largo = 110)
    acuario4.imprimirTamano()
    val acuario5 = Acuario(numeroDePeces = 29)
    acuario5.imprimirTamano()
    println("Volumen: ${acuario5.ancho * acuario5.alto*acuario5.alto}")*/

    val miAcuario = Acuario(ancho = 25, largo = 25, alto = 40)
    miAcuario.imprimirTamano()
    val miTorre = TanqueTorre(diametro = 25, alto = 40)
    miTorre.imprimirTamano()
}

