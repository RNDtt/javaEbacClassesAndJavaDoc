package teste;

/**
 * comentario java doc embora nao saiba exatamente o que colocar no mesmo 
 * <div>teste de texto div</div>
 * <a href="https://youtu.be/LACbVhgtx9I?si=B_OJrx611qtjipFk">teste link favor clicar</a>
 * @deprecated
 * @see cidade 
 * 
 * @author João-Pedro;
 * @version 1.0
 */
public class Classe1 {
 
    private String pessoa;

    private int codigo;

    private String cidade;

    private int cep;

    private int getCep(){

        return "Seu cep é " + cep;
    }
    private void setcep(int newCep){
        this.cep = newCep;
    }

}
