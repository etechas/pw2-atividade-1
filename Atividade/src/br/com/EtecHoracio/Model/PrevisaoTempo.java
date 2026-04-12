package br.com.EtecHoracio.Model;

import br.com.EtecHoracio.EnumeracaoPrevisaoTempo.DiaDaSemana;
import br.com.EtecHoracio.EnumeracaoPrevisaoTempo.DirecaoVento;
import br.com.EtecHoracio.EnumeracaoPrevisaoTempo.FasesLua;

public class PrevisaoTempo {
    public DiaDaSemana dias_previsao;
    public String cidade;
    public String estado;
    public double temperatura;
    public double chance_de_chuva;
    public String info_previsao;
    public DirecaoVento direcao_do_vento;
    public double umidade_do_ar;
    public FasesLua fase_da_lua;
}
