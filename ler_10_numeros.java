void main() {

    int soma = 0;
    int menor= 0;
    int maior= 0;
    int pares= 0;
    int impares = 0;
    float media = 0;

    for (int i =1; i<=10;i++){
        int num = Integer.parseInt(IO.readln("Digite o valor "+i+" :"));
    soma += num;
    if (num % 2==0){
        pares +=1;
    }else {
        impares += 1;
    }
        if (i == 1) {
            maior=num;
            menor=num;
        }
        if (num>maior){
            maior=num;
        }
        if (num<menor){
            menor=num;
        }
    }

    media = soma/10;
    IO.println("Maior:"+maior);
    IO.println("Menor:"+menor);
    IO.println("Soma:"+soma);
    IO.println("Média:"+media);
    IO.println("Pares:"+pares);
    IO.println("Impares:"+impares);

}