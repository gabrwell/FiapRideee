import model.Veiculo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {



        Veiculo v1 = new Veiculo("Carlos da Silva", "ABC-1234");

        exibirStatus(v1);

        System.out.println("\n OPERAÇÕES ");
        v1.adicionarCombustivel(60.0);
        v1.gastarCombustivel(15.5);
        v1.gastarCombustivel(100.0); // Teste de erro proposital

        System.out.println("STATUS FINAL ");
        exibirStatus(v1);
    }

    public static void exibirStatus(Veiculo v) {
        System.out.println("Proprietário: " + v.getIndividuo());
        System.out.println("Placa:        " + v.getPlaca());
        System.out.printf("Combustível:  %.2f", v.getCombustivel());
    }
}
