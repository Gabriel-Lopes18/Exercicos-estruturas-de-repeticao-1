import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    int i=4;
    float saque = 0, saldo = 500, deposito = 0;
    while (i!=0){
        IO.println("1 Saque\n2 Depósito\n3 Saldo\n0 Sair");
        i = entrada.nextInt();
        if (i == 0){
            IO.println("Saindo");
            return;
        }else if (i == 1){
            IO.println("Quanto gostaria de sacar: ");
            saque = entrada.nextFloat();
            if (saque > saldo){
                IO.println("Digite um valor menor ou igual ao saldo!\n");
            }else {
                saldo -= saque;
                IO.println("Saque feito, saldo atual: R$" + saldo + "\n");
            }
        } else if (i == 2) {
            IO.println("Quanto gostaria de depositar: ");
            deposito = entrada.nextFloat();
            saldo += deposito;
            IO.println("Deposito realizado, saldo atual: R$" + saldo + "\n");
        }else if (i == 3){
            IO.println("Seu saldo atual é: " + saldo + "R$");
        }
    }
}