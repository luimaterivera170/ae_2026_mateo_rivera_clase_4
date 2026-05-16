// estructura del commit clase_4 {{valor_incremental}}

// creación de múltiples objetos:
data class Student(
    val id: Long,
    val name: String,
    val email: String,
    val grade: Int,
    val isActive: Boolean
)

fun getStudents(): List<Student> {
    val jorge = Student(
        id = 1,
        name = "Jorge",
        email = "jorge@puce.edu.ec",
        grade = 8,
        isActive = true
    )

    val ana = Student(
        id = 2,
        name = "Ana",
        email = "ana@puce.edu.ec",
        grade = 6,
        isActive = true
    )

    val juan = Student(
        id = 3,
        name = "Juan",
        email = "juan@puce.edu.ec",
        grade = 9,
        isActive = true
    )

    return listOf(jorge, ana, juan)
}

// firma de la función:
fun getResults(grade: Int): String {
    return if (grade > 7) "Aprobado" else "Reprobado"
}

fun main() {
    val students = getStudents()

    // AQUÍ está el “loquesea” (alias de la lambda)
    val estudiantesEstudiosos: List<Student> =
        students.filter { loquesea ->
            loquesea.grade > 7
        }

    println(estudiantesEstudiosos)
}