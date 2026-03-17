// Definición de la clase Taxi
class Taxi(
    val placa: String,
    val conductor: String,
    val modelo: String
) {
    // Método para iniciar el servicio
    fun iniciarServicio() {
        println(" El taxi $modelo [Placa: $placa], conducido por $conductor, ha iniciado turno en Granada.")
    }
}

fun main() {
    // 1. Crear 3 objetos Taxi
    val taxi1 = Taxi("GR-1024", "Juan Castellón", "Toyota Corolla")
    val taxi2 = Taxi("GR-5582", "Xiomara Blandón", "Hyundai Accent")
    val taxi3 = Taxi("GR-9011", "Pedro Martínez", "Kia Picanto")

    // 2. Ejecutar el método iniciarServicio para los 3 taxis
    println("--- Registro de Salida de Cooperativa ---")
    taxi1.iniciarServicio()
    taxi2.iniciarServicio()
    taxi3.iniciarServicio()
    println("-----------------------------------------")
}