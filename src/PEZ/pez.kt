import PEZ.PezPayaso
import PEZ.Tiburon

// GARCIA CCENCHO CRISTIAN RUFINO -TECSUP
fun crearPeces() {
    val tiburon = Tiburon()
    val pezPayaso = PezPayaso()

    println("El tiburón es de color: ${tiburon.color}")
    tiburon.comer()
    println("El pez es de color: ${pezPayaso.color}")
    pezPayaso.comer()
}
fun main() {
    crearPeces()
}
