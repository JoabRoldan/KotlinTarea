fun main() {
    // Casos de prueba
    println(calcularDescuento(600.0, true))   // Cliente frecuente, monto >= 500
    println(calcularDescuento(300.0, false))  // Cliente normal, monto >= 200
    println(calcularDescuento(45.0, true))    // Cliente frecuente, monto < 50
    println(calcularDescuento(150.0, false))  // Cliente normal, monto < 200

    // Casos adicionales para probar
    println(calcularDescuento(200.0, true))   // Cliente frecuente, monto = 200
    println(calcularDescuento(500.0, false))  // Cliente normal, monto = 500
    println(calcularDescuento(50.0, true))    // Cliente frecuente, monto = 50
    println(calcularDescuento(0.0, true))     // Cliente frecuente, monto = 0
    println(calcularDescuento(1000.0, true))  // Cliente frecuente, monto grande
}

fun calcularDescuento(montoTotal: Double, esClienteFrecuente: Boolean): String {
    // Variables para almacenar el porcentaje de descuento
    var porcentajeDescuento = 0.0

   //trabaje los if como "casos" para el tipo de cliente
    if (esClienteFrecuente) {
        // cliente frecuente
        if (montoTotal >= 500.0) {
            porcentajeDescuento = 25.0
        } else {
            if (montoTotal >= 200.0) {
                porcentajeDescuento = 15.0
            } else {
                if (montoTotal >= 50.0) {
                    porcentajeDescuento = 10.0
                } else {
                    porcentajeDescuento = 5.0
                }
            }
        }
    } else {
        // cliente normal
        if (montoTotal >= 500.0) {
            porcentajeDescuento = 15.0
        } else {
            if (montoTotal >= 200.0) {
                porcentajeDescuento = 10.0
            } else {
                porcentajeDescuento = 0.0
            }
        }
    }

    // calcular el monto del descuento
    var descuento = montoTotal * (porcentajeDescuento / 100.0)

    // Calcular el total a pagar
    var totalAPagar = montoTotal - descuento


    var montoFormateado = formatearDecimal(montoTotal)
    var descuentoFormateado = formatearDecimal(descuento)
    var totalFormateado = formatearDecimal(totalAPagar)

    // crear la cadena de resultado
    var resultado = "Monto original: $$montoFormateado | Descuento: ${porcentajeDescuento.toInt()}% | Total a pagar: $$totalFormateado"

    return resultado
}

// Función auxiliar para formatear números a 2 decimales
fun formatearDecimal(numero: Double): String {
    // Convertir el número a String
    var numeroStr = numero.toString()
    
    var posicionPunto = -1
    var i = 0
    while (i < numeroStr.length) {
        if (numeroStr[i] == '.') {
            posicionPunto = i
            break
        }
        i = i + 1
    }

    // Si no hay punto decimal, agregar ".00"
    if (posicionPunto == -1) {
        return numeroStr + ".00"
    }

    // Contar los dígitos después del punto
    var digitosDespuesPunto = numeroStr.length - posicionPunto - 1

    if (digitosDespuesPunto == 1) {
        // Si solo hay un dígito después del punto, agregar un cero
        return numeroStr + "0"
    } else if (digitosDespuesPunto == 2) {
        // Si ya hay dos dígitos, devolver tal cual
        return numeroStr
    } else {
        // Si hay más de dos dígitos, cortar a dos
        var parteEntera = ""
        var j = 0
        while (j < posicionPunto) {
            parteEntera = parteEntera + numeroStr[j]
            j = j + 1
        }

        var primerDecimal = numeroStr[posicionPunto + 1]
        var segundoDecimal = numeroStr[posicionPunto + 2]

        return parteEntera + "." + primerDecimal + segundoDecimal
    }
}


