package analizador;

import org.antlr.runtime.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.SplitPaneUI;
import javax.swing.plaf.basic.BasicSplitPaneUI;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class GUI extends JFrame {

    // ── VS Code color palette ──────────────────────────────────────
    private static final Color C_BG        = new Color(0x1E, 0x1E, 0x1E); // main bg
    private static final Color C_PANEL     = new Color(0x25, 0x25, 0x26); // side/panels
    private static final Color C_TITLEBAR  = new Color(0x32, 0x32, 0x32); // title bar
    private static final Color C_EDITOR    = new Color(0x1E, 0x1E, 0x1E); // editor bg
    private static final Color C_BTN       = new Color(0x3C, 0x3C, 0x3C); // button bg
    private static final Color C_BTN_HOV   = new Color(0x50, 0x50, 0x50); // button hover
    private static final Color C_ACCENT    = new Color(0x00, 0x7A, 0xCC); // VS Code blue
    private static final Color C_TEXT      = new Color(0xD4, 0xD4, 0xD4); // main text
    private static final Color C_DIM       = new Color(0x85, 0x85, 0x85); // dim text
    private static final Color C_BORDER    = new Color(0x45, 0x45, 0x45); // borders
    private static final Color C_SUCCESS   = new Color(0x4E, 0xC9, 0xB0); // teal/success
    private static final Color C_ERROR     = new Color(0xF4, 0x47, 0x47); // red error
    private static final Color C_CLOSE_HOV = new Color(0xE8, 0x11, 0x23); // close hover

    // ── Fonts ───────────────────────────────────────────────────────
    private static final Font FONT_MONO  = new Font("Consolas",   Font.PLAIN, 13);
    private static final Font FONT_UI    = new Font("Segoe UI",   Font.PLAIN, 12);
    private static final Font FONT_TITLE = new Font("Segoe UI",   Font.PLAIN, 12);
    private static final Font FONT_BTN   = new Font("Segoe UI",   Font.PLAIN, 12);

    // ── Components ──────────────────────────────────────────────────
    private JTextArea taEntrada;
    private JTextPane taSalida;
    private JLabel    lblStatus;
    private JLabel    lblCursor;

    // drag support
    private Point dragStart;

    // ── Constructor ────────────────────────────────────────────────
    public GUI() {
        setUndecorated(true);
        setSize(800, 600);
        setMinimumSize(new Dimension(600, 400));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Root panel with 1px border (window outline)
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(C_BG);
        root.setBorder(new LineBorder(C_BORDER, 1));
        setContentPane(root);

        root.add(buildTitleBar(),  BorderLayout.NORTH);
        root.add(buildCenter(),    BorderLayout.CENTER);
        root.add(buildStatusBar(), BorderLayout.SOUTH);
    }

    // ── Custom title bar ───────────────────────────────────────────
    private JPanel buildTitleBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(C_TITLEBAR);
        bar.setPreferredSize(new Dimension(0, 32));
        bar.setBorder(new MatteBorder(0, 0, 1, 0, C_BORDER));

        // Title label (left)
        JLabel title = new JLabel("  Analizador Semántico");
        title.setFont(FONT_TITLE);
        title.setForeground(C_TEXT);

        // Window control buttons (right)
        JPanel winControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        winControls.setOpaque(false);
        winControls.add(makeWinButton("—", C_TITLEBAR, C_BTN_HOV, () ->
                setState(Frame.ICONIFIED)));
        winControls.add(makeWinButton("X", C_TITLEBAR, C_CLOSE_HOV, this::dispose));

        bar.add(title,       BorderLayout.WEST);
        bar.add(winControls, BorderLayout.EAST);

        // Drag to move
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

    // ── Center: section labels + split pane + bottom buttons ──────
    private JPanel buildCenter() {
        JPanel center = new JPanel(new BorderLayout(0, 0));
        center.setBackground(C_BG);

        center.add(buildSplitPane(),   BorderLayout.CENTER);
        center.add(buildButtonPanel(), BorderLayout.SOUTH);

        return center;
    }

    // ── Split pane (editor / output) ──────────────────────────────
    private JSplitPane buildSplitPane() {
        taEntrada = makeEditor();
        taSalida  = makeOutput();

        JPanel panelTop = sectionPanel("ENTRADA",    new JScrollPane(taEntrada));
        JPanel panelBot = sectionPanel("RESULTADO",  new JScrollPane(taSalida));

        styleScroll((JScrollPane) ((BorderLayout) panelTop.getLayout() == null
                ? null : panelTop.getComponent(1)));

        // Style scrollpanes directly
        for (JPanel p : new JPanel[]{panelTop, panelBot}) {
            for (Component c : p.getComponents()) {
                if (c instanceof JScrollPane sp) styleScroll(sp);
            }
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

        // Tab-style header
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

    // ── Bottom button panel ────────────────────────────────────────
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

    // ── Status bar ─────────────────────────────────────────────────
    private JPanel buildStatusBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(C_ACCENT);
        bar.setPreferredSize(new Dimension(0, 22));

        lblStatus = new JLabel("  Listo");
        lblStatus.setFont(FONT_UI);
        lblStatus.setForeground(Color.WHITE);

        lblCursor = new JLabel("Ln 1, Col 1  ");
        lblCursor.setFont(FONT_UI);
        lblCursor.setForeground(Color.WHITE);

        bar.add(lblStatus, BorderLayout.WEST);
        bar.add(lblCursor, BorderLayout.EAST);
        return bar;
    }

    // ── Analizar logic ─────────────────────────────────────────────
    private void analizar() {
        try {
            taSalida.setText("");
            setStatus("Analizando…", Color.WHITE);

            JTextArea buffer = new JTextArea();
            String texto = taEntrada.getText();

            ANTLRInputStream  input  = new ANTLRInputStream(new ByteArrayInputStream(texto.getBytes()));
            gramaticaLexer    lexer  = new gramaticaLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            gramaticaParser   parser = new gramaticaParser(tokens);

            parser.setSalida(buffer);
            parser.inicial();

            StyledDocument doc = taSalida.getStyledDocument();
            boolean hayError = false;
            for (String line : buffer.getText().split("\n", -1)) {
                boolean isError = line.toLowerCase().contains("error");
                if (isError) hayError = true;
                appendLine(doc, line + "\n", isError ? C_ERROR : C_TEXT);
            }

            setStatus(hayError ? "  Errores encontrados" : "  Análisis exitoso",
                      hayError ? C_ERROR : C_SUCCESS);

        } catch (Exception ex) {
            StyledDocument doc = taSalida.getStyledDocument();
            appendLine(doc, "Excepción: " + ex.getMessage(), C_ERROR);
            setStatus("  Error inesperado", C_ERROR);
        }
    }

    // ── Helpers ────────────────────────────────────────────────────
    private JTextArea makeEditor() {
        JTextArea ta = new JTextArea();
        ta.setBackground(C_EDITOR);
        ta.setForeground(C_TEXT);
        ta.setCaretColor(Color.WHITE);
        ta.setFont(FONT_MONO);
        ta.setLineWrap(false);
        ta.setMargin(new Insets(8, 10, 8, 10));
        ta.setSelectionColor(new Color(0x26, 0x4F, 0x78));
        ta.setSelectedTextColor(C_TEXT);
        ta.setBorder(null);
        ta.addCaretListener(e -> updateCursor(ta));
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
                         getModel().isRollover() ? C_ACCENT           : new Color(0x0E, 0x63, 0xA8);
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

    private void updateCursor(JTextArea ta) {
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
                color == C_SUCCESS || color == Color.WHITE ? C_ACCENT :
                color == C_ERROR   ? new Color(0x5A, 0x00, 0x00) : C_ACCENT);
    }
}

