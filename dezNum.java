import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    int i = 0;
    float valor = 0, soma = 0, media = 0, maior = 0, somaPar = 0, somaImpar = 0, pares = 0, impares = 0;
    float menor = 999999999;
    while (i <= 9){
        IO.println("Digite um número: ");
        valor = entrada.nextFloat();
        soma += valor;
        if (valor > maior){
            maior = valor;
        }else if (valor < menor){
            menor = valor;
        }if (valor % 2 == 0){
            somaPar += valor;
            pares++;
        }if (valor % 2 != 0){
            somaImpar += valor;
            impares++;
        }
        i++;
    }
    media = soma / i;
    IO.println("Soma: " + soma);
    IO.println("Média: " + media);
    IO.println("Maior: " + maior);
    IO.println("Menor: " + menor);
    IO.println("Soma Pares: " + somaPar);
    IO.println("Soma Impares: " + somaImpar);
    IO.println("Pares: " + pares);
    IO.println("Impares: " + impares);
}