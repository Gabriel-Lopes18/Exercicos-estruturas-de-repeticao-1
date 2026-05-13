import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    int j = 0, m = 0, voto = 0, n = 0;
    int i = 0;
    while (i <= 9){
        IO.println("Digite seu voto:\n1 = João\n2 = Maria\nOutro = nulo");
           voto = entrada.nextInt();
        if ( voto == 1 ){
        j++;
        }
        else if ( voto == 2 ){
            m++;
        }
        else {n++;}

        i++;
    }
IO.println("João" + j);
IO.println("Maria" + m);
IO.println("Nulos" + n);
}