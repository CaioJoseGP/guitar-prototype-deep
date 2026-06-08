import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ViolaoRegistry fabrica = new ViolaoRegistry();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Sistema de Pedidos - Fábrica de Violões (Deep Clone) ===");
        System.out.println("Modelos: Classico, Folk, Flet, Jumbo, 7Cordas, 12Cordas, Zero, DuploZero, TriploZero");
        System.out.print("Qual violão você deseja? (digite exatamente como escrito acima) ");
        
        String escolha = scanner.nextLine();
        Violao v1 = fabrica.getViolao(escolha);

        if (v1 != null) {
            System.out.println("\n[Fábrica]: Violão produzido com sucesso.");
            v1.exibirInfo();

            System.out.print("\nDeseja customizar o material da corda deste violão? (Sim/Não): ");
            String resposta = scanner.nextLine();

            if (resposta.equalsIgnoreCase("Sim")) {
                System.out.print("Digite o novo material: ");
                String novoMaterial = scanner.nextLine();
        
                v1.getTipoCorda().setMaterial(novoMaterial);
                
                System.out.println("\n--- Seu Violão Customizado ---");
                v1.exibirInfo();

                System.out.println("\n--- Verificação de Segurança (Protótipo na Fábrica) ---");
                Violao vOriginal = fabrica.getViolao(escolha);
                System.out.print("O protótipo original continua como: ");
                vOriginal.exibirInfo();
            }
        } else {
            System.out.println("Modelo inválido.");
        }

        scanner.close();
    }
}