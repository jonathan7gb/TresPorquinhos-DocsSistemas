package org.jonathan;
/**
 * <p>Classe Abstrata que representa uma Casa</p>
 * @version 1.0
 * @author jonathan_uber
 * @since 2025-11-25
 */
public abstract class Casa {

    /**
     * Metodo Abstrato que retorna o Material da Casa (String)
     * @return material da casa
     */
    public String getMaterial(){
      return "";
    }

    /**
     * Metodo que verifica se a casa resiste a força do sopro aplicada
     * @param forcaDoSopro medição da forca do sopro (quantidade)
     * @return true caso resista, false caso não resista a força do sopro
     */
    public boolean resisteAoSopro(int forcaDoSopro){
        return true;
    }


    /**
     * Metodo que retorna o status atual da casa
     * @return "Em Pé" caso esteja em boas condições; "Destruída" caso esteja sem condições de moradia;
     */
    public String getStatusAtual(){
        return "De Pé";
    }
}
