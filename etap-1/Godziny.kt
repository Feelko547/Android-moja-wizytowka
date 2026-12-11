fun obliczGodziny(godzinyTygodniowo: Int, liczbaTygodni: Int): Int {
    return godzinyTygodniowo * liczbaTygodni
}

fun main() {
    //zestawy
    val wynik1 = obliczGodziny(30, 4)
    val wynik2 = obliczGodziny(35, 5)

    println("===== ŁĄCZNA LICZBA GODZIN ZAJĘĆ =====")
    println("30 godzin tygodniowo przez 4 tygodnie: $wynik1 godzin")
    println("35 godzin tygodniowo przez 5 tygodni: $wynik2 godzin")
}
