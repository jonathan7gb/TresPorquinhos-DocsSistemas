package org.jonathan;
/**
 * <p>Classe que representa um objeto do tipo Porquinho</p>
 * @version 1.0
 * @author jonathan_uber
 * @since 2025-11-25
 */
public class Porquinho {

    /**
     * Metodo que o porquinho realiza a ação de construir uma casa
     * @param tipoCasa recebe como parâmetro qualquer objeto que estende a Classe Abstrata Casa e que aplique seus metodos.
     * @see Casa#resisteAoSopro(int) verifica se a casa resiste ao sopro do Lobo Mau
     */
    public void construir(Casa tipoCasa){
        System.out.println("Porquinho está construindo sua casa de " + tipoCasa.getMaterial());
    }

    /**
     * Metodo que realiza a ação de fugir de sua casa
     * @param porquinhoAlvo recebe um objeto porquinho, do tipo Porquinho, no qual está fugindo
     * @deprecated Use a casa mais próxima de você para se salvar do Lobo Mau
     */
    public void fugir(Porquinho porquinhoAlvo){
        System.out.println(porquinhoAlvo.getNome() + " fugindo");
    }

    /**
     * Metodo que retorna o nome do porquinho
     * @return retorna uma string com o nome do porquinho
     */
    public String getNome(){
        return "Porquinho Feio";
    }
}
