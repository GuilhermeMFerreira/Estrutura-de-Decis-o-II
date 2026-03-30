void main() {

//    3. Desenvolva um programa que pergunte a distância que um passageiro deseja percorrer em km.
//    Calcule o preço da passagem, cobrando R$ 0,50 por km para viagens de até de 200 km, e R$
//    0,45 para viagens mais longas.
//    Salvar o código como: viagens.java

    IO.println("Me diga a distância que irá percorrer: ");
    double distancia = Double.parseDouble(IO.readln());
    double valor_extra;

    if (distancia <= 200) {
        valor_extra = distancia * 0.50;
    } else {
        valor_extra = distancia * 0.45;
    }
    IO.println("O valor que irá pagar é de: "+valor_extra);
}
