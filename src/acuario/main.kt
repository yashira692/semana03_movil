package acuario

fun construirAcuario() {
    val acuario1 = Acuario()
    acuario1.imprimirTamano()
    val acuario2 = Acuario(ancho = 25)
    acuario2.imprimirTamano()
    val acuario3 = Acuario(alto = 35, largo = 110)
    acuario3.imprimirTamano()
    val acuario4 = Acuario(ancho = 25, alto = 35, largo = 110)
    acuario4.imprimirTamano()
    val acuario6 = Acuario(numeroDePeces = 29)
    acuario6.imprimirTamano()
    val acuario7 = Acuario(numeroDePeces = 29)
        acuario7.imprimirTamano()
        acuario7.volumen = 70
        acuario7.imprimirTamano()
    val acuario8 = Acuario(largo = 25, ancho = 25, alto = 40)
    acuario8.imprimirTamano()
    val miAcuario = Acuario(ancho = 25, alto = 25, largo = 40)
    miAcuario.imprimirTamano()
    val mitorre = Acuario.TanqueTorre(diametro = 25, alto = 40)
    mitorre.imprimirTamano()
}

fun main() {
    construirAcuario()
}