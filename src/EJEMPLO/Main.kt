package EJEMPLO
// GARCIA CCENCHO CRISTIAN RUFINO -TECSUP

fun main() {
    val estudiante1 = Estudiante("Carlos", 21, "Ingeniería de Software", 17.5)
    val estudiante2 = Estudiante("Ana", 19, "Diseño Gráfico", 15.8)


    // Mostrar la imformacion
    estudiante1.mostrarInfo()
    estudiante2.mostrarInfo()
    // estado
    estudiante2.estudiar()
    estudiante2.mostrarInfo()
// promedio
    estudiante2.setPromedio(19.5)
    // Consultar el promedio
    println("Nuevo promedio de ${estudiante2.nombre}: ${estudiante2.getPromedio()}")
}
