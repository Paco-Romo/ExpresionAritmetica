import java.util.Stack;
public class ExpresionAritmetica {

    //Variables
    private String expresionAritmetica;


    public ExpresionAritmetica(String expresionAritmetica) {
        this.expresionAritmetica = expresionAritmetica;
    }

    public String toPostFija() {

        StringBuilder salida = new StringBuilder();
        Stack<Character> pila = new Stack<>();
        String expresion = expresionAritmetica.replaceAll("\\s+", "");

        for (int i = 0; i < expresion.length(); i++) {
            char c = expresion.charAt(i);

            if (Character.isDigit(c) || c == '.') {
                StringBuilder numero = new StringBuilder();
                while (i < expresion.length() && (Character.isDigit(expresion.charAt(i)) || expresion.charAt(i) == '.')) {
                    numero.append(expresion.charAt(i));
                    i++;
                }
                i--;
                salida.append(numero).append(" ");
            }

            else if (c == '(') {
                pila.push(c);
            }

            else if (c == ')') {
                while (!pila.isEmpty() && pila.peek() != '(') {
                    salida.append(pila.pop()).append(" ");
                }
                if (!pila.isEmpty()) {
                    pila.pop();
                }
            }

            else if (esOperador(c)) {
                if (c == '-' && (i == 0 || expresion.charAt(i - 1) == '(' || esOperador(expresion.charAt(i - 1)))) {
                    salida.append("0 ");
                }
                while (!pila.isEmpty() && pila.peek() != '(' &&
                        precedencia(pila.peek()) >= precedencia(c)) {
                    salida.append(pila.pop()).append(" ");
                }
                pila.push(c);
            }
        }

        while (!pila.isEmpty()) {
            salida.append(pila.pop()).append(" ");
        }

        return salida.toString().trim();
    }

    public float calcularExpresionAritmetica() {
        if (!validar()) {
            throw new ArithmeticException("Error: division entre 0");
        }

        String expresionPostFija = toPostFija();
        Stack<Float> pila = new Stack<>();
        String[] pedacitos = expresionPostFija.split("\\s+");

        for (String pedazo : pedacitos) {
            if (esNumero(pedazo)) {
                pila.push(Float.parseFloat(pedazo));
            } else if (pedazo.length() == 1 && esOperador(pedazo.charAt(0))) {
                float b = pila.pop();
                float a = pila.pop();
                float resultado = 0;

                switch (pedazo.charAt(0)) {
                    case '+': resultado = a + b; break;
                    case '-': resultado = a - b; break;
                    case '*': resultado = a * b; break;
                    case '/': resultado = a / b; break;
                    case '^': resultado = (float) Math.pow(a, b); break;
                }
                pila.push(resultado);
            }
        }

        return pila.pop();
    }

    private boolean validar(){
        String expresionPostFija = toPostFija();
        if (expresionPostFija.isEmpty()) {
            return false;
        }

        Stack<Float> pila = new Stack<>();
        String[] pedacitos = expresionPostFija.split("\\s+");

        try {
            for (String pedazo : pedacitos) {
                if (esNumero(pedazo)) {
                    pila.push(Float.parseFloat(pedazo));
                } else if (pedazo.length() == 1 && esOperador(pedazo.charAt(0))) {
                    float b = pila.pop();
                    float a = pila.pop();

                    if (pedazo.charAt(0) == '/' && b == 0) {
                        return false;
                    }

                    float resultado = 0;
                    switch (pedazo.charAt(0)) {
                        case '+': resultado = a + b; break;
                        case '-': resultado = a - b; break;
                        case '*': resultado = a * b; break;
                        case '/': resultado = a / b; break;
                        case '^': resultado = (float) Math.pow(a, b); break;
                    }
                    pila.push(resultado);
                }
            }
        } catch (Exception e) {
            return false;
        }

        return pila.size() == 1;
    }

    public boolean validarExpresionAritmetica(String expresionAritmetica){
        //Todo: validar la expresión aritmética -Paco
        return true;
    }

    //metodos de apoyo para convertir de infija a postfija
    private boolean esOperador(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    private int precedencia(char op) {
        switch (op) {
            case '+': case '-': return 1;
            case '*': case '/': return 2;
            case '^': return 3;
            default: return 0;
        }
    }

    private boolean esNumero(String token) {
        try {
            Float.parseFloat(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}
