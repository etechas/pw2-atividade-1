package br.com.etec.horacio.model;

import br.com.etec.horacio.enums.DiasEnum;
import br.com.etec.horacio.enums.DirecaoEnum;
import br.com.etec.horacio.enums.FasesLuaEnum;

import java.time.LocalDateTime;

public class PrevisaoTempo {
    public DirecaoEnum direcao;
    public FasesLuaEnum fases_da_lua;
    public double chuva_mm;
    public int chuva_porcentagem;
    public String descricao;
    public int umidade_ar_porcentagem;
    public double temperatura;
    public DiasEnum dias_semana;
    public LocalDateTime tempo_local_e_data;

}
