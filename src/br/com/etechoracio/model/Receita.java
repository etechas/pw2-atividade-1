package br.com.etechoracio.model;

import br.com.etechoracio.enums.DificuldadeEnum;

public class Receita {
    public String nome;
    public DificuldadeEnum dificuldade;
    public Ingrediente ingrediente1;
    public Ingrediente ingrediente2;
    public ModoPreparo modoPreparo;
    public Categoria categoria;
}
