import static java.lang.IO.*;

void main() {
    IO.print("Digite um número de 1 a 7:");
  float numero = Float.parseFloat(readln());

if (numero == 1) {
    IO.print("Domingo!");

} else if (numero == 2) {
    IO.print("Segunda!");

} else if (numero == 3) {
    IO.print("Terça!");

} else if (numero == 4) {
    IO.print("Quarta!");

} else if (numero == 5) {
    IO.print("Quinta!");

} else if (numero == 6) {
    IO.print("Sexta!");

} else if (numero == 7) {
    IO.print("Sábado!");

}
}