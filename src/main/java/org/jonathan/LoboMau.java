package org.jonathan;
/**
 * <p>Classe que representa um objeto Lobo Mau</p>
 * @version 1.0
 * @author jonathan_uber
 * @since 2025-11-25
 */
public class LoboMau {

    /**
     * Metodo que realiza a ação de soprar em alguma casa
     * @param casaAlvo recebe como parâmetro qualquer objeto que estende a Classe Abstrata Casa e que aplique seus metodos.
     * @see Casa#resisteAoSopro(int) Referencia o metodo resiste ao sopro para verificar se o sopro foi forte
     */
    public void soprar(Casa casaAlvo){
        System.out.println("Lobo Mau soprando na casa de " + casaAlvo.getMaterial());
    }

    /**
     * Metodo que retorna a força do sopro do Lobo Mau
     * @return retorna um valor inteiro, equivalente a sua força do sopro
     */
    public int getForcaDoSopro(){
        return 100;
    }
}
