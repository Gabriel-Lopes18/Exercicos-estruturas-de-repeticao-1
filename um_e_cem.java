void main(){
    int i = 1;
    int soma = 0;
    while(i <= 100){
        if(i % 3 == 0){
            IO.println(i);
            soma += i;
        }
        i++;
    }
    IO.println("a soma entre os números é: " + soma);
}