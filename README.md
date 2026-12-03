# Sistema Solar 3D

Extraia o ZIP inteiro e abra **Abrir.bat**. É necessário Java 17 ou superior de 64 bits no Windows. O LWJGL já está incluído.

- Setas giram e inclinam a cena.
- Roda do mouse ajusta o zoom.
- Espaço pausa ou retoma a animação.
- Esc fecha a janela.

O código está em `SistemaSolar.java`. Para recompilar após editar, use um JDK e execute `javac --release 17 -encoding UTF-8 -cp "lib/*" -d classes SistemaSolar.java` na pasta do projeto.

## Resumo técnico

Os oito planetas e o Sol são esferas formadas por faixas de latitude e longitude. A órbita está no plano XY. Para cada planeta, o tempo determina o ângulo θ e a posição é (d cos θ, d sen θ, 0), sendo d a distância ao Sol. As setas alteram os ângulos de visualização e a roda ajusta a área visível da projeção ortográfica. Os tamanhos, as distâncias e as velocidades foram simplificados.

Para demonstrar em sala, mostre Saturno, gire a cena, pause as órbitas e aproxime a imagem. No código, mostre como as funções seno e cosseno são usadas para posicionar os planetas.
