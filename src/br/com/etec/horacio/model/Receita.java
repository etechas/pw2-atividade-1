package br.com.etec.horacio.model;

import br.com.etec.horacio.enums.DificuldadeEnum;
import br.com.etec.horacio.enums.PrecoEnum;

import java.time.LocalTime;

public class Receita {
    public String titulo;
    public String autor;
    public LocalTime tempo_preparo;
    public Avaliacao avaliacao;
    public DificuldadeEnum dificuldade_preparo;
    public PrecoEnum preco;
    public int porcao;
}
