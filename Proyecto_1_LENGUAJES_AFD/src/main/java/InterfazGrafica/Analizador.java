package InterfazGrafica;

import Automata.*;
import java.awt.Color;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.JTextPane;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import paquete.proyecto_1_lenguajes_afd.ExportarTexto;

public class Analizador extends javax.swing.JFrame {

    private StyledDocument documento;
    private StyledDocument documentoBusqueda;
    private Automata automata = new Automata();

    //Estilos
    private SimpleAttributeSet colorNumeros;
    private SimpleAttributeSet colorDecimales;
    private SimpleAttributeSet colorReservadas;
    private SimpleAttributeSet colorIdentificadores;
    private SimpleAttributeSet colorComentarios;
    private SimpleAttributeSet colorOperdaores;
    private SimpleAttributeSet colorAgrupacion;
    private SimpleAttributeSet colorError;
    private SimpleAttributeSet colorDefalult;

    public Analizador() {
        initComponents();
        pasoAPasoTerminado();
        setTitle("Analizador");

        setLocationRelativeTo(null);
        setResizable(false);
        documento = areaTexto.getStyledDocument();
        documentoBusqueda = segundaArea.getStyledDocument();
        prepararColores();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        vistaEscritorio = new javax.swing.JDesktopPane();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane8 = new javax.swing.JScrollPane();
        textAreaTransiciones = new javax.swing.JTextArea();
        textBusqueda = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        btnSimulacion = new javax.swing.JButton();
        btnAnalizar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnRetroceder = new javax.swing.JButton();
        btnAvanzar = new javax.swing.JButton();
        btnEjecutar = new javax.swing.JButton();
        btnReiniciar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        areaTexto = new javax.swing.JTextPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        segundaArea = new javax.swing.JTextPane();
        lblPosicion = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        menuCargar = new javax.swing.JMenu();
        itemCargar = new javax.swing.JMenuItem();
        menuDiagrama = new javax.swing.JMenu();
        itemDiagrama = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel3.setText("Transiciones");

        textAreaTransiciones.setColumns(20);
        textAreaTransiciones.setRows(5);
        jScrollPane8.setViewportView(textAreaTransiciones);

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnSimulacion.setText("Simulacion");
        btnSimulacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimulacionActionPerformed(evt);
            }
        });

        btnAnalizar.setText("Analizar");
        btnAnalizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnalizarActionPerformed(evt);
            }
        });

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        btnRetroceder.setText("Retroceder");
        btnRetroceder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRetrocederActionPerformed(evt);
            }
        });

        btnAvanzar.setText("Avanzar");
        btnAvanzar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAvanzarActionPerformed(evt);
            }
        });

        btnEjecutar.setText("Terminar Token");
        btnEjecutar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEjecutarActionPerformed(evt);
            }
        });

        btnReiniciar.setText("Reiniciar");
        btnReiniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReiniciarActionPerformed(evt);
            }
        });

        jScrollPane1.setViewportView(areaTexto);

        jScrollPane2.setViewportView(segundaArea);

        lblPosicion.setText("Posicion del puntero: ");

        vistaEscritorio.setLayer(jLabel3, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(jScrollPane8, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(textBusqueda, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(btnBuscar, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(btnSimulacion, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(btnAnalizar, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(btnGuardar, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(btnRetroceder, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(btnAvanzar, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(btnEjecutar, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(btnReiniciar, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(jScrollPane1, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(jScrollPane2, javax.swing.JLayeredPane.DEFAULT_LAYER);
        vistaEscritorio.setLayer(lblPosicion, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout vistaEscritorioLayout = new javax.swing.GroupLayout(vistaEscritorio);
        vistaEscritorio.setLayout(vistaEscritorioLayout);
        vistaEscritorioLayout.setHorizontalGroup(
            vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(vistaEscritorioLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(vistaEscritorioLayout.createSequentialGroup()
                        .addComponent(textBusqueda, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnBuscar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnSimulacion))
                    .addGroup(vistaEscritorioLayout.createSequentialGroup()
                        .addComponent(btnRetroceder)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnAvanzar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEjecutar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnReiniciar))
                    .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(vistaEscritorioLayout.createSequentialGroup()
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 519, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(vistaEscritorioLayout.createSequentialGroup()
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jLabel3))
                                .addGroup(vistaEscritorioLayout.createSequentialGroup()
                                    .addGap(4, 4, 4)
                                    .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 279, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGroup(vistaEscritorioLayout.createSequentialGroup()
                            .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(vistaEscritorioLayout.createSequentialGroup()
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 519, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(33, 33, 33)
                                    .addComponent(lblPosicion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addComponent(btnGuardar))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(btnAnalizar))))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        vistaEscritorioLayout.setVerticalGroup(
            vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(vistaEscritorioLayout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(vistaEscritorioLayout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 279, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(vistaEscritorioLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(textBusqueda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBuscar)
                            .addComponent(btnSimulacion)))
                    .addGroup(vistaEscritorioLayout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAnalizar)
                            .addComponent(btnGuardar))))
                .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(vistaEscritorioLayout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(lblPosicion)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 95, Short.MAX_VALUE))
                    .addGroup(vistaEscritorioLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                .addGroup(vistaEscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRetroceder)
                    .addComponent(btnAvanzar)
                    .addComponent(btnEjecutar)
                    .addComponent(btnReiniciar))
                .addGap(25, 25, 25))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(vistaEscritorio)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(vistaEscritorio)
        );

        menuCargar.setText("Cargar");

        itemCargar.setText("Cargar Archivo");
        itemCargar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemCargarActionPerformed(evt);
            }
        });
        menuCargar.add(itemCargar);

        jMenuBar1.add(menuCargar);

        menuDiagrama.setText("Diagrama");

        itemDiagrama.setText("Diagrama de transiciones");
        menuDiagrama.add(itemDiagrama);

        jMenuBar1.add(menuDiagrama);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void itemCargarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemCargarActionPerformed

        IFCargarArchivo cargar = new IFCargarArchivo(this);
        vistaEscritorio.add(cargar);
        cargar.show();

    }//GEN-LAST:event_itemCargarActionPerformed

    private void btnAnalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnalizarActionPerformed
        analizar();
        mostrarReportes();
    }//GEN-LAST:event_btnAnalizarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        ExportarTexto exportar = new ExportarTexto();
        try {
            String texto = documento.getText(0, documento.getLength());

            if (texto.isBlank()) {
                JOptionPane.showMessageDialog(null, "No hay texto para guardar",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                exportar.guardarTextoEnArchivo(texto);
            }

        } catch (Exception e) {
            System.out.println("ERROR AL OBTENER TEXTO PARA IMPORTAR");
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String textoBuscado = textBusqueda.getText();
        analizarTextoEntrada();
        buscarPatron(textoBuscado);
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnSimulacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimulacionActionPerformed
        iniciarPasoAPaso();
    }//GEN-LAST:event_btnSimulacionActionPerformed

    private void btnAvanzarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAvanzarActionPerformed
        automata.avanzar();
        mostrarPasoAPaso();
    }//GEN-LAST:event_btnAvanzarActionPerformed

    private void btnRetrocederActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRetrocederActionPerformed
       automata.atras();
       
    }//GEN-LAST:event_btnRetrocederActionPerformed

    private void btnReiniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReiniciarActionPerformed
        iniciarPasoAPaso();
    }//GEN-LAST:event_btnReiniciarActionPerformed

    private void btnEjecutarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEjecutarActionPerformed
        while (!automata.isEstadoInicial()) {//avanza hasta que termine con el token
            automata.avanzar();
            mostrarPasoAPaso();
        }
    }//GEN-LAST:event_btnEjecutarActionPerformed

    private void iniciarPasoAPaso() {

        //Empieza la simulacion paso a paso realizando el analisis del primer caracter
        try {
            documentoBusqueda.remove(0, documentoBusqueda.getLength());
        } catch (Exception e) {
            System.out.println("ERROR AL LIMPIAR TEXTO");
            e.printStackTrace();
        }
        String textoParaSimular = textBusqueda.getText();
        automata.setTexto(textoParaSimular+" ");
        automata.avanzar();//avanza una vez
        mostrarPasoAPaso();
    }

    private void mostrarPasoAPaso() {

        int ultimaTransicion = automata.getListaPasoAPaso().size() - 1;
        System.out.println("ULTIMA TRANSICION = " + ultimaTransicion);
        try {

            if (ultimaTransicion >= 0) {
                String transicion = automata.getListaPasoAPaso().get(ultimaTransicion);
                documentoBusqueda.insertString(documentoBusqueda.getLength(), transicion, colorDefalult);
            }

        } catch (Exception e) {
            System.out.println("ERROR AL MOSTRAR TRANSICION PASO A PASO");
            e.printStackTrace();
        }
        pasoAPasoTerminado();
    }

    private void pasoAPasoTerminado() {

        if (automata.isAnalizando()) {
            btnRetroceder.setEnabled(true);
            btnAvanzar.setEnabled(true);
            btnEjecutar.setEnabled(true);
            btnReiniciar.setEnabled(true);//los botones solo se activan cuando se empieza la simulacion

        } else {
            btnRetroceder.setEnabled(false);
            btnAvanzar.setEnabled(false);
            btnEjecutar.setEnabled(false);
            btnReiniciar.setEnabled(false);//los botones solo se activan cuando se empieza la simulacion
        }

    }

    private void analizarTextoEntrada() {

        automata.getListaTransiciones().clear();//limpiar las listas antes de analizar
        automata.getListaTokens().clear();
        automata.getListaErrores().clear();
        String textoEscrito = "";
        try {
            textoEscrito = documento.getText(0, documento.getLength());//obtiene el texto ingresado

            if (textoEscrito.isBlank()) {
                JOptionPane.showMessageDialog(null, "No hay texto para analizar",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } else {

                automata.setTexto(textoEscrito);
                automata.leerTodo();
            }
        } catch (Exception e) {
            System.out.println("ERROR AL ANALIZAR TEXTO INGRESADO");
            e.printStackTrace();
        }

    }

    private void mostrarReportes() {

        if (automata.getListaErrores().isEmpty()) {
            //si la lista de errores está vacia muestra el reporte de tokens
            ReporteTokens tokens = new ReporteTokens(automata.getListaTokens());
            tokens.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            tokens.setVisible(true);

        } else {
            //si la lista no está vacia muestra el reporte de errores
            ReporteErrores errores = new ReporteErrores(automata.getListaErrores());
            errores.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            errores.setVisible(true);
        }

        automata.getListaErrores().clear();
        automata.getListaTokens().clear();

    }

    private void analizar() {
        analizarTextoEntrada();
        mostrarTransiciones();
        escribirTextoAnalizado();
        obtenerPosicionPuntero();
    }

    private void buscarPatron(String texto) {

        ArrayList<Token> lista = new ArrayList<>();
        lista = automata.getListaTokens();

        if (lista.isEmpty()) {
            System.out.println("VACIOOOOOOOOOOOOOOOOOOO");
        }

        try {

            documentoBusqueda.remove(0, documentoBusqueda.getLength());

            for (Token token : lista) {

                if (texto.trim().equals(token.getLexema().trim())) {//el .trim es para borrar espacios al principio o al finalS
                    documentoBusqueda.insertString(documentoBusqueda.getLength(), token.getLexema(), colorError);
                    //pinta de rojo si encuentra el texto 
                } else {
                    documentoBusqueda.insertString(documentoBusqueda.getLength(), token.getLexema(), colorDecimales);
                }

            }
        } catch (Exception e) {
            System.out.println("ERROR AL REESCRIBIR EL TEXTO");
        }

    }

    private void prepararColores() {
        Color cafe = new Color(111, 78, 55);
        Color verdeOscuro = new Color(28, 86, 49);
        Color morado = new Color(160, 32, 240);

        colorReservadas = new SimpleAttributeSet();
        StyleConstants.setForeground(colorReservadas, Color.BLUE);

        colorIdentificadores = new SimpleAttributeSet();
        StyleConstants.setForeground(colorIdentificadores, cafe);

        colorNumeros = new SimpleAttributeSet();
        StyleConstants.setForeground(colorNumeros, Color.GREEN);

        colorDecimales = new SimpleAttributeSet();
        StyleConstants.setForeground(colorDecimales, Color.BLACK);

        colorDefalult = new SimpleAttributeSet();
        StyleConstants.setForeground(colorDefalult, Color.BLACK);

        colorComentarios = new SimpleAttributeSet();
        StyleConstants.setForeground(colorComentarios, verdeOscuro);

        colorOperdaores = new SimpleAttributeSet();
        StyleConstants.setForeground(colorOperdaores, Color.YELLOW);

        colorAgrupacion = new SimpleAttributeSet();
        StyleConstants.setForeground(colorAgrupacion, morado);

        colorError = new SimpleAttributeSet();
        StyleConstants.setForeground(colorError, Color.RED);

    }

    private void obtenerPosicionPuntero() {

        try {
            int posicion = areaTexto.getCaretPosition();//obtiene la posicion del puntero

            //la fila es la cantidad de saltos de linea antes de "posicion"
            int fila = areaTexto.getDocument().getDefaultRootElement().getElementIndex(posicion) + 1;

            int inicioLinea = areaTexto.getDocument().getDefaultRootElement().getElement(fila - 1).getStartOffset();
            int columna = posicion - inicioLinea + 1;

            lblPosicion.setText("Posicion del puntero: (" + fila + "," + columna + ")");

        } catch (Exception e) {
            System.out.println("ERROR AL OBTENER LA POSICION DEL PUNTERO");
            e.printStackTrace();
        }

    }

    private void escribirTextoAnalizado() {

        ArrayList<Token> lista = new ArrayList<>();
        lista = automata.getListaTokens();

        try {

            documento.remove(0, documento.getLength());

            for (Token token : lista) {

                pintarTexto(token);

            }
        } catch (Exception e) {
            System.out.println("ERROR AL REESCRIBIR EL TEXTO");
        }

    }

    private void pintarTexto(Token token) {

        String tipo = token.getTipoToken().name();
        SimpleAttributeSet color = colorDefalult;//lo pinta de negro por defecto

        try {

            if ("ENTERO".equals(tipo)) {
                color = colorNumeros;

            } else if ("PALABRA_RESERVADA".equals(tipo)) {
                color = colorReservadas;

            } else if ("IDENTIFICADOR".equals(tipo)) {
                color = colorIdentificadores;

            } else if ("DECIMAL".equals(tipo)) {
                color = colorDecimales;

            } else if ("COMENTARIO_LINEA".equals(tipo) || "COMENTARIO_BLOQUE".equals(tipo)) {
                color = colorComentarios;

            } else if ("OPERADOR".equals(tipo)) {
                color = colorOperdaores;

            } else if ("AGRUPACION".equals(tipo)) {
                color = colorAgrupacion;

            } else if ("ERROR".equals(tipo)) {
                color = colorError;

            }

            documento.insertString(documento.getLength(), token.getLexema(), color);

        } catch (Exception e) {
            System.out.println("ERROR AL PINTAR TOKENS");
            e.printStackTrace();
        }

    }

    private void mostrarTransiciones() {
        textAreaTransiciones.setText(null);

        ArrayList<String> lista = new ArrayList<>();
        lista = automata.getListaTransiciones();

        for (String tran : lista) {
            textAreaTransiciones.append(tran);
        }

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextPane areaTexto;
    private javax.swing.JButton btnAnalizar;
    private javax.swing.JButton btnAvanzar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEjecutar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnReiniciar;
    private javax.swing.JButton btnRetroceder;
    private javax.swing.JButton btnSimulacion;
    private javax.swing.JMenuItem itemCargar;
    private javax.swing.JMenuItem itemDiagrama;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JLabel lblPosicion;
    private javax.swing.JMenu menuCargar;
    private javax.swing.JMenu menuDiagrama;
    private javax.swing.JTextPane segundaArea;
    private javax.swing.JTextArea textAreaTransiciones;
    private javax.swing.JTextField textBusqueda;
    private javax.swing.JDesktopPane vistaEscritorio;
    // End of variables declaration//GEN-END:variables

    public JTextPane getAreaTexto() {
        return areaTexto;
    }

    public void setTextA(JTextPane TextA) {
        this.areaTexto = TextA;
    }

    public JTextPane getSegundaArea() {
        return segundaArea;
    }

    public void setSegundaArea(JTextPane segundaArea) {
        this.segundaArea = segundaArea;
    }

}
