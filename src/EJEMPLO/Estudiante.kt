package EJEMPLO
// GARCIA CCENCHO CRISTIAN RUFINO -TECSUP

// Definición de la clase
class Estudiante(
    val nombre: String,
    val edad: Int,
    val carrera: String,
    private var promedio: Double = 0.0
) {
    // Método para mostrar la información
    fun mostrarInfo() {
        println("Nombre: $nombre, Edad: $edad, Carrera: $carrera, Promedio: $promedio")
    }
    // Método que simula que el estudiante estudia
    fun estudiar() {
        println("$nombre está estudiando...")
    }
  // Setter del promedio
    fun setPromedio(nuevoPromedio: Double) {
        promedio = nuevoPromedio
    }
    // Getter del promedio
    fun getPromedio(): Double {
        return promedio
    }
}
