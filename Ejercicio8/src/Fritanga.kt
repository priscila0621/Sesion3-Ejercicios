// 1. Definición de la Data Class
data class Pedido(
    val cliente: String,
    val platillo: String,
    val precio: Double
)

fun main() {
    // 2. Crear 3 pedidos de la fritanga
    val pedido1 = Pedido("Juan Pérez", "Gallo Pinto con Carne Asada", 150.0)
    val pedido2 = Pedido("María Auxiliadora", "Tajadas con Queso", 80.0)
    val pedido3 = Pedido("Ricardo Silva", "Enchilada y Cacao", 95.0)

    // 3. Mostrar los pedidos en consola
    println("---  Comandas de la Fritanga 'El Buen Sabor' ---")
    println(pedido1)
    println(pedido2)
    println(pedido3)

    // Opcional: Mostrar un resumen de ingresos
    val total = pedido1.precio + pedido2.precio + pedido3.precio
    println("--------------------------------------------------")
    println("Total de ventas del momento: C$ $total")
}