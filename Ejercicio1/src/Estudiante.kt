// Definición de la clase con sus atributos en el constructor
class Estudiante(
    val nombre: String,
    val carnet: String,
    val carrera: String,
    val anio: Int // Usamos Int para números (ej. 1, 2, 3)
) {
    // Método para imprimir la información
    fun mostrarDatos() {
        println("--- Datos del Estudiante ---")
        println("Nombre:  $nombre")
        println("Carnet:  $carnet")
        println("Carrera: $carrera")
        println("Año:     $anio")
        println("----------------------------")
    }
}

// Función principal para ejecutar el programa
fun main() {
    // 1. Crear al menos 3 objetos Estudiante
    val estudiante1 = Estudiante("Ana García", "2023-001J", "Ingeniería en Sistemas", 2)
    val estudiante2 = Estudiante("Luis Torres", "2024-045S", "Ingeniería en Sistemas", 1)
    val estudiante3 = Estudiante("María López", "2021-089M", "Ingeniería en Sistemas", 4)

    // 2. Mostrar los datos de cada uno llamando al método
    estudiante1.mostrarDatos()
    estudiante2.mostrarDatos()
    estudiante3.mostrarDatos()
}