void main() {
    IO.println("----Tabuada----");
    // esse comando serve pra colocar a leitura do numero e o read ao mesmo tempo
    int num = Integer.parseInt(IO.readln("Digite o número da tabuada:"));
    int i = 1;

    while(i<=10){
        IO.println(i+" x "+num+" = "+(i*num));

        //Sao duas forma de colocar i = 1
        //i++
        //i= i+1
        i = i+1;
    }
    IO.println("----Tabuada Finalizada----");
}