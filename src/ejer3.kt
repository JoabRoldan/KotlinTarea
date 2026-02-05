fun main() {
    // Pruebas con versión simple
    println(convertirNotaSimple(95.5, "Matemáticas"))
    println(convertirNotaSimple(82.0, "Historia"))
    println(convertirNotaSimple(65.3, "Física"))
    println(convertirNotaSimple(45.0, "Química"))
    println(convertirNotaSimple(105.0, "Biología"))
}


fun convertirNotaSimple(nota: Double, curso: String): String {
    // Validar rango
    if (nota < 0.0 || nota > 100.0) {
        return "Error: nota inválida ($nota). Debe estar entre 0 y 100."
    }

    // dar valores a la letra y descripción
    var letra = ""
    var descripcion = ""

    if (nota >= 90.0) {
        letra = "A"
        descripcion = "Excelente"
    } else if (nota >= 80.0) {
        letra = "B"
        descripcion = "Notable"
    } else if (nota >= 70.0) {
        letra = "C"
        descripcion = "Aprobado"
    } else if (nota >= 60.0) {
        letra = "D"
        descripcion = "Aprobado mínimo"
    } else {
        letra = "F"
        descripcion = "Reprobado"
    }


    var notaFormateada = nota
    // Para asegurar 1 decimal, podemos multiplicar, redondear y dividir
    var notaMultiplicada = nota * 10.0
    var notaRedondeada = 0.0

    // Redondear manualmente
    if (notaMultiplicada - notaMultiplicada.toInt() >= 0.5) {
        notaRedondeada = (notaMultiplicada.toInt() + 1) / 10.0
    } else {
        notaRedondeada = notaMultiplicada.toInt() / 10.0
    }

    // convertir a String y formatear
    var notaStr = notaRedondeada.toString()

    // Verificar si necesita .0
    var tieneDecimal = false
    var k = 0
    while (k < notaStr.length) {
        if (notaStr[k] == '.') {
            tieneDecimal = true
            break
        }
        k = k + 1
    }

    if (!tieneDecimal) {
        notaStr = notaStr + ".0"
    }

    return "Curso: $curso | Nota: $notaStr → $letra ($descripcion)"
}

