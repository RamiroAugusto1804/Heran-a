public class Main {
    public static void main(String[] args) {

        Veiculo[] veiculos = new Veiculo[3];

        veiculos[0] = new Carro("Toyota", "Corolla", 4);
        veiculos[1] = new Moto("Honda", "CB 500", 500);
        veiculos[2] = new Carro("Fiat", "Argo", 4);

        
        for (Veiculo v : veiculos) {
            v.exibirInfo();
        }
    }
}

