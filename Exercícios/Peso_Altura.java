import static java.lang.IO.*;

void main() {
    IO.println("Digite o peso: ");
    float peso = Float.parseFloat(readln());

    IO.println("Digite altura: ");
    float altura = Float.parseFloat(readln());

    float imc = (peso / (altura * altura));
    IO.println("Resultado: " + imc);

    if (imc <16) {
        IO.println("Magreza grave!");
    }else if (imc <17){
        IO.println("Magreza moderada!");
    }else if (imc <18.5){
        IO.println("Magreza leve!");
    }else if (imc <25){
        IO.println("Saudável!");
    }else if (imc <30){
        IO.println("Sobrepeso!");
    }else if (imc <35){
        IO.println("Obesidade Grau I!");
    }else if (imc <40){
        IO.println("Obesidade Grau II (severa)");
    }else if (imc >40){
        IO.println("Obesidade Grau III (mórbida");

    }


}