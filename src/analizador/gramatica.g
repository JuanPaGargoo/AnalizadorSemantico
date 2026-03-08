grammar gramatica;

@header{
    package analizador;
    import java.util.HashMap;
    import javax.swing.JTextArea;
}

@members{
      private JTextArea salida;

      public void setSalida(JTextArea _salida){
            salida = _salida;
      }

      HashMap TSL = new HashMap();

      public void write(String texto){
            if(salida != null){
                  salida.append(texto + "\n");
            }else{
                  System.out.println(texto);
            }
      }

      public void addSym(String id, String tipo){
            write("Agregando a TSL: " + id + " con tipo: " + tipo);
            Integer t = (Integer) TSL.get(id);
            if(t != null){
                  write("Error, redeclarado: " + id);
            } else {
                  if(tipo.compareTo("int")==0)         TSL.put(id,1);
                  else if(tipo.compareTo("double")==0) TSL.put(id,2);
                  else                                 TSL.put(id,3);
            }
      }

      public int searchSym(String id){
            Integer t = (Integer) TSL.get(id);

            if(t == null){
                  write("Error, var no declarada: " + id);
                  return 3;
            } else {
                  return t.intValue();
            }
      }

      public void displayRecognitionError(String[] tokenNames, RecognitionException e){
            String hdr = getErrorHeader(e);
            String msg = getErrorMessage(e, tokenNames);
            write("Que te fijes!!!: " + hdr + " " + msg);
      }
}

inicial  : clase+ ;

clase    : modif_acceso CLASS ID '{' member* '}' ;

member   : method | attribute ;

attribute: modif_acceso? tipo ID (COMMA ID)* SEMICOLON ;

method   : modif_acceso? tipo ID {TSL.clear();}
           '(' decl_args? ')' '{' sentence* '}' ;

decl_args
    : t1=tipo id1=ID {addSym($id1.text,$t1.text);}
      (COMMA t2=tipo id2=ID {addSym($id2.text,$t2.text);})*
    ;

declVar_local
    : tipo id1=ID {addSym($id1.text,$tipo.text);}
      (COMMA id2=ID {addSym($id2.text,$tipo.text);})*
      SEMICOLON
    ;

modif_acceso: PUBLIC | PRIVATE | PROTECTED ;
tipo        : INT | DOUBLE | VOID ;

sentence    : assignment | declVar_local ;

assignment
    : ID '=' expr
      {
          int tEx = $expr.tipoExp;
          int tId = searchSym($ID.text);
          if(tEx != tId){
              write("Error de tipos: " + $ID.text + "=" + $expr.text);
          }
      }
      SEMICOLON
    ;

expr returns [int tipoExp]
    : m1=multExpr {$tipoExp=$m1.tipoMul;}
      (('+'|'-') m2=multExpr
          { if($m1.tipoMul != $m2.tipoMul) $tipoExp=3; }
      )*
    ;

multExpr returns [int tipoMul]
    : a1=atom {$tipoMul=$a1.tipoAt;}
      ('*' a2=atom
          { if($a1.tipoAt != $a2.tipoAt) $tipoMul=3; }
      )*
    ;

atom returns [int tipoAt]
    : ID          { $tipoAt = searchSym($ID.text); }
    | CINT        { $tipoAt = 1; }
    | CDOUBLE     { $tipoAt = 2; }
    | '(' expr ')' { $tipoAt = $expr.tipoExp; }
    ;

INT       : 'int' ;
DOUBLE    : 'double' ;
VOID      : 'void' ;
PUBLIC    : 'public' ;
PRIVATE   : 'private' ;
PROTECTED : 'protected' ;
CLASS     : 'class' ;

SEMICOLON : ';' ;
COMMA     : ',' ;
CINT      : ('0'..'9')+ ;
CDOUBLE   : CINT '.' CINT ;

ID        : ('a'..'z'|'A'..'Z') ('a'..'z'|'A'..'Z'|'0'..'9')* ;
WS        : (' '|'\n'|'\r'|'\t')+ { $channel=HIDDEN; } ;