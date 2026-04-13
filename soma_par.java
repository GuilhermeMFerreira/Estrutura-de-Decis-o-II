void main() {
    int soma=0;
    int i=2;
    do {
        soma += i;
        i+=2;
    }while(i<=500);
    IO.println(soma);
}