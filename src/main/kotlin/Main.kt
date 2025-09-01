data class Empleado(
    val nombre: String,
    val edad: Int,
    val salario: Double,
    val departamento: String
)

fun main() {
    val empleados = listOf(
        Empleado("Ana", 28, 2500.0, "Ventas"),
        Empleado("Luis", 35, 3200.0, "Ventas"),
        Empleado("Marta", 42, 4000.0, "Recursos Humanos"),
        Empleado("Carlos", 31, 3100.0, "IT"),
        Empleado("Sofía", 29, 2800.0, "IT"),
        Empleado("Pedro", 38, 3500.0, "Recursos Humanos")
    )

    val mayoresDe30 = empleados.filter { it.edad > 30 }
    println("Empleados mayores de 30 años:")
    mayoresDe30.forEach { println(it) }
    println("---------------------------------------------------")

    val agrupadosPorDepto = empleados.groupBy { it.departamento }
    println("Empleados agrupados por departamento:")
    agrupadosPorDepto.forEach { (depto, lista) ->
        println("$depto: ${lista.map { it.nombre }}")
    }
    println("---------------------------------------------------")

    val promedioSalarioPorDepto = empleados.groupBy { it.departamento }
        .mapValues { (_, lista) -> lista.map { it.salario }.average() }
    println("Salario promedio por departamento:")
    promedioSalarioPorDepto.forEach { (depto, promedio) ->
        println("$depto: $promedio")
    }
    println("---------------------------------------------------")

    val mapaNombreSalario = empleados.associate { it.nombre to it.salario }
    println("Mapa nombre → salario:")
    println(mapaNombreSalario)
}
