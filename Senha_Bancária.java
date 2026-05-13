import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    int i = 0;
    int senha = 0;
    while (i <= 2) {
        IO.println("Digite a senha (4 digitos): ");
        senha = entrada.nextInt();
        i++;
        if (senha == 4321) {
            IO.println("Acesso Liberado");
            return;
        } else if (senha != 4321) {
            IO.println("Senha incorreta");
        }
    }
    if (i <= 3){
        IO.println("Conta Bloqueada");}
}