package PEZ
// GARCIA CCENCHO CRISTIAN RUFINO -TECSUP
//

/*abstract class Pez {
    abstract val color: String
}
class Tiburon : Pez() {
    override val color: String = "gris"
}
class PezPayaso : Pez() {
    override val color: String = "dorado"
}*/


// calse tiburon
class Tiburon : AccionPez {
    val color = "gris"
    override fun comer() {
        println("cazar y comer peces")
    }
}

// clase pez
class PezPayaso : AccionPez {
    val color = "naranja"
    override fun comer() {
        println("comer algas")
    }
}
interface AccionPez {
    fun comer()
}
