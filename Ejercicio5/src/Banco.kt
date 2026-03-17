class CuentaBancaria(
    val numeroCuenta: String,
    private var saldo: Double = 0.0 // 'private' impide que se modifique desde fuera
) {

    // Método para sumar dinero al saldo
    fun depositar(monto: Double) {
        if (monto > 0) {
            saldo += monto
            println(" Depósito exitoso de C$ $monto en la cuenta $numeroCuenta")
        } else {
            println(" El monto a depositar debe ser mayor a 0")
        }
    }

    // Método para restar dinero con validación
    fun retirar(monto: Double) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto
            println(" Retiro exitoso de C$ $monto")
        } else if (monto > saldo) {
            println(" Fondos insuficientes para retirar C$ $monto")
        } else {
            println(" Monto no válido")
        }
    }

    // Método para ver el saldo actual (única forma de leer la variable privada)
    fun consultarSaldo() {
        println(" Saldo actual de la cuenta $numeroCuenta: C$ $saldo")
        println("-----------------------------------------------------")
    }
}

fun main() {
    // 1. Crear la cuenta
    val miCuenta = CuentaBancaria("7458-9632-10", 500.0)

    // 2. Operaciones bancarias
    miCuenta.consultarSaldo()

    miCuenta.depositar(1200.0) // Subirá a 1700
    miCuenta.retirar(300.0)    // Bajará a 1400

    miCuenta.consultarSaldo()

    // 3. Intento de retiro mayor al saldo
    miCuenta.retirar(5000.0)

    /* NOTA: Si intentas hacer 'miCuenta.saldo = 1000000.0' aquí,
       IntelliJ te dará un error porque el saldo es PRIVADO.
       ¡Eso es la encapsulación!
    */
}