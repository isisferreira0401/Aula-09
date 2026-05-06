import static java.lang.IO.*;
void main() {
    float lado1 = Float.parseFloat(readln("Digite o lado 1: "));
    float lado2 = Float.parseFloat(readln("Digite o lado 2: "));
    float lado3 = Float.parseFloat(readln("Digite o lado 3: "));

    if (lado1 + lado2 >= lado3 || lado2 + lado3 >= lado1 || lado3 + lado1 >= lado2) {
        if (lado1 == lado2 && lado2 == lado3) {
            println("Triângulo Equilátero");
        } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
            println("Triângulo Isósceles");
        } else {
            println("Triângulo Escaleno");
        }
        {

        }
    }
    
}