// 1. Definición de la Interfaz (El contrato)
interface Vehiculo {
    fun mover() // Método sin implementar
}

// 2. Clase Camion implementando la interfaz
class Camion(val modelo: String) : Vehiculo {
    override fun mover() {
        println(" El camión $modelo está transportando carga pesada por la carretera Panamericana.")
    }
}

// 3. Clase Motocicleta implementando la interfaz
class Motocicleta(val marca: String) : Vehiculo {
    override fun mover() {
        println(" La motocicleta $marca está entregando un pedido rápido por las calles de Managua.")
    }
}

fun main() {
    // 4. Crear los objetos
    val miCamion = Camion("Freightliner")
    val miMoto = Motocicleta("Yamaha")

    // 5. Ejecutar el método común
    println("--- Reporte de Movimientos Logísticos ---")
    miCamion.mover()
    miMoto.mover()
}