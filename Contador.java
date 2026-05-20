public class Contador {
    public static void main(String[] args) {
        try {
            if (args.length < 2) {
                exibirUso();
                return;
            }

            int parametroUm = Integer.parseInt(args[0]);
            int parametroDois = Integer.parseInt(args[1]);

            contar(parametroUm, parametroDois);
        } catch (ParametrosInvalidosException e) {
            System.err.println("Erro: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Erro: parâmetros inválidos. Ambos devem ser números inteiros.");
            exibirUso();
        }
    }

    private static void exibirUso() {
        System.err.println("Uso correto:");
        System.err.println("  java Contador <parametroUm> <parametroDois>");
        System.err.println("Exemplo:");
        System.err.println("  java Contador 12 30");
    }

    static void contar(int parametroUm, int parametroDois) throws ParametrosInvalidosException {
        if (parametroUm > parametroDois) {
            throw new ParametrosInvalidosException("O segundo parâmetro deve ser maior que o primeiro");
        }
        if (parametroUm == parametroDois) {
            throw new ParametrosInvalidosException("Os parâmetros não podem ser iguais; o segundo deve ser maior que o primeiro");
        }

        int contagem = parametroDois - parametroUm;
        for (int i = 1; i <= contagem; i++) {
            System.out.println("Imprimindo o número " + i);
        }
    }
}
