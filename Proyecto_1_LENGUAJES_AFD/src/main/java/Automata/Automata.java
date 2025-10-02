package Automata;

import java.util.ArrayList;

public class Automata {

    private final int[][] TRANSICIONES = new int[17][12];
    private int estadoActual = 0;
    private int estadoAnterior = 0;
    private int fila = 1;
    private int columna = 0;
    private final String[] PALABRAS_RESERVADAS = {"Julio", "si", "SI", "entonces", "ENTONCES", "para", "PARA", "escribir", "ESCRIBIR"};
    private final char[] SIGNOS_DE_PUNTUACION = {'.', ',', ':', ';'};
    private final char[] OPERADORES_ARITMETICOS = {'+', '-', '*', '/', '%', '='};
    private final char[] SIGNOS_DE_AGRUPACION = {'(', ')', '[', ']', '{', '}'};
    private ArrayList<Token> listaTokens = new ArrayList<>();
    private ArrayList<Token> listaErrores = new ArrayList<>();
    private ArrayList<String> listaTransiciones = new ArrayList<>();//se van a guardar todas las transicines despues de analizar
    private ArrayList<String> listaPasoAPaso = new ArrayList<>();
    private TipoToken tipoAnalizando;

    int filaInicial = 0;
    int columnaInicial = 0;
    private String texto = "";
    private int posicion = 0;         // posición actual en el texto
    private String lexema = "";
    private boolean analizando = false;
    //va a ser true mientras el automata siga leyendo el texto y false cuando termine o cuando no tenga texto

    private boolean estadoInicial = true;//es true cuando termina de leer un token

    //TIPOS DE CARACTERES POSIBLES    
    // 0 = letras 
    // 1 = numeros 
    // 2 = punto 
    // 3 = comilla 
    // 4 = coment linea 
    // 5 = coment bloque inicio 
    // 6 = coment bloque fin 
    // 7 = puntuacion  public void Analizar(String texto) {    
    // 8 = operador 
    // 9 = agrupacion
    // 10 = espacio
    // 11 = salto de linea
    public Automata() {

        //ESTADO q0
        TRANSICIONES[0][0] = 1;//estado 1
        TRANSICIONES[0][1] = 2;//estado 2
        TRANSICIONES[0][2] = 11;//estado 11
        TRANSICIONES[0][3] = 5;//estado 5
        TRANSICIONES[0][4] = 8;//estado 8
        TRANSICIONES[0][5] = 9;//estado 9
        TRANSICIONES[0][6] = -1;//error
        TRANSICIONES[0][7] = 11;//estado 11
        TRANSICIONES[0][8] = 12;//esatdo12
        TRANSICIONES[0][9] = 13;//estado13
        TRANSICIONES[0][10] = 14;//esatdo14
        TRANSICIONES[0][11] = 15;//estado15

        //ESTADO q1
        TRANSICIONES[1][0] = 1;
        TRANSICIONES[1][1] = 1;
        TRANSICIONES[1][2] = -1;
        TRANSICIONES[1][3] = -1;
        TRANSICIONES[1][4] = -1;
        TRANSICIONES[1][5] = -1;
        TRANSICIONES[1][6] = -1;
        TRANSICIONES[1][7] = -1;
        TRANSICIONES[1][8] = -1;
        TRANSICIONES[1][9] = -1;
        TRANSICIONES[1][10] = -1;
        TRANSICIONES[1][11] = -1;

        //ESTADO q2
        TRANSICIONES[2][0] = -1;
        TRANSICIONES[2][1] = 2;
        TRANSICIONES[2][2] = 3;
        TRANSICIONES[2][3] = -1;
        TRANSICIONES[2][4] = -1;
        TRANSICIONES[2][5] = -1;
        TRANSICIONES[2][6] = -1;
        TRANSICIONES[2][7] = -1;
        TRANSICIONES[2][8] = -1;
        TRANSICIONES[2][9] = -1;
        TRANSICIONES[2][10] = -1;
        TRANSICIONES[2][11] = -1;

        //ESTADO q3
        TRANSICIONES[3][0] = -1;
        TRANSICIONES[3][1] = 4;
        TRANSICIONES[3][2] = -1;
        TRANSICIONES[3][3] = -1;
        TRANSICIONES[3][4] = -1;
        TRANSICIONES[3][5] = -1;
        TRANSICIONES[3][6] = -1;
        TRANSICIONES[3][7] = -1;
        TRANSICIONES[3][8] = -1;
        TRANSICIONES[3][9] = -1;
        TRANSICIONES[3][10] = -1;
        TRANSICIONES[3][11] = -1;

        //ESTADO q4
        TRANSICIONES[4][0] = -1;
        TRANSICIONES[4][1] = 4;
        TRANSICIONES[4][2] = -1;
        TRANSICIONES[4][3] = -1;
        TRANSICIONES[4][4] = -1;
        TRANSICIONES[4][5] = -1;
        TRANSICIONES[4][6] = -1;
        TRANSICIONES[4][7] = -1;
        TRANSICIONES[4][8] = -1;
        TRANSICIONES[4][9] = -1;
        TRANSICIONES[4][10] = -1;
        TRANSICIONES[4][11] = -1;

        //ESTADO q5
        TRANSICIONES[5][0] = 6;
        TRANSICIONES[5][1] = 6;
        TRANSICIONES[5][2] = 6;
        TRANSICIONES[5][3] = 6;
        TRANSICIONES[5][4] = 6;
        TRANSICIONES[5][5] = 6;
        TRANSICIONES[5][6] = 6;
        TRANSICIONES[5][7] = 6;
        TRANSICIONES[5][8] = 6;
        TRANSICIONES[5][9] = 6;
        TRANSICIONES[5][10] = 6;
        TRANSICIONES[5][11] = -1;

        //ESTADO q6
        TRANSICIONES[6][0] = 6;
        TRANSICIONES[6][1] = 6;
        TRANSICIONES[6][2] = 6;
        TRANSICIONES[6][3] = 7;
        TRANSICIONES[6][4] = 6;
        TRANSICIONES[6][5] = 6;
        TRANSICIONES[6][6] = 6;
        TRANSICIONES[6][7] = 6;
        TRANSICIONES[6][8] = 6;
        TRANSICIONES[6][9] = 6;
        TRANSICIONES[6][10] = 6;
        TRANSICIONES[6][11] = -1;

        //ESTADO q7
        TRANSICIONES[7][0] = -1;
        TRANSICIONES[7][1] = -1;
        TRANSICIONES[7][2] = -1;
        TRANSICIONES[7][3] = -1;
        TRANSICIONES[7][4] = -1;
        TRANSICIONES[7][5] = -1;
        TRANSICIONES[7][6] = -1;
        TRANSICIONES[7][7] = -1;
        TRANSICIONES[7][8] = -1;
        TRANSICIONES[7][9] = -1;
        TRANSICIONES[7][10] = -1;
        TRANSICIONES[7][11] = -1;

        //ESTADO q8
        TRANSICIONES[8][0] = 8;
        TRANSICIONES[8][1] = 8;
        TRANSICIONES[8][2] = 8;
        TRANSICIONES[8][3] = 8;
        TRANSICIONES[8][4] = 8;
        TRANSICIONES[8][5] = 8;
        TRANSICIONES[8][6] = 8;
        TRANSICIONES[8][7] = 8;
        TRANSICIONES[8][8] = 8;
        TRANSICIONES[8][9] = 8;
        TRANSICIONES[8][10] = 8;
        TRANSICIONES[8][11] = -1;

        //ESTADO q9
        TRANSICIONES[9][0] = 9;
        TRANSICIONES[9][1] = 9;
        TRANSICIONES[9][2] = 9;
        TRANSICIONES[9][3] = 9;
        TRANSICIONES[9][4] = 9;
        TRANSICIONES[9][5] = 9;
        TRANSICIONES[9][6] = 10;
        TRANSICIONES[9][7] = 9;
        TRANSICIONES[9][8] = 9;
        TRANSICIONES[9][9] = 9;
        TRANSICIONES[9][10] = 9;
        TRANSICIONES[9][11] = 9;

        //ESTADO q10
        TRANSICIONES[10][0] = -1;
        TRANSICIONES[10][1] = -1;
        TRANSICIONES[10][2] = -1;
        TRANSICIONES[10][3] = -1;
        TRANSICIONES[10][4] = -1;
        TRANSICIONES[10][5] = -1;
        TRANSICIONES[10][6] = -1;
        TRANSICIONES[10][7] = -1;
        TRANSICIONES[10][8] = -1;
        TRANSICIONES[10][9] = -1;
        TRANSICIONES[10][10] = -1;
        TRANSICIONES[10][11] = -1;

        //ESTADO q11
        TRANSICIONES[11][0] = -1;
        TRANSICIONES[11][1] = -1;
        TRANSICIONES[11][2] = -1;
        TRANSICIONES[11][3] = -1;
        TRANSICIONES[11][4] = -1;
        TRANSICIONES[11][5] = -1;
        TRANSICIONES[11][6] = -1;
        TRANSICIONES[11][7] = -1;
        TRANSICIONES[11][8] = -1;
        TRANSICIONES[11][9] = -1;
        TRANSICIONES[11][10] = -1;
        TRANSICIONES[11][11] = -1;

        //ESTADO q12
        TRANSICIONES[12][0] = -1;
        TRANSICIONES[12][1] = -1;
        TRANSICIONES[12][2] = -1;
        TRANSICIONES[12][3] = -1;
        TRANSICIONES[12][4] = -1;
        TRANSICIONES[12][5] = -1;
        TRANSICIONES[12][6] = -1;
        TRANSICIONES[12][7] = -1;
        TRANSICIONES[12][8] = -1;
        TRANSICIONES[12][9] = -1;
        TRANSICIONES[12][10] = -1;
        TRANSICIONES[12][11] = -1;

        //ESTADO q13
        TRANSICIONES[13][0] = -1;
        TRANSICIONES[13][1] = -1;
        TRANSICIONES[13][2] = -1;
        TRANSICIONES[13][3] = -1;
        TRANSICIONES[13][4] = -1;
        TRANSICIONES[13][5] = -1;
        TRANSICIONES[13][6] = -1;
        TRANSICIONES[13][7] = -1;
        TRANSICIONES[13][8] = -1;
        TRANSICIONES[13][9] = -1;
        TRANSICIONES[13][10] = -1;
        TRANSICIONES[13][11] = -1;

        //ESTADO q14
        TRANSICIONES[14][0] = -1;
        TRANSICIONES[14][1] = -1;
        TRANSICIONES[14][2] = -1;
        TRANSICIONES[14][3] = -1;
        TRANSICIONES[14][4] = -1;
        TRANSICIONES[14][5] = -1;
        TRANSICIONES[14][6] = -1;
        TRANSICIONES[14][7] = -1;
        TRANSICIONES[14][8] = -1;
        TRANSICIONES[14][9] = -1;
        TRANSICIONES[14][10] = -1;
        TRANSICIONES[14][11] = -1;

        //ESTADO q15
        TRANSICIONES[15][0] = -1;
        TRANSICIONES[15][1] = -1;
        TRANSICIONES[15][2] = -1;
        TRANSICIONES[15][3] = -1;
        TRANSICIONES[15][4] = -1;
        TRANSICIONES[15][5] = -1;
        TRANSICIONES[15][6] = -1;
        TRANSICIONES[15][7] = -1;
        TRANSICIONES[15][8] = -1;
        TRANSICIONES[15][9] = -1;
        TRANSICIONES[15][10] = -1;
        TRANSICIONES[15][11] = -1;

        //ESTADO q16
        TRANSICIONES[16][0] = -1;
        TRANSICIONES[16][1] = -1;
        TRANSICIONES[16][2] = -1;
        TRANSICIONES[16][3] = -1;
        TRANSICIONES[16][4] = -1;
        TRANSICIONES[16][5] = -1;
        TRANSICIONES[16][6] = -1;
        TRANSICIONES[16][7] = -1;
        TRANSICIONES[16][8] = -1;
        TRANSICIONES[16][9] = -1;
        TRANSICIONES[16][10] = -1;
        TRANSICIONES[16][11] = -1;
    }

    public void setTexto(String t) {
        texto = t;
        posicion = 0;
        estadoActual = 0;
        estadoAnterior = 0;
        lexema = "";
    }

    public void leerTodo() {
        fila = 1;
        while (posicion < texto.length()) {
            avanzar();
        }
        reiniciarAutomata(lexema);
        imprimirTokens();
        imprimirErrores();
    }

    private void analizando() {

        if (posicion < texto.length()) {
            analizando = true;
        } else {
            analizando = false;

        }
    }

    public void avanzar() {//este metodo lee un caracter del texto ingresado

        if (posicion >= texto.length()) {
            System.out.println("Fin del texto");
            return;
        }

        columna++;

        char c = texto.charAt(posicion);//recorre el texto caracter por caracter
        char c2 = '-';//caracter vacio, sirve para saber que hay en el siguiente

        if (c == '\n' && (estadoActual == 1 || estadoActual == 2 || estadoActual == 4 || estadoActual == 8)) {
            reiniciarAutomata(lexema);
            lexema = "";
        }

        if ((posicion + 1) < texto.length()) {
            c2 = texto.charAt(posicion + 1);
        }

        int tipo = getTipoCaracter(c, c2);//se obtiene el tipo de caracter que se está evaluando

        if (lexema.equals("")) {//si se está empezando a armar un token se guardan las posiciones iniciales
            filaInicial = fila;
            columnaInicial = columna;
            estadoInicial = false;//false porque empieza a analizar
        }

        lexema = lexema + c;//construye el lexema

        if (tipo == 4 || tipo == 5 || tipo == 6) {//si es comentario de linea o inicio de bloque
            lexema = lexema + c2;
            posicion++;//se le suma uno a "e" para saltarse el siguiente
            columna++;
        }

        if (tipo == 11 && estadoActual == 8) {
            System.out.println("REINICIAR AUTOMATA POR SALTO EN COMENTARIO");
            reiniciarAutomata(lexema);
            lexema = "";
        }

        if (tipo == 10 && !(estadoActual == 0 || estadoActual == 5 || estadoActual == 6
                || estadoActual == 8 || estadoActual == 9)) {
            //si tipo es 10 es un espacio y está en un estado que no acepta espacios
            System.out.println("Espacio, reiniciando automata...");
            reiniciarAutomata(lexema);
            lexema = "";

        } else if (tipo == -1) {//si tipo es -1 es un error
            System.out.println("ERROR DETECTADO, CARACTER NO ENCONTRADO EN EL ALFABETO");
            estadoActual = -1;
            reiniciarAutomata(lexema);
            lexema = "";

        } else {

            estadoAnterior = estadoActual;
            System.out.println("estadoActual = [" + estadoActual + "][" + tipo + "]");
            System.out.println("ESTADO ANTERIOR = " + estadoAnterior);
            estadoActual = TRANSICIONES[estadoActual][tipo];

            //estadoActual determina en que parte del automata se encuentra
            if (estadoActual == -1) {
                System.out.println("ERROR ENCONTRADO");
                reiniciarAutomata(lexema);
                lexema = "";

            } else {
                imprimirTransiciones(estadoAnterior, estadoActual, c);
                //tipo = TipoToken.ANALIZANDO;
            }

            if ((estadoActual == 2 || estadoActual == 4) && (getTipoCaracter(c2, c2) == 8 || getTipoCaracter(c2, c2) == 9)) {

                reiniciarAutomata(lexema);
                lexema = "";//si despues de un numero hay un signo reinicia el automata
            }

            if ((estadoActual == 2 || estadoActual == 4) && c2 == '\n') {
                fila = fila - 2;//para que se mantenga el numero correcto de filas
            }

            if (verificarEstadoAceptacion(estadoActual)) {//si se encuentra en un estado de aceptacion
                //System.out.println("ESTA EN UN ESTADO DE ACEPTACION");
                //System.out.println("ESTABA EN EL ESTADO " + estadoActual);
                reiniciarAutomata(lexema);
                lexema = "";
            }

        }
        posicion++;
        analizando();//comprueba si ya termino con el texto
    }

    // retroceder un paso
    public void atras() {
        if (posicion > 0) {
            posicion--;
            estadoActual = estadoAnterior;//se regresa al estado anterior
            eliminarUltmaTransicion();

            int longitudTexto = lexema.length();

            if (longitudTexto > 0) {
                String lexemaAnterior = lexema.substring(0, longitudTexto - 1);
                lexema = lexemaAnterior;//se borra el ultimo caracter del lexema para regresar y volverlo a leer
                System.out.println("Retrocedí a la posición " + posicion);
            } else {
                System.out.println("No tiene largo el lexema");
            }
            System.out.println("ESTADO ACTUAL DESPUES DE RETROCEDER " + estadoActual);
        }
    }

    private void eliminarUltmaTransicion() {
        //elimina la ultima transicion para que no se muestre duplicada
        if (!listaTransiciones.isEmpty()) {

            int ultimo = listaTransiciones.size() - 1;
            listaTransiciones.remove(ultimo);
        }

    }

    public void imprimirTransiciones(int anterior, int actual, char c) {

        String transicion = "Transicion del estado: " + anterior + " al estado: " + actual + " con: "
                + c + "\n";

        String pasoApaso = transicion + "\nlexema: " + lexema + ", Token: \n";

        listaTransiciones.add(transicion);
        listaPasoAPaso.add(pasoApaso);

        System.out.println(transicion);

    }

    public void reiniciarAutomata(String lexema) {
        //System.out.println("LEXEMA: " + lexema);
        System.out.println("ESTADO INICIAL = " + estadoInicial);

        if (!lexema.equals("")) {//si el lexema es diferente a nada
            System.out.println("ESTADO ACTUAL = " + estadoActual);
            tipoAnalizando = obtenerTipoToken(estadoActual, lexema);
            Token nuevoToken = new Token(lexema, tipoAnalizando, filaInicial, columnaInicial);//Crea un nuevo token

            if (nuevoToken.getTipoToken().equals(TipoToken.ERROR)) {
                listaErrores.add(nuevoToken);//agrega el error a la lista de errores
                nuevoToken.setEsperado(obtenerTipoToken(estadoAnterior, lexema));//Si es error se obtiene el tipo que se esperaba
            }
            listaTokens.add(nuevoToken);//agrea el token a la lista

            //reinicia los estados
            estadoActual = 0;
            estadoAnterior = 0;
            estadoInicial = true;//true porque termino y regresa al estado "q0"
            System.out.println("ESTADO INICIAL = " + estadoInicial);
        }

        listaPasoAPaso.add(tipoAnalizando.name());
        
    }

    public void imprimirTokens() {

        System.out.println("\nTOKENS ENCONTRADOS");
        for (Token t : listaTokens) {
            System.out.println("Lexema: " + t.getLexema() + " tipo de Token: "
                    + t.getTipoToken() + " en (" + t.getFila() + "," + t.getColumna() + ")");
        }

    }

    public void imprimirErrores() {
        System.out.println("\nErrores ENCONTRADOS");
        for (Token e : listaErrores) {
            System.out.println("Lexema: " + e.getLexema() + " tipo de Token: "
                    + e.getTipoToken() + " en (" + e.getFila() + "," + e.getColumna() + ") se esperaba " + e.getEsperado());
        }
    }

    public TipoToken obtenerTipoToken(int estadoActual, String lexema) {
        //sabe el tipo de token dependiendo en cual de los estados de aceptacion se encuantra o si está en error
        switch (estadoActual) {
            case 1:
                return verificarPalabraReservada(lexema);
            case 2:
                return TipoToken.ENTERO;
            case 3:
                return TipoToken.DECIMAL;
            case 4:
                return TipoToken.DECIMAL;
            case 7:
                return TipoToken.CADENA;
            case 8:
                return TipoToken.COMENTARIO_LINEA;
            case 10:
                return TipoToken.COMENTARIO_BLOQUE;
            case 11:
                return TipoToken.PUNTUACION;
            case 12:
                return TipoToken.OPERADOR;
            case 13:
                return TipoToken.AGRUPACION;
            case 14:
                return TipoToken.ESPACIO;
            case 15:
                return TipoToken.SALTO_LINEA;
            case -1:
                return TipoToken.ERROR;
            default:
                break;
        }
        return TipoToken.ERROR;
    }

    public TipoToken verificarPalabraReservada(String lexema) {

        for (String tmp : PALABRAS_RESERVADAS) {
            if (lexema.trim().equals(tmp)) {//el .trim le quita los espacios al final del lexema
                return TipoToken.PALABRA_RESERVADA;
            }
        }
        return TipoToken.IDENTIFICADOR;
    }

    public boolean verificarEstadoAceptacion(int i) {
        //recibe el estado actual y verifica si es un estado de aceptacion
        int[] l = {7, 10, 11, 12, 13, 14, 15};
        for (int estado : l) {
            if (i == estado) {
                return true;
            }
        }
        return false;
    }

    public boolean verificarTipo(char c, char[] lista) {
        //recibe el caracter a evaluar y la lista en la que se va a comparar
        for (char signo : lista) {
            if (c == signo) {
                return true;
            }
        }
        return false;
    }

    public int getTipoCaracter(char c, char c2) {

        int valor = -1;//error

        if (c == '\n') {
            //Es un salto de linea
            System.out.println("Es un salto de linea fila++");
            fila++;
            columna = 0;
            return 11;
        }

        if (c == '/' && c2 == '/') {//verifica si es comentario de linea
            return 4;
        }

        if (c == '/' && c2 == '*') {//verifica si es comentario de bloque inicio
            return 5;
        }

        if (c == '*' && c2 == '/') {//verifica si es el bloque fin 
            return 6;
        }

        if (Character.isLetter(c)) {//si es letra
            return 0;
        }

        if (Character.isDigit(c)) {//si es numero
            return 1;
        }

        if (c == '.') {//si es punto
            return 2;
        }

        if (c == '"') {//si son comiilas para abrir o cerrar cadenas
            return 3;
        }

        if (Character.isWhitespace(c)) {//Si es un espacio
            return 10;
        }

        if (verificarTipo(c, SIGNOS_DE_PUNTUACION)) {
            return 7;//devuelve 7 si es un signo de puntuacion
        }

        if (verificarTipo(c, OPERADORES_ARITMETICOS)) {
            return 8;//devuelve 8 si es un operador aritmetico
        }

        if (verificarTipo(c, SIGNOS_DE_AGRUPACION)) {
            return 9;//9 devuelve un 9 si es un signo de agrupacion
        }

        return valor;

    }

    public ArrayList<String> getListaTransiciones() {
        return listaTransiciones;
    }

    public void setListaTransiciones(ArrayList<String> listaTransiciones) {
        this.listaTransiciones = listaTransiciones;
    }

    public ArrayList<Token> getListaTokens() {
        return listaTokens;
    }

    public void setListaTokens(ArrayList<Token> listaTokens) {
        this.listaTokens = listaTokens;
    }

    public ArrayList<Token> getListaErrores() {
        return listaErrores;
    }

    public void setListaErrores(ArrayList<Token> listaErrores) {
        this.listaErrores = listaErrores;
    }

    public boolean isAnalizando() {
        return analizando;
    }

    public void setAnalizando(boolean analizando) {
        this.analizando = analizando;
    }

    public String getLexema() {
        return lexema;
    }

    public void setLexema(String lexema) {
        this.lexema = lexema;
    }

    public int getPosicion() {
        return posicion;
    }

    public void setPosicion(int posicion) {
        this.posicion = posicion;
    }

    public String getTexto() {
        return texto;
    }

    public boolean isEstadoInicial() {
        return estadoInicial;
    }

    public void setEstadoInicial(boolean estadoInicial) {
        this.estadoInicial = estadoInicial;
    }

    public ArrayList<String> getListaPasoAPaso() {
        return listaPasoAPaso;
    }

    public void setListaPasoAPaso(ArrayList<String> listaPasoAPaso) {
        this.listaPasoAPaso = listaPasoAPaso;
    }

}
