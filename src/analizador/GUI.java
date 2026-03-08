package analizador;

import org.antlr.runtime.*;
import org.fife.ui.rsyntaxtextarea.*;
import org.fife.ui.rtextarea.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.SplitPaneUI;
import javax.swing.plaf.basic.BasicSplitPaneUI;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class GUI extends JFrame {

    // PALETAS DE COLOR
    private static final Color C_BG        = new Color(0x24, 0x28, 0x3B);
    private static final Color C_PANEL     = new Color(0x1F, 0x23, 0x35);
    private static final Color C_TITLEBAR  = new Color(0x1F, 0x23, 0x35);
    private static final Color C_EDITOR    = new Color(0x24, 0x28, 0x3B);
    private static final Color C_BTN       = new Color(0x2D, 0x31, 0x4D);
    private static final Color C_BTN_HOV   = new Color(0x3D, 0x42, 0x60);
    private static final Color C_ACCENT    = new Color(0x7A, 0xA2, 0xF7);
    private static final Color C_TEXT      = new Color(0xC0, 0xCA, 0xF5);
    private static final Color C_DIM       = new Color(0x56, 0x5F, 0x89);
    private static final Color C_BORDER    = new Color(0x29, 0x2E, 0x42);
    private static final Color C_SUCCESS   = new Color(0x9E, 0xCE, 0x6A);
    private static final Color C_ERROR     = new Color(0xF7, 0x76, 0x8E);
    private static final Color C_CLOSE_HOV = new Color(0xF7, 0x76, 0x8E);

    // FUENTES
    private static final Font FONT_MONO  = new Font("Consolas",   Font.PLAIN, 13);
    private static final Font FONT_UI    = new Font("Segoe UI",   Font.PLAIN, 12);
    private static final Font FONT_TITLE = new Font("Segoe UI",   Font.PLAIN, 12);
    private static final Font FONT_BTN   = new Font("Segoe UI",   Font.PLAIN, 12);

    // COMPONENTES PRINCIPALES
    private RSyntaxTextArea taEntrada;
    private JTextPane taSalida;
    private JLabel    lblStatus;
    private JLabel    lblCursor;

    private Point dragStart;

    public GUI() {
        setUndecorated(true);
        setSize(800, 600);
        setMinimumSize(new Dimension(600, 400));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(C_BG);
        root.setBorder(new LineBorder(C_BORDER, 1));
        setContentPane(root);

        root.add(buildTitleBar(),  BorderLayout.NORTH);
        root.add(buildCenter(),    BorderLayout.CENTER);
        root.add(buildStatusBar(), BorderLayout.SOUTH);
    }

    private JPanel buildTitleBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(C_TITLEBAR);
        bar.setPreferredSize(new Dimension(0, 32));
        bar.setBorder(new MatteBorder(0, 0, 1, 0, C_BORDER));

        JLabel title = new JLabel("  Analizador Semántico");
        title.setFont(FONT_TITLE);
        title.setForeground(C_TEXT);

        JPanel winControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        winControls.setOpaque(false);
        winControls.add(makeWinButton("—", C_TITLEBAR, C_BTN_HOV, () ->
                setState(Frame.ICONIFIED)));
        winControls.add(makeWinButton("x", C_TITLEBAR, C_CLOSE_HOV, this::dispose));

        bar.add(title,       BorderLayout.WEST);
        bar.add(winControls, BorderLayout.EAST);

        bar.addMouseListener(new MouseAdapter() {
            @Override public void mousePressed(MouseEvent e)  { dragStart = e.getPoint(); }
            @Override public void mouseReleased(MouseEvent e) { dragStart = null; }
        });
        bar.addMouseMotionListener(new MouseMotionAdapter() {
            @Override public void mouseDragged(MouseEvent e) {
                if (dragStart != null) {
                    Point loc = getLocation();
                    setLocation(loc.x + e.getX() - dragStart.x,
                                loc.y + e.getY() - dragStart.y);
                }
            }
        });

        return bar;
    }

    private JPanel buildCenter() {
        JPanel center = new JPanel(new BorderLayout(0, 0));
        center.setBackground(C_BG);

        center.add(buildSplitPane(),   BorderLayout.CENTER);
        center.add(buildButtonPanel(), BorderLayout.SOUTH);

        return center;
    }

    private JSplitPane buildSplitPane() {
        taEntrada = makeEditor();
        taSalida  = makeOutput();

        RTextScrollPane editorScroll = new RTextScrollPane(taEntrada);
        editorScroll.setLineNumbersEnabled(true);
        editorScroll.getGutter().setBackground(C_PANEL);
        editorScroll.getGutter().setLineNumberColor(C_DIM);
        editorScroll.getGutter().setBorderColor(C_BORDER);
        editorScroll.setBorder(null);
        editorScroll.setBackground(C_EDITOR);
        editorScroll.getViewport().setBackground(C_EDITOR);
        styleScroll(editorScroll);

        JPanel panelTop = sectionPanel("ENTRADA",   editorScroll);
        JPanel panelBot = sectionPanel("RESULTADO", new JScrollPane(taSalida));


        for (Component c : panelBot.getComponents()) {
            if (c instanceof JScrollPane sp) styleScroll(sp);
        }

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, panelTop, panelBot);
        split.setResizeWeight(0.55);
        split.setDividerSize(5);
        split.setBackground(C_BG);
        split.setBorder(null);

        SplitPaneUI ui = split.getUI();
        if (ui instanceof BasicSplitPaneUI bui) {
            bui.getDivider().setBackground(C_BORDER);
        }

        return split;
    }

    private JPanel sectionPanel(String label, JScrollPane scroll) {
        JPanel p = new JPanel(new BorderLayout(0, 0));
        p.setBackground(C_PANEL);

        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        header.setBackground(C_PANEL);
        header.setPreferredSize(new Dimension(0, 28));
        header.setBorder(new MatteBorder(0, 0, 1, 0, C_BORDER));

        JLabel lbl = new JLabel(label);
        lbl.setFont(FONT_UI.deriveFont(Font.BOLD, 11f));
        lbl.setForeground(C_DIM);
        header.add(lbl);

        p.add(header, BorderLayout.NORTH);
        p.add(scroll, BorderLayout.CENTER);
        return p;
    }

    private JPanel buildButtonPanel() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        bar.setBackground(C_PANEL);
        bar.setBorder(new MatteBorder(1, 0, 0, 0, C_BORDER));

        JButton btnLimpiar  = makeActionButton("Limpiar",  false);
        JButton btnAnalizar = makeActionButton("Analizar", true);

        btnLimpiar.addActionListener(e -> {
            taEntrada.setText("");
            taSalida.setText("");
            setStatus("Listo", C_DIM);
        });
        btnAnalizar.addActionListener(e -> analizar());

        bar.add(btnLimpiar);
        bar.add(btnAnalizar);
        return bar;
    }

    private JPanel buildStatusBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(C_PANEL);
        bar.setPreferredSize(new Dimension(0, 22));
        bar.setBorder(new MatteBorder(1, 0, 0, 0, C_BORDER));

        lblStatus = new JLabel("  Listo");
        lblStatus.setFont(FONT_UI);
        lblStatus.setForeground(C_DIM);

        lblCursor = new JLabel("Ln 1, Col 1  ");
        lblCursor.setFont(FONT_UI);
        lblCursor.setForeground(C_DIM);

        bar.add(lblStatus, BorderLayout.WEST);
        bar.add(lblCursor, BorderLayout.EAST);
        return bar;
    }

    private void analizar() {
        try {
            StyledDocument doc = taSalida.getStyledDocument();
            try { doc.remove(0, doc.getLength()); } catch (BadLocationException ignored) {}
            setStatus("  Analizando…", C_TEXT);

            JTextArea buffer = new JTextArea();
            String texto = taEntrada.getText();

            ANTLRInputStream  input  = new ANTLRInputStream(new ByteArrayInputStream(texto.getBytes()));
            gramaticaLexer    lexer  = new gramaticaLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            gramaticaParser   parser = new gramaticaParser(tokens);

            parser.setSalida(buffer);
            parser.inicial();

            boolean hayError = false;
            for (String line : buffer.getText().split("\n", -1)) {
                String lower = line.toLowerCase();
                boolean isError = lower.contains("error")
                               || lower.contains("que te fijes")
                               || lower.contains("redeclarado")
                               || lower.contains("no declarada");
                if (isError) hayError = true;
                appendLine(doc, line + "\n", isError ? C_ERROR : C_TEXT);
            }

            setStatus(hayError ? "  Errores encontrados" : "  Análisis exitoso",
                      hayError ? C_ERROR : C_SUCCESS);

        } catch (Exception ex) {
            StyledDocument doc = taSalida.getStyledDocument();
            try { doc.remove(0, doc.getLength()); } catch (BadLocationException ignored) {}
            appendLine(doc, "Excepción: " + ex.getMessage(), C_ERROR);
            setStatus("  Error inesperado", C_ERROR);
        }
    }


    private RSyntaxTextArea makeEditor() {
        RSyntaxTextArea ta = new RSyntaxTextArea();
        ta.setSyntaxEditingStyle(SyntaxConstants.SYNTAX_STYLE_JAVA);
        ta.setCodeFoldingEnabled(true);
        ta.setAutoIndentEnabled(true);
        ta.setBracketMatchingEnabled(true);
        ta.setAnimateBracketMatching(true);
        ta.setAntiAliasingEnabled(true);
        ta.setBackground(C_EDITOR);
        ta.setForeground(C_TEXT);
        ta.setCaretColor(new Color(0xC0, 0xCA, 0xF5));
        ta.setFont(FONT_MONO);
        ta.setLineWrap(false);
        ta.setMargin(new Insets(8, 6, 8, 10));
        ta.setSelectionColor(new Color(0x28, 0x3D, 0x6A));
        ta.setSelectedTextColor(C_TEXT);
        ta.setBorder(null);
        ta.setCurrentLineHighlightColor(new Color(0x29, 0x2E, 0x42));
        ta.setTabSize(4);
        ta.addCaretListener(e -> updateCursor(ta));

        SyntaxScheme scheme = ta.getSyntaxScheme();
        // palabras clave: azul
        scheme.getStyle(org.fife.ui.rsyntaxtextarea.Token.RESERVED_WORD).foreground   = new Color(0x7A, 0xA2, 0xF7);
        scheme.getStyle(org.fife.ui.rsyntaxtextarea.Token.RESERVED_WORD_2).foreground = new Color(0x7A, 0xA2, 0xF7);
        // tipos de dato: cyan
        scheme.getStyle(org.fife.ui.rsyntaxtextarea.Token.DATA_TYPE).foreground        = new Color(0x2A, 0xC3, 0xDE);
        // cadenas de texto: verde
        scheme.getStyle(org.fife.ui.rsyntaxtextarea.Token.LITERAL_STRING_DOUBLE_QUOTE).foreground = new Color(0x9E, 0xCE, 0x6A);
        scheme.getStyle(org.fife.ui.rsyntaxtextarea.Token.LITERAL_CHAR).foreground     = new Color(0x9E, 0xCE, 0x6A);
        // números: naranja
        scheme.getStyle(org.fife.ui.rsyntaxtextarea.Token.LITERAL_NUMBER_DECIMAL_INT).foreground = new Color(0xFF, 0x9E, 0x64);
        scheme.getStyle(org.fife.ui.rsyntaxtextarea.Token.LITERAL_NUMBER_FLOAT).foreground       = new Color(0xFF, 0x9E, 0x64);
        scheme.getStyle(org.fife.ui.rsyntaxtextarea.Token.LITERAL_NUMBER_HEXADECIMAL).foreground = new Color(0xFF, 0x9E, 0x64);
        // comentarios: morado
        scheme.getStyle(org.fife.ui.rsyntaxtextarea.Token.COMMENT_EOL).foreground          = new Color(0x56, 0x5F, 0x89);
        scheme.getStyle(org.fife.ui.rsyntaxtextarea.Token.COMMENT_MULTILINE).foreground    = new Color(0x56, 0x5F, 0x89);
        scheme.getStyle(org.fife.ui.rsyntaxtextarea.Token.COMMENT_DOCUMENTATION).foreground= new Color(0x56, 0x5F, 0x89);
        // funciones: azul claro
        scheme.getStyle(org.fife.ui.rsyntaxtextarea.Token.FUNCTION).foreground         = new Color(0x7D, 0xCF, 0xFF);
        // anotaciones: amarillo
        scheme.getStyle(org.fife.ui.rsyntaxtextarea.Token.ANNOTATION).foreground       = new Color(0xE0, 0xAF, 0x68);
        // identificadores y operadores
        scheme.getStyle(org.fife.ui.rsyntaxtextarea.Token.IDENTIFIER).foreground       = C_TEXT;
        scheme.getStyle(org.fife.ui.rsyntaxtextarea.Token.OPERATOR).foreground         = new Color(0x89, 0xDD, 0xFF);
        scheme.getStyle(org.fife.ui.rsyntaxtextarea.Token.SEPARATOR).foreground        = C_TEXT;
        ta.revalidate();
        return ta;
    }

    private JTextPane makeOutput() {
        JTextPane tp = new JTextPane();
        tp.setEditable(false);
        tp.setBackground(C_EDITOR);
        tp.setFont(FONT_MONO);
        tp.setMargin(new Insets(8, 10, 8, 10));
        tp.setBorder(null);
        return tp;
    }

    private void appendLine(StyledDocument doc, String text, Color color) {
        SimpleAttributeSet attrs = new SimpleAttributeSet();
        StyleConstants.setForeground(attrs, color);
        StyleConstants.setFontFamily(attrs, FONT_MONO.getFamily());
        StyleConstants.setFontSize(attrs, FONT_MONO.getSize());
        try { doc.insertString(doc.getLength(), text, attrs); }
        catch (BadLocationException ignored) {}
    }

    private void styleScroll(JScrollPane sp) {
        if (sp == null) return;
        sp.setBorder(null);
        sp.setBackground(C_EDITOR);
        sp.getViewport().setBackground(C_EDITOR);
        for (JScrollBar sb : new JScrollBar[]{
                sp.getVerticalScrollBar(), sp.getHorizontalScrollBar()}) {
            sb.setBackground(C_EDITOR);
            sb.setUI(new javax.swing.plaf.basic.BasicScrollBarUI() {
                @Override protected void configureScrollBarColors() {
                    thumbColor = C_BTN;
                    trackColor = C_EDITOR;
                }
                @Override protected JButton createDecreaseButton(int o) { return zeroBtn(); }
                @Override protected JButton createIncreaseButton(int o) { return zeroBtn(); }
                private JButton zeroBtn() {
                    JButton b = new JButton();
                    b.setPreferredSize(new Dimension(0, 0));
                    return b;
                }
            });
        }
    }

    private JButton makeActionButton(String text, boolean primary) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg;
                if (primary) {
                    bg = getModel().isPressed()  ? C_ACCENT.darker() :
                         getModel().isRollover() ? C_ACCENT           : new Color(0x3D, 0x59, 0xA1);
                } else {
                    bg = getModel().isPressed()  ? C_BTN.darker()  :
                         getModel().isRollover() ? C_BTN_HOV        : C_BTN;
                }
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 4, 4);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setForeground(Color.WHITE);
        btn.setFont(FONT_BTN);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(100, 28));
        return btn;
    }

    private JButton makeWinButton(String symbol, Color normalBg, Color hoverBg, Runnable action) {
        JButton btn = new JButton(symbol) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(getModel().isRollover() ? hoverBg : normalBg);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setForeground(C_TEXT);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(46, 32));
        btn.addActionListener(e -> action.run());
        return btn;
    }

    private void updateCursor(RSyntaxTextArea ta) {
        try {
            int pos  = ta.getCaretPosition();
            int line = ta.getLineOfOffset(pos) + 1;
            int col  = pos - ta.getLineStartOffset(line - 1) + 1;
            lblCursor.setText("Ln " + line + ", Col " + col + "  ");
        } catch (BadLocationException ignored) {}
    }

    private void setStatus(String msg, Color color) {
        lblStatus.setText(msg);
        lblStatus.setForeground(color);
        lblStatus.getParent().setBackground(
                color == C_ERROR   ? new Color(0x2D, 0x20, 0x2E) :
                color == C_SUCCESS ? new Color(0x1E, 0x27, 0x18) : C_PANEL);
    }
}

