package entities;

import java.time.LocalDateTime;

public class Teatro extends Evento{

    public Teatro(String nome, String local, LocalDateTime dataHora, double precoBase) {
        super(nome, local, dataHora, precoBase);
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoBase();
    }

    @Override
    public double aplicarDesconto(double porcentagem) {
        return getPrecoBase();
    }
}
