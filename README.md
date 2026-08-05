# Escola_De_Musica-POO

![Java](https://img.shields.io/badge/Java-007396?style=for-the-badge&logo=java&logoColor=white)

Atividade de Escola de Musiva em Java.

---

## Descrição
Projeto em Java que modela instrumentos musicais usando herança e polimorfismo. O ponto de entrada é a classe `EscolaMusica` que monta um conjunto de instrumentos, afina-os, toca-os e exibe informações de um instrumento.

---

## Arquivos principais encontrados
- InstrumentoMusical.java — classe abstrata com campos (nome, material, quantidadeCordas), métodos abstratos `afinar()` e `tocar()` e método concreto `mostrarInformacoes()`.
- ViolaoExercicio.java — subclasse de `InstrumentoMusical` que implementa `afinar()` e `tocar()`.
- PianoExercicio.java — subclasse de `InstrumentoMusical` que implementa `afinar()` e `tocar()`.
- BateriaExercicio.java — subclasse de `InstrumentoMusical` que implementa `afinar()` e `tocar()`.
- SaxofoneExercicio.java — subclasse de `InstrumentoMusical` que implementa `afinar()` e `tocar()`.
- EscolaMusica.java — classe com `main` que instancia os instrumentos, chama `afinar()`, `tocar()` e `mostrarInformacoes()`.

---

## Como executar
Compile os arquivos .java e execute a classe `EscolaMusica`. Exemplo (no diretório do projeto):

javac *.java
java atividadeN2.EscolaMusica

---

Status: atividade de exercício em Java.
