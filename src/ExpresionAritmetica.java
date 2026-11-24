public class ExpresionAritmetica {

    //Variables
    private String expresionAritmetica;


    public ExpresionAritmetica(String expresionAritmetica) {
        this.expresionAritmetica = expresionAritmetica;
    }

    public String toPostFija() {
        //Todo: Convertir de infija a postfija usando pilas -Juam
        return null;
    }

    public float calcularExpresionAritmetica() {
        String expresionPostFija = toPostFija();
        //Todo: Usar la expresion postfija para calcular su resultado, utilizando pilas - Juam
        return 0;
    }

    private boolean validar(){
        //Todo: validar cosas como dividir entre 0 -Juam
        return false;
    }

    public boolean validarExpresionAritmetica(String expresionAritmetica){
        //Todo: validar la expresión aritmética -Paco
        return true;
    }

}
