fun main() {
    // estructura del commit clase_4 {{valor incremental}}

    val studentName: String = "Jean Mora"
    val grade: Int = 85

    // Evaluación directa con if (forma 1)
    if (grade >= 70) {
        println("$studentName: Aprobado")
    } else {
        println("$studentName: Reprobado")
    }

    // Evaluación como expresión (forma 2 - más profesional en Kotlin)
    val result: String = if (grade >= 70) "Aprobado" else "Reprobado"

    println("Resultado final: $result")
}