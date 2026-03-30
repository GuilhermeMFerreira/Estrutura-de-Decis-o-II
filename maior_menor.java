void main() {
    double[] valores = new double[3];
    for (int i = 0; i < 3; i++){
        IO.println("Valor "+(i+1)+":");
        valores[i] = Double.parseDouble(IO.readln());
    }
    double maior = valores[0];
    for (double v : valores){
        if (v > maior) {
            maior = v;

        }
    }
    double menor = valores[0];
    for (double v : valores){
        if (v < menor) {
            menor = v;

        }
    }

    double soma_tudo = valores[0] + valores[1] + valores[2];
    double media = soma_tudo/3;

    IO.println("Maior: "+maior);
    IO.println("Menor:"+menor);
    IO.println("Soma de tudo:"+soma_tudo);
    IO.println("Média:"+media);
}
