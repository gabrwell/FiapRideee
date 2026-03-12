package model;

public class Veiculo {

     // Atributos privados conforme o diagrama (-)
        private String individuo;
        private String placa;
        private double combustivel;

    public Veiculo(String individuo, String placa) {
        this.individuo = individuo;
        this.placa = placa;
    }

    // Métodos Getters e Setters conforme o diagrama

        private void setIndividuo(String individuo) {
            this.individuo = individuo;
        }

        public String getIndividuo() {
            return individuo;
        }

        private void setPlaca(String placa) {
            this.placa = placa;
        }

        public String getPlaca() {
            return placa;
        }

        private void setCombustivel(double gas) {
            this.combustivel = gas;
        }

        public double getCombustivel() {
            return combustivel;
        }
        // meotodo que adiciona os combustiveis
        public void adicionarCombustivel(double quantidade) {
            if (quantidade > 0) {
                this.combustivel += quantidade;
                System.out.println("Abastecimento realizado: +" + quantidade + "L");
            } else {
                System.out.println("Erro: Quantidade de abastecimento deve ser positiva.");
            }
        }
        // metodo  que mostra o combustivel gasto
        public void gastarCombustivel(double quantidade) {
            if (quantidade > 0 && this.combustivel >= quantidade) {
                this.combustivel -= quantidade;
                System.out.println("Combustível gasto: -" + quantidade + "L");
            } else {
                System.out.println("Erro: Combustível insuficiente ou valor inválido.");
            }
        }
}
