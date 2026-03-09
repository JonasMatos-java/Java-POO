package br.com.musicyello.calculos;

import br.com.musicyello.interfaces.Classificavel;

public class FiltroRecomendado {

    public void filtra (Classificavel classificavel){
        int classificacao = classificavel.getClassificacao();
          if(classificacao >= 4){
              System.out.println("Está entre os melhores!");
          }else if(classificacao >=2 ){
              System.out.println("Muito bem avaliado!!");
          }else{
              System.out.println("Veja depois");
          }

    }
}
