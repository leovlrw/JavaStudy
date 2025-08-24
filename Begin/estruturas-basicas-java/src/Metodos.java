public class Metodos {
    public static void main(String[] args) {
        // ativarSoneca();
        // String mensagemDoAlarme = agendarAlarme(12, 30); //argumentos são os valores que eu passo para o método

        // System.out.println(mensagemDoAlarme);

        // enviarSaudacao();
        // saudacaoPersonalizada("Leonardo");
        // int resultadoSoma = somar(13,100);
        // System.out.println("O resultado da soma é: " + resultadoSoma);

         String statusIdade1 = verificarMaioridade(12);
         String statusIdade2 = verificarMaioridade(22);

         System.out.println(statusIdade1);
         System.out.println(statusIdade2);


         }

    /*
     * Sintaxe de declaração do métodos no Java:
     * <tipo de retorno do metodo> identificador (parâmetro){
     * <bloco de comandos>
     * 
     * }
     */

    static void ativarSoneca() {
        System.out.println("Só mais 5 minutinhos");
    }

    static String agendarAlarme(int hora, int minutos){

        return "Seu alarme foi configurado às " + hora + ":" + minutos;
    }

    static void enviarSaudacao(){
        System.out.println("Olá, seja bem-vindo ao programa!");
    }

    static void saudacaoPersonalizada(String nome){
        System.out.println("Olá " + nome + ",tenha uma ótima noite!");
    }

    static int somar(int numA, int numB){
        int resultado = numA + numB;
        return resultado;
    }


    static String verificarMaioridade(int idade){
        if(idade>=18){
            return "É maior de idade";
        }else{
            return "É menor de idade";
        }
    
    }

}
 