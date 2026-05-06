import static java.lang.IO.*;

void main() {
    //entrada
    IO.print("Digite o valor do consumo por m3: ");
    float consumo = Float.parseFloat(readln());

    if (consumo <=10) {
        IO.print("RS valor = 44,95");
    }  else if (consumo <= 20) {
        IO.print("R$ valor = 8,75m³"+ 8.75*consumo);
    } else if (consumo <= 50) {
        IO.print("R$ valor = total 16,76m³"+ 16.76*consumo);
    } else {
        IO.print("R$ valor = 17,46m³ total" + 17.46 * consumo);
    }
}