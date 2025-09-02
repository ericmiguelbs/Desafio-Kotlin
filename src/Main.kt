//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    print("A quantos anos você fuma? ")
    val anos = readLine()?.toIntOrNull() ?: 0

    print("Quantos cigarros você fuma por dia? ")
    val qtdDia = readLine()?.toIntOrNull() ?: 0
    val minutosPerdidosPorCigarro = 10
    val minutosdDia = qtdDia * minutosPerdidosPorCigarro

    val minutosTotais = anos * 365 * qtdDia * 10
    val diasPerdidos = minutosTotais / 1440
    println("Você perdeu aproximadamente $diasPerdidos dias de vida por fumar.")
}