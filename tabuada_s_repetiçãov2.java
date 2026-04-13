void main() {
    IO.println("----Tabuada----");
    int num = Integer.parseInt(IO.readln("Digite o núero da tabuada:"));

    for (int i = 0; i <10;i++) {
        IO.println((i + 1) + " X " + num + " = " + (num * (i + 1)));
    }
    IO.println("----Tabuada Finalizada----");
}