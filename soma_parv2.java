void main() {
    int soma=0;
    int i=1;
    do {
        if (i%2==0){
            soma += i;
        }
        i++;
    }while(i<=500);
    IO.println(soma);
}