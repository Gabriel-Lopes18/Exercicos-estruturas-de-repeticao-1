import java.util.Scanner;
void main() {
int i = 0;
double soma = 0;
Scanner entrada = new Scanner(System.in);
while (i <= 1){
        IO.println("Informe o valor da compra:\nDigite 0 para finalizar o pedido. ");
        double c = entrada.nextDouble();
        soma += c;
        if (c == 0){
            IO.print("Compra finalizada, valor total a pagar: " + soma);
            break;
        }
}
}
