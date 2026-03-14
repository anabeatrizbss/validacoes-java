package util;

public class Validacoes {

    public static boolean alturaValida(int altura)
        return !(altura == null || 
                 altura.trim().isEmpty() ||
                 altura >1,86 && altura <1,54);
    
    }

    public static String mensagemErroAltura(int altura){
        if( altura == null || altura.trim().isEmpty()){
          return "Erro: A altura não pode estar vazia";
        } else if (altura > 2026) {
            return "Erro: Altura invalida";
        } else if (altura < 1884 ) {
            return "Erro: Altura invalida";
        }
            return "";
    }


    public static boolean alturaValida(String altura)
        return !(altura == null || 
                 altura.trim().isEmpty() ||
                 altura.matches(regex: ".\\d+."));
    
    

    public static String mensagemErroAltura(String altura){
        if( altura == null || altura.trim().isEmpty()){
          return "Erro: A altura não pode estar vazia";
        } else if (altura.matches(: ".\\d+.")) {
        return "Erro: A altura não pode conter letras";
        }
            return "";

   }
}