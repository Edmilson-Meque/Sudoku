# Sudoku Terminal - DIO Project

Este é um projeto de Sudoku jogável via terminal, desenvolvido como parte do desafio da plataforma [Digital Innovation One (DIO)](https://www.dio.me/).

## ▶️ Como Executar

1. Compile os arquivos:
```bash
javac MainTerminal.java SudokuGame.java Cell.java
```

2. Execute com os argumentos do tabuleiro inicial:
```bash
java MainTerminal 0,0;4,false 1,0;7,false 2,0;9,true ...
```

As células fixas não podem ser alteradas. As células livres podem ser preenchidas.
