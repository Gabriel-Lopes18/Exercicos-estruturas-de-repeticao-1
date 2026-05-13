import static java.lang.IO.*;
void main(){
    int i = 0, aluno = 0;
    float soma = 0;
    float[] notas = new float[4];
    float[] medias = new float[4];

    while(aluno < 4){
        soma = 0;
        i=0;
        while(i < 4){
            notas[i] = Float.parseFloat(readln("Digite a " + (i+1) + "ª nota do " + (aluno + 1) + "º aluno: " ));
            soma += notas[i];
            i++;
        }
        medias[aluno] = (soma / 4);
        aluno++;
    }
    i=0;
    while (i < 4) {
        IO.println("A média do " + (i + 1) + "º aluno é: " + medias[i]);
        i++;
    }
}