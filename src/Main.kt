//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println(mayorDeTres(5, 10, 3))
    println(mayorDeTres(9, 8, 2))
    println(mayorDeTres(-5, -5, -5))
    println(mayorDeTres(1, 2, 2))
    println(mayorDeTres(10, 5, 10))
    println(mayorDeTres(0, -1, 5))
    println(mayorDeTres(-3, -1, -1))
}


fun mayorDeTres(a: Int, b: Int, c: Int): String { //en esta linea empezamos indicando variables de tipo int

    // Encontrar  valor mas alto
    var mayor = a

    if (b > mayor) {
        mayor = b  //este apartado de if hace una comparativa entre los valores que tengan
    }

    if (c > mayor) { //lo que hace es ir tomano el valor del valor asignado antes y asi lo va comparando
        mayor = c
    }

    // Contar que números son iguales al mayor
    var contadorMayor = 0 // ya que es un contador va a partir de 0 para que asi cuente los que se vayan agregando
    var segundoMayor = 0
    var haySegundoMayor = false

    if (a == mayor) { //preguntamos si a es igual al mayor
        contadorMayor = contadorMayor + 1 // si encuentra un mayor lo va almacenando
    }

    if (b == mayor) {
        contadorMayor = contadorMayor + 1 //si encuentra otro lo almacena y despues hace la comparativa
    }

    if (c == mayor) {
        contadorMayor = contadorMayor + 1 // si nuevamente hay otro numero mayor se almacena para marcarlo como empate
    }

    if (contadorMayor == 1) {
        // se hacen las comparaciones
        if (a == mayor) {
            // Comparar b y c
            if (b > c) {
                segundoMayor = b
            } else {
                segundoMayor = c
            }
        } else if (b == mayor) {
            // Comparar a y c       //Este apartado de codigo hace la comparativa de el numero mayor
            if (a > c) {
                segundoMayor = a
            } else {
                segundoMayor = c
            }
        } else { // c es el mayor
            // Comparar a y b
            if (a > b) {
                segundoMayor = a
            } else {
                segundoMayor = b
            }
        }

    }


    if (contadorMayor == 3) { //Indicamos si los 3 numeros son mayores
        return "Los tres números son iguales: $mayor"
    } else if (contadorMayor == 2) {
        // Encontrar si dos numeros son iguales al mayor
        var primerEmpate = 0
        var segundoEmpate = 0

        if (a == mayor) {
            primerEmpate = a
            if (b == mayor) {
                segundoEmpate = b //este apartado hace la comparativa si hay mayores que son iguales
            } else {
                segundoEmpate = c
            }
        } else {
            primerEmpate = b
            segundoEmpate = c
        }

        return "Empate entre $primerEmpate y $segundoEmpate"
    } else { // contadorMayor == 1
        return "El mayor es $mayor"
    }
}


