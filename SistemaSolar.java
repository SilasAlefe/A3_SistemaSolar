import org.lwjgl.opengl.GL;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;

public class SistemaSolar {
    // Mercúrio, Vênus, Terra, Marte, Júpiter, Saturno, Urano e Netuno.
    static final double[] ORBITAS = {4, 6, 8.3, 10.7, 14, 18, 22, 26};
    static final double[] RAIOS = {.32, .53, .60, .43, 1.32, 1.05, .77, .73};
    static final int[] CORES = {0xb4a79d, 0xeac28b, 0x579eef, 0xd87352,
                                0xd2a281, 0xe9c890, 0x83d4df, 0x5279dd};
    static boolean pausa;
    static double zoom = 29;
    public static void main(String[] args) {
        if (!glfwInit()) throw new IllegalStateException("Falha ao iniciar o GLFW");
        try {
            boolean teste = args.length > 0 && args[0].equals("--teste");
            if (teste) glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
            long janela = glfwCreateWindow(1000, 650, "Sistema Solar | Setas, roda e Espaço", 0, 0);
            if (janela == 0) throw new IllegalStateException("Falha ao abrir a janela");
            glfwMakeContextCurrent(janela);
            GL.createCapabilities();
            glfwSwapInterval(1);
            glfwSetScrollCallback(janela, (w, x, y) -> zoom = Math.max(8, Math.min(60, zoom - 2 * y)));
            glfwSetKeyCallback(janela, (w, tecla, codigo, acao, mods) -> {
                if (tecla == GLFW_KEY_SPACE && acao == GLFW_PRESS) pausa = !pausa;
                if (tecla == GLFW_KEY_ESCAPE && acao == GLFW_PRESS) glfwSetWindowShouldClose(w, true);
            });
            glEnable(GL_DEPTH_TEST);
            glClearColor(.025f, .035f, .085f, 1);
            int[] largura = new int[1], altura = new int[1];
            double tempo = 0, giro = 0, inclinacao = 55, anterior = glfwGetTime();
            do {
                glfwPollEvents();
                double agora = glfwGetTime();
                double dt = Math.min(agora - anterior, .05);
                anterior = agora;
                if (!pausa) tempo += dt;
                giro += 65 * dt * (glfwGetKey(janela, GLFW_KEY_RIGHT) - glfwGetKey(janela, GLFW_KEY_LEFT));
                inclinacao += 55 * dt * (glfwGetKey(janela, GLFW_KEY_UP) - glfwGetKey(janela, GLFW_KEY_DOWN));
                glfwGetFramebufferSize(janela, largura, altura);
                if (largura[0] == 0 || altura[0] == 0) continue;
                glViewport(0, 0, largura[0], altura[0]);
                glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
                glLoadIdentity();
                double aspecto = (double) largura[0] / altura[0];
                double x = zoom * Math.max(1, aspecto), y = zoom * Math.max(1, 1 / aspecto);
                glOrtho(-x, x, -y, y, -80, 80);
                glRotated(inclinacao, 1, 0, 0);
                glRotated(giro, 0, 0, 1);
                esfera(2.3, 0xffbf45);
                for (int i = 0; i < ORBITAS.length; i++) {
                    glColor3f(.23f, .29f, .43f);
                    circulo(ORBITAS[i]);
                    double angulo = i * 2.4 + tempo * 1.6 / (1 + i);
                    glPushMatrix();
                    glTranslated(ORBITAS[i] * Math.cos(angulo), ORBITAS[i] * Math.sin(angulo), 0);
                    esfera(RAIOS[i], CORES[i]);
                    if (i == 5) {
                        glRotated(24, 1, 0, 0);
                        glColor3f(.8f, .7f, .5f);
                        for (int j = 0; j < 5; j++) circulo(1.5 + .11 * j);
                    }
                    glPopMatrix();
                }
                glfwSwapBuffers(janela);
                if (teste && glGetError() != GL_NO_ERROR) throw new IllegalStateException("Erro OpenGL");
            } while (!teste && !glfwWindowShouldClose(janela));
        } finally {
            glfwTerminate();
        }
    }

    static void circulo(double raio) {
        glBegin(GL_LINE_LOOP);
        for (int i = 0; i < 96; i++) vertice(raio, 0, i * Math.PI / 48, 0);
        glEnd();
    }

    static void esfera(double raio, int cor) {
        for (int faixa = 0; faixa < 16; faixa++) {
            glBegin(GL_QUAD_STRIP);
            for (int setor = 0; setor <= 24; setor++) {
                double longitude = setor * Math.PI / 12;
                for (int lado = 0; lado < 2; lado++) {
                    double latitude = (faixa + lado - 8) * Math.PI / 16;
                    vertice(raio, latitude, longitude, cor);
                }
            }
            glEnd();
        }
    }
    static void vertice(double raio, double latitude, double longitude, int cor) {
        double z = Math.sin(latitude), luz = .7 + .3 * z;
        if (cor != 0) glColor3d((cor >> 16) * luz / 255, ((cor >> 8) & 255) * luz / 255, (cor & 255) * luz / 255);
        glVertex3d(raio * Math.cos(latitude) * Math.cos(longitude),
                   raio * Math.cos(latitude) * Math.sin(longitude), raio * z);
    }
}
