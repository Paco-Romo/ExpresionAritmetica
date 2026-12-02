import java.util.Stack;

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
        if (expresionAritmetica == null || expresionAritmetica.trim().isEmpty())
            return false;

        Stack<Character> pila = new Stack<>();
        boolean esperandoOperando = true;

        for (int i = 0; i < expresionAritmetica.length(); i++) {

            char caracter = expresionAritmetica.charAt(i);
            if (Character.isWhitespace(caracter))
                continue;

            if (caracter >= '0' && caracter <= '9') {
                if (!esperandoOperando)
                    return false;
                esperandoOperando = false;
            } else if (caracter == '(') {
                if (!esperandoOperando)
                    return false;
                pila.push(caracter);
                esperandoOperando = true;
            } else if (caracter == ')') {
                if (esperandoOperando || pila.isEmpty())
                    return false;
                pila.pop();
                esperandoOperando = false;
            } else if (caracter == '+' || caracter == '-' ||
                    caracter == '*' || caracter == '/') {
                if (esperandoOperando)
                    return false;
                esperandoOperando = true;
            } else {
                return false;
            }
        }
        return !esperandoOperando && pila.isEmpty();
    }

}
