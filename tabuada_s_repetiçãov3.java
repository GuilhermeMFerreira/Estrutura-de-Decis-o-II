void main() {
  IO.println("----Tabuada----");
  int num = Integer.parseInt(IO.readln("Digite o núero da tabuada:"));
  int i = 0;
  do {
    IO.println((i + 1) + " X " + num + " = " + (num * (i + 1)));
  i++;
  } while (i<10);
  IO.println("----Tabuada Finalizada----");
}