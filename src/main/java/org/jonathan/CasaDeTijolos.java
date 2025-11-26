package org.jonathan;
/**
 * <p>Classe que representa um objeto do tipo CasaDeTijolos</p>
 * @version 1.0
 * @author jonathan_uber
 * @since 2025-11-25
 */
public class CasaDeTijolos extends Casa{

    /**
     * Metodo que retorna o Material da Casa (String)
     * @return material da casa -> Tijolo nesse caso
     */
    @Override
    public String getMaterial() {
        return "Tijolo";
    }

    /**
     * Metodo que verifica se a casa resiste a força do sopro aplicada
     * @param forcaDoSopro medição da forca do sopro (quantidade)
     * @return true se a força for menor que 100, false caso não resista a força do sopro (mais de 100)
     */
    public boolean resisteAoSopro(int forcaDoSopro){
        if(forcaDoSopro > 150){
            return false;
        }else{
            return true;
        }
    }


    /**
     * Metodo que retorna o status atual da casa
     * @return "Em Pé" caso esteja em boas condições; "Destruída" caso esteja sem condições de moradia;
     */
    public String getStatusAtual(){
        boolean resiste = resisteAoSopro(120);
        if(resiste){
            return "Em Pé";
        }else{
            return "Destruída";
        }
    }
}
