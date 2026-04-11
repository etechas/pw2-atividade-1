package br.com.etec.horacio.model;

import br.com.etec.horacio.enums.DificuldadeExFisicoEnum;
import br.com.etec.horacio.enums.GrupoMEnum;

public class ExFIsico {
    public String nome;
    public GrupoMEnum grupo_muscular;
    public String descricao;
    public DificuldadeExFisicoEnum dificuldade;
    public int repeticao;
    public int carga;
    public Avaliacao avaliacao;
    public String titulo;
}
