package entities;

import java.time.LocalDateTime;

public class Show extends Evento {

    public Show(String nome, String local, LocalDateTime dataHora, double precoBase) {
        super(nome, local, dataHora, precoBase);
    }

    @Override
    public double calcularPrecoFinal() {
        // Taxinha de 10% de conveniência
        return getPrecoBase() * 1.10;
    }

    @Override
    public double aplicarDesconto(double porcentagem) {
        if (porcentagem > 50) {
            throw new IllegalArgumentException("Desconto muito alto! Limite de 50%.");
        }
        double novoPreco = getPrecoBase() - (getPrecoBase() * (porcentagem / 100));
        setPrecoBase(novoPreco); // Altera o atributo na classe pai
        return novoPreco;
    }
}
