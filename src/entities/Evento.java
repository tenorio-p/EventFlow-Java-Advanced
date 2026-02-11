package entities;

import exceptions.DataInvalidaException;
import services.Promocional;

import java.time.LocalDateTime;

public abstract class Evento implements Promocional {
    private String nome;
    private String local;
    private LocalDateTime dataHora;
    private double precoBase;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        this.precoBase = precoBase;
    }

    public Evento(String nome, String local, LocalDateTime dataHora, double precoBase) {
        if (dataHora.isBefore(LocalDateTime.now())) {
            throw new DataInvalidaException("O evento não pode ser marcado para uma data passada!");
        }
        if (precoBase < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo!");
        }
        this.nome = nome;
        this.local = local;
        this.dataHora = dataHora;
        this.precoBase = precoBase;
    }

    public abstract double calcularPrecoFinal();

}
