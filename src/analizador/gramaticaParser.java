// $ANTLR 3.5.2 gramatica.g 2026-03-08 14:15:09

    package analizador;
    import java.util.HashMap;
    import javax.swing.JTextArea;


import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class gramaticaParser extends Parser {
	public static final String[] tokenNames = new String[] {
		"<invalid>", "<EOR>", "<DOWN>", "<UP>", "CDOUBLE", "CINT", "CLASS", "COMMA", 
		"DOUBLE", "ID", "INT", "PRIVATE", "PROTECTED", "PUBLIC", "SEMICOLON", 
		"VOID", "WS", "'('", "')'", "'*'", "'+'", "'-'", "'='", "'{'", "'}'"
	};
	public static final int EOF=-1;
	public static final int T__17=17;
	public static final int T__18=18;
	public static final int T__19=19;
	public static final int T__20=20;
	public static final int T__21=21;
	public static final int T__22=22;
	public static final int T__23=23;
	public static final int T__24=24;
	public static final int CDOUBLE=4;
	public static final int CINT=5;
	public static final int CLASS=6;
	public static final int COMMA=7;
	public static final int DOUBLE=8;
	public static final int ID=9;
	public static final int INT=10;
	public static final int PRIVATE=11;
	public static final int PROTECTED=12;
	public static final int PUBLIC=13;
	public static final int SEMICOLON=14;
	public static final int VOID=15;
	public static final int WS=16;

	// delegates
	public Parser[] getDelegates() {
		return new Parser[] {};
	}

	// delegators


	public gramaticaParser(TokenStream input) {
		this(input, new RecognizerSharedState());
	}
	public gramaticaParser(TokenStream input, RecognizerSharedState state) {
		super(input, state);
	}

	@Override public String[] getTokenNames() { return gramaticaParser.tokenNames; }
	@Override public String getGrammarFileName() { return "gramatica.g"; }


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



	// $ANTLR start "inicial"
	// gramatica.g:56:1: inicial : ( clase )+ ;
	public final void inicial() throws RecognitionException {
		try {
			// gramatica.g:56:10: ( ( clase )+ )
			// gramatica.g:56:12: ( clase )+
			{
			// gramatica.g:56:12: ( clase )+
			int cnt1=0;
			loop1:
			while (true) {
				int alt1=2;
				int LA1_0 = input.LA(1);
				if ( ((LA1_0 >= PRIVATE && LA1_0 <= PUBLIC)) ) {
					alt1=1;
				}

				switch (alt1) {
				case 1 :
					// gramatica.g:56:12: clase
					{
					pushFollow(FOLLOW_clase_in_inicial21);
					clase();
					state._fsp--;

					}
					break;

				default :
					if ( cnt1 >= 1 ) break loop1;
					EarlyExitException eee = new EarlyExitException(1, input);
					throw eee;
				}
				cnt1++;
			}

			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "inicial"



	// $ANTLR start "clase"
	// gramatica.g:58:1: clase : modif_acceso CLASS ID '{' ( member )* '}' ;
	public final void clase() throws RecognitionException {
		try {
			// gramatica.g:58:10: ( modif_acceso CLASS ID '{' ( member )* '}' )
			// gramatica.g:58:12: modif_acceso CLASS ID '{' ( member )* '}'
			{
			pushFollow(FOLLOW_modif_acceso_in_clase34);
			modif_acceso();
			state._fsp--;

			match(input,CLASS,FOLLOW_CLASS_in_clase36); 
			match(input,ID,FOLLOW_ID_in_clase38); 
			match(input,23,FOLLOW_23_in_clase40); 
			// gramatica.g:58:38: ( member )*
			loop2:
			while (true) {
				int alt2=2;
				int LA2_0 = input.LA(1);
				if ( (LA2_0==DOUBLE||(LA2_0 >= INT && LA2_0 <= PUBLIC)||LA2_0==VOID) ) {
					alt2=1;
				}

				switch (alt2) {
				case 1 :
					// gramatica.g:58:38: member
					{
					pushFollow(FOLLOW_member_in_clase42);
					member();
					state._fsp--;

					}
					break;

				default :
					break loop2;
				}
			}

			match(input,24,FOLLOW_24_in_clase45); 
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "clase"



	// $ANTLR start "member"
	// gramatica.g:60:1: member : ( method | attribute );
	public final void member() throws RecognitionException {
		try {
			// gramatica.g:60:10: ( method | attribute )
			int alt3=2;
			int LA3_0 = input.LA(1);
			if ( ((LA3_0 >= PRIVATE && LA3_0 <= PUBLIC)) ) {
				int LA3_1 = input.LA(2);
				if ( (LA3_1==DOUBLE||LA3_1==INT||LA3_1==VOID) ) {
					int LA3_2 = input.LA(3);
					if ( (LA3_2==ID) ) {
						int LA3_3 = input.LA(4);
						if ( (LA3_3==17) ) {
							alt3=1;
						}
						else if ( (LA3_3==COMMA||LA3_3==SEMICOLON) ) {
							alt3=2;
						}

						else {
							int nvaeMark = input.mark();
							try {
								for (int nvaeConsume = 0; nvaeConsume < 4 - 1; nvaeConsume++) {
									input.consume();
								}
								NoViableAltException nvae =
									new NoViableAltException("", 3, 3, input);
								throw nvae;
							} finally {
								input.rewind(nvaeMark);
							}
						}

					}

					else {
						int nvaeMark = input.mark();
						try {
							for (int nvaeConsume = 0; nvaeConsume < 3 - 1; nvaeConsume++) {
								input.consume();
							}
							NoViableAltException nvae =
								new NoViableAltException("", 3, 2, input);
							throw nvae;
						} finally {
							input.rewind(nvaeMark);
						}
					}

				}

				else {
					int nvaeMark = input.mark();
					try {
						input.consume();
						NoViableAltException nvae =
							new NoViableAltException("", 3, 1, input);
						throw nvae;
					} finally {
						input.rewind(nvaeMark);
					}
				}

			}
			else if ( (LA3_0==DOUBLE||LA3_0==INT||LA3_0==VOID) ) {
				int LA3_2 = input.LA(2);
				if ( (LA3_2==ID) ) {
					int LA3_3 = input.LA(3);
					if ( (LA3_3==17) ) {
						alt3=1;
					}
					else if ( (LA3_3==COMMA||LA3_3==SEMICOLON) ) {
						alt3=2;
					}

					else {
						int nvaeMark = input.mark();
						try {
							for (int nvaeConsume = 0; nvaeConsume < 3 - 1; nvaeConsume++) {
								input.consume();
							}
							NoViableAltException nvae =
								new NoViableAltException("", 3, 3, input);
							throw nvae;
						} finally {
							input.rewind(nvaeMark);
						}
					}

				}

				else {
					int nvaeMark = input.mark();
					try {
						input.consume();
						NoViableAltException nvae =
							new NoViableAltException("", 3, 2, input);
						throw nvae;
					} finally {
						input.rewind(nvaeMark);
					}
				}

			}

			else {
				NoViableAltException nvae =
					new NoViableAltException("", 3, 0, input);
				throw nvae;
			}

			switch (alt3) {
				case 1 :
					// gramatica.g:60:12: method
					{
					pushFollow(FOLLOW_method_in_member56);
					method();
					state._fsp--;

					}
					break;
				case 2 :
					// gramatica.g:60:21: attribute
					{
					pushFollow(FOLLOW_attribute_in_member60);
					attribute();
					state._fsp--;

					}
					break;

			}
		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "member"



	// $ANTLR start "attribute"
	// gramatica.g:62:1: attribute : ( modif_acceso )? tipo ID ( COMMA ID )* SEMICOLON ;
	public final void attribute() throws RecognitionException {
		try {
			// gramatica.g:62:10: ( ( modif_acceso )? tipo ID ( COMMA ID )* SEMICOLON )
			// gramatica.g:62:12: ( modif_acceso )? tipo ID ( COMMA ID )* SEMICOLON
			{
			// gramatica.g:62:12: ( modif_acceso )?
			int alt4=2;
			int LA4_0 = input.LA(1);
			if ( ((LA4_0 >= PRIVATE && LA4_0 <= PUBLIC)) ) {
				alt4=1;
			}
			switch (alt4) {
				case 1 :
					// gramatica.g:62:12: modif_acceso
					{
					pushFollow(FOLLOW_modif_acceso_in_attribute68);
					modif_acceso();
					state._fsp--;

					}
					break;

			}

			pushFollow(FOLLOW_tipo_in_attribute71);
			tipo();
			state._fsp--;

			match(input,ID,FOLLOW_ID_in_attribute73); 
			// gramatica.g:62:34: ( COMMA ID )*
			loop5:
			while (true) {
				int alt5=2;
				int LA5_0 = input.LA(1);
				if ( (LA5_0==COMMA) ) {
					alt5=1;
				}

				switch (alt5) {
				case 1 :
					// gramatica.g:62:35: COMMA ID
					{
					match(input,COMMA,FOLLOW_COMMA_in_attribute76); 
					match(input,ID,FOLLOW_ID_in_attribute78); 
					}
					break;

				default :
					break loop5;
				}
			}

			match(input,SEMICOLON,FOLLOW_SEMICOLON_in_attribute82); 
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "attribute"



	// $ANTLR start "method"
	// gramatica.g:64:1: method : ( modif_acceso )? tipo ID '(' ( decl_args )? ')' '{' ( sentence )* '}' ;
	public final void method() throws RecognitionException {
		try {
			// gramatica.g:64:10: ( ( modif_acceso )? tipo ID '(' ( decl_args )? ')' '{' ( sentence )* '}' )
			// gramatica.g:64:12: ( modif_acceso )? tipo ID '(' ( decl_args )? ')' '{' ( sentence )* '}'
			{
			// gramatica.g:64:12: ( modif_acceso )?
			int alt6=2;
			int LA6_0 = input.LA(1);
			if ( ((LA6_0 >= PRIVATE && LA6_0 <= PUBLIC)) ) {
				alt6=1;
			}
			switch (alt6) {
				case 1 :
					// gramatica.g:64:12: modif_acceso
					{
					pushFollow(FOLLOW_modif_acceso_in_method93);
					modif_acceso();
					state._fsp--;

					}
					break;

			}

			pushFollow(FOLLOW_tipo_in_method96);
			tipo();
			state._fsp--;

			match(input,ID,FOLLOW_ID_in_method98); 
			TSL.clear();
			match(input,17,FOLLOW_17_in_method113); 
			// gramatica.g:65:16: ( decl_args )?
			int alt7=2;
			int LA7_0 = input.LA(1);
			if ( (LA7_0==DOUBLE||LA7_0==INT||LA7_0==VOID) ) {
				alt7=1;
			}
			switch (alt7) {
				case 1 :
					// gramatica.g:65:16: decl_args
					{
					pushFollow(FOLLOW_decl_args_in_method115);
					decl_args();
					state._fsp--;

					}
					break;

			}

			match(input,18,FOLLOW_18_in_method118); 
			match(input,23,FOLLOW_23_in_method120); 
			// gramatica.g:65:35: ( sentence )*
			loop8:
			while (true) {
				int alt8=2;
				int LA8_0 = input.LA(1);
				if ( ((LA8_0 >= DOUBLE && LA8_0 <= INT)||LA8_0==VOID) ) {
					alt8=1;
				}

				switch (alt8) {
				case 1 :
					// gramatica.g:65:35: sentence
					{
					pushFollow(FOLLOW_sentence_in_method122);
					sentence();
					state._fsp--;

					}
					break;

				default :
					break loop8;
				}
			}

			match(input,24,FOLLOW_24_in_method125); 
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "method"



	// $ANTLR start "decl_args"
	// gramatica.g:67:1: decl_args : t1= tipo id1= ID ( COMMA t2= tipo id2= ID )* ;
	public final void decl_args() throws RecognitionException {
		Token id1=null;
		Token id2=null;
		ParserRuleReturnScope t1 =null;
		ParserRuleReturnScope t2 =null;

		try {
			// gramatica.g:68:5: (t1= tipo id1= ID ( COMMA t2= tipo id2= ID )* )
			// gramatica.g:68:7: t1= tipo id1= ID ( COMMA t2= tipo id2= ID )*
			{
			pushFollow(FOLLOW_tipo_in_decl_args140);
			t1=tipo();
			state._fsp--;

			id1=(Token)match(input,ID,FOLLOW_ID_in_decl_args144); 
			addSym((id1!=null?id1.getText():null),(t1!=null?input.toString(t1.start,t1.stop):null));
			// gramatica.g:69:7: ( COMMA t2= tipo id2= ID )*
			loop9:
			while (true) {
				int alt9=2;
				int LA9_0 = input.LA(1);
				if ( (LA9_0==COMMA) ) {
					alt9=1;
				}

				switch (alt9) {
				case 1 :
					// gramatica.g:69:8: COMMA t2= tipo id2= ID
					{
					match(input,COMMA,FOLLOW_COMMA_in_decl_args155); 
					pushFollow(FOLLOW_tipo_in_decl_args159);
					t2=tipo();
					state._fsp--;

					id2=(Token)match(input,ID,FOLLOW_ID_in_decl_args163); 
					addSym((id2!=null?id2.getText():null),(t2!=null?input.toString(t2.start,t2.stop):null));
					}
					break;

				default :
					break loop9;
				}
			}

			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "decl_args"



	// $ANTLR start "declVar_local"
	// gramatica.g:72:1: declVar_local : tipo id1= ID ( COMMA id2= ID )* SEMICOLON ;
	public final void declVar_local() throws RecognitionException {
		Token id1=null;
		Token id2=null;
		ParserRuleReturnScope tipo1 =null;

		try {
			// gramatica.g:73:5: ( tipo id1= ID ( COMMA id2= ID )* SEMICOLON )
			// gramatica.g:73:7: tipo id1= ID ( COMMA id2= ID )* SEMICOLON
			{
			pushFollow(FOLLOW_tipo_in_declVar_local184);
			tipo1=tipo();
			state._fsp--;

			id1=(Token)match(input,ID,FOLLOW_ID_in_declVar_local188); 
			addSym((id1!=null?id1.getText():null),(tipo1!=null?input.toString(tipo1.start,tipo1.stop):null));
			// gramatica.g:74:7: ( COMMA id2= ID )*
			loop10:
			while (true) {
				int alt10=2;
				int LA10_0 = input.LA(1);
				if ( (LA10_0==COMMA) ) {
					alt10=1;
				}

				switch (alt10) {
				case 1 :
					// gramatica.g:74:8: COMMA id2= ID
					{
					match(input,COMMA,FOLLOW_COMMA_in_declVar_local199); 
					id2=(Token)match(input,ID,FOLLOW_ID_in_declVar_local203); 
					addSym((id2!=null?id2.getText():null),(tipo1!=null?input.toString(tipo1.start,tipo1.stop):null));
					}
					break;

				default :
					break loop10;
				}
			}

			match(input,SEMICOLON,FOLLOW_SEMICOLON_in_declVar_local215); 
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "declVar_local"



	// $ANTLR start "modif_acceso"
	// gramatica.g:78:1: modif_acceso : ( PUBLIC | PRIVATE | PROTECTED );
	public final void modif_acceso() throws RecognitionException {
		try {
			// gramatica.g:78:13: ( PUBLIC | PRIVATE | PROTECTED )
			// gramatica.g:
			{
			if ( (input.LA(1) >= PRIVATE && input.LA(1) <= PUBLIC) ) {
				input.consume();
				state.errorRecovery=false;
			}
			else {
				MismatchedSetException mse = new MismatchedSetException(null,input);
				throw mse;
			}
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "modif_acceso"


	public static class tipo_return extends ParserRuleReturnScope {
	};


	// $ANTLR start "tipo"
	// gramatica.g:79:1: tipo : ( INT | DOUBLE | VOID );
	public final gramaticaParser.tipo_return tipo() throws RecognitionException {
		gramaticaParser.tipo_return retval = new gramaticaParser.tipo_return();
		retval.start = input.LT(1);

		try {
			// gramatica.g:79:13: ( INT | DOUBLE | VOID )
			// gramatica.g:
			{
			if ( input.LA(1)==DOUBLE||input.LA(1)==INT||input.LA(1)==VOID ) {
				input.consume();
				state.errorRecovery=false;
			}
			else {
				MismatchedSetException mse = new MismatchedSetException(null,input);
				throw mse;
			}
			}

			retval.stop = input.LT(-1);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "tipo"



	// $ANTLR start "sentence"
	// gramatica.g:81:1: sentence : ( assignment | declVar_local );
	public final void sentence() throws RecognitionException {
		try {
			// gramatica.g:81:13: ( assignment | declVar_local )
			int alt11=2;
			int LA11_0 = input.LA(1);
			if ( (LA11_0==ID) ) {
				alt11=1;
			}
			else if ( (LA11_0==DOUBLE||LA11_0==INT||LA11_0==VOID) ) {
				alt11=2;
			}

			else {
				NoViableAltException nvae =
					new NoViableAltException("", 11, 0, input);
				throw nvae;
			}

			switch (alt11) {
				case 1 :
					// gramatica.g:81:15: assignment
					{
					pushFollow(FOLLOW_assignment_in_sentence270);
					assignment();
					state._fsp--;

					}
					break;
				case 2 :
					// gramatica.g:81:28: declVar_local
					{
					pushFollow(FOLLOW_declVar_local_in_sentence274);
					declVar_local();
					state._fsp--;

					}
					break;

			}
		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "sentence"



	// $ANTLR start "assignment"
	// gramatica.g:83:1: assignment : ID '=' expr SEMICOLON ;
	public final void assignment() throws RecognitionException {
		Token ID3=null;
		ParserRuleReturnScope expr2 =null;

		try {
			// gramatica.g:84:5: ( ID '=' expr SEMICOLON )
			// gramatica.g:84:7: ID '=' expr SEMICOLON
			{
			ID3=(Token)match(input,ID,FOLLOW_ID_in_assignment287); 
			match(input,22,FOLLOW_22_in_assignment289); 
			pushFollow(FOLLOW_expr_in_assignment291);
			expr2=expr();
			state._fsp--;


			          int tEx = (expr2!=null?((gramaticaParser.expr_return)expr2).tipoExp:0);
			          int tId = searchSym((ID3!=null?ID3.getText():null));
			          if(tEx != tId){
			              write("Error de tipos: " + (ID3!=null?ID3.getText():null) + "=" + (expr2!=null?input.toString(expr2.start,expr2.stop):null));
			          }
			      
			match(input,SEMICOLON,FOLLOW_SEMICOLON_in_assignment307); 
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "assignment"


	public static class expr_return extends ParserRuleReturnScope {
		public int tipoExp;
	};


	// $ANTLR start "expr"
	// gramatica.g:95:1: expr returns [int tipoExp] : m1= multExpr ( ( '+' | '-' ) m2= multExpr )* ;
	public final gramaticaParser.expr_return expr() throws RecognitionException {
		gramaticaParser.expr_return retval = new gramaticaParser.expr_return();
		retval.start = input.LT(1);

		int m1 =0;
		int m2 =0;

		try {
			// gramatica.g:96:5: (m1= multExpr ( ( '+' | '-' ) m2= multExpr )* )
			// gramatica.g:96:7: m1= multExpr ( ( '+' | '-' ) m2= multExpr )*
			{
			pushFollow(FOLLOW_multExpr_in_expr330);
			m1=multExpr();
			state._fsp--;

			retval.tipoExp =m1;
			// gramatica.g:97:7: ( ( '+' | '-' ) m2= multExpr )*
			loop12:
			while (true) {
				int alt12=2;
				int LA12_0 = input.LA(1);
				if ( ((LA12_0 >= 20 && LA12_0 <= 21)) ) {
					alt12=1;
				}

				switch (alt12) {
				case 1 :
					// gramatica.g:97:8: ( '+' | '-' ) m2= multExpr
					{
					if ( (input.LA(1) >= 20 && input.LA(1) <= 21) ) {
						input.consume();
						state.errorRecovery=false;
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						throw mse;
					}
					pushFollow(FOLLOW_multExpr_in_expr349);
					m2=multExpr();
					state._fsp--;

					 if(m1 != m2) retval.tipoExp =3; 
					}
					break;

				default :
					break loop12;
				}
			}

			}

			retval.stop = input.LT(-1);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "expr"



	// $ANTLR start "multExpr"
	// gramatica.g:102:1: multExpr returns [int tipoMul] : a1= atom ( '*' a2= atom )* ;
	public final int multExpr() throws RecognitionException {
		int tipoMul = 0;


		int a1 =0;
		int a2 =0;

		try {
			// gramatica.g:103:5: (a1= atom ( '*' a2= atom )* )
			// gramatica.g:103:7: a1= atom ( '*' a2= atom )*
			{
			pushFollow(FOLLOW_atom_in_multExpr393);
			a1=atom();
			state._fsp--;

			tipoMul =a1;
			// gramatica.g:104:7: ( '*' a2= atom )*
			loop13:
			while (true) {
				int alt13=2;
				int LA13_0 = input.LA(1);
				if ( (LA13_0==19) ) {
					alt13=1;
				}

				switch (alt13) {
				case 1 :
					// gramatica.g:104:8: '*' a2= atom
					{
					match(input,19,FOLLOW_19_in_multExpr404); 
					pushFollow(FOLLOW_atom_in_multExpr408);
					a2=atom();
					state._fsp--;

					 if(a1 != a2) tipoMul =3; 
					}
					break;

				default :
					break loop13;
				}
			}

			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
		return tipoMul;
	}
	// $ANTLR end "multExpr"



	// $ANTLR start "atom"
	// gramatica.g:109:1: atom returns [int tipoAt] : ( ID | CINT | CDOUBLE | '(' expr ')' );
	public final int atom() throws RecognitionException {
		int tipoAt = 0;


		Token ID4=null;
		ParserRuleReturnScope expr5 =null;

		try {
			// gramatica.g:110:5: ( ID | CINT | CDOUBLE | '(' expr ')' )
			int alt14=4;
			switch ( input.LA(1) ) {
			case ID:
				{
				alt14=1;
				}
				break;
			case CINT:
				{
				alt14=2;
				}
				break;
			case CDOUBLE:
				{
				alt14=3;
				}
				break;
			case 17:
				{
				alt14=4;
				}
				break;
			default:
				NoViableAltException nvae =
					new NoViableAltException("", 14, 0, input);
				throw nvae;
			}
			switch (alt14) {
				case 1 :
					// gramatica.g:110:7: ID
					{
					ID4=(Token)match(input,ID,FOLLOW_ID_in_atom450); 
					 tipoAt = searchSym((ID4!=null?ID4.getText():null)); 
					}
					break;
				case 2 :
					// gramatica.g:111:7: CINT
					{
					match(input,CINT,FOLLOW_CINT_in_atom469); 
					 tipoAt = 1; 
					}
					break;
				case 3 :
					// gramatica.g:112:7: CDOUBLE
					{
					match(input,CDOUBLE,FOLLOW_CDOUBLE_in_atom486); 
					 tipoAt = 2; 
					}
					break;
				case 4 :
					// gramatica.g:113:7: '(' expr ')'
					{
					match(input,17,FOLLOW_17_in_atom500); 
					pushFollow(FOLLOW_expr_in_atom502);
					expr5=expr();
					state._fsp--;

					match(input,18,FOLLOW_18_in_atom504); 
					 tipoAt = (expr5!=null?((gramaticaParser.expr_return)expr5).tipoExp:0); 
					}
					break;

			}
		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
		return tipoAt;
	}
	// $ANTLR end "atom"

	// Delegated rules



	public static final BitSet FOLLOW_clase_in_inicial21 = new BitSet(new long[]{0x0000000000003802L});
	public static final BitSet FOLLOW_modif_acceso_in_clase34 = new BitSet(new long[]{0x0000000000000040L});
	public static final BitSet FOLLOW_CLASS_in_clase36 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_clase38 = new BitSet(new long[]{0x0000000000800000L});
	public static final BitSet FOLLOW_23_in_clase40 = new BitSet(new long[]{0x000000000100BD00L});
	public static final BitSet FOLLOW_member_in_clase42 = new BitSet(new long[]{0x000000000100BD00L});
	public static final BitSet FOLLOW_24_in_clase45 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_method_in_member56 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_attribute_in_member60 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_modif_acceso_in_attribute68 = new BitSet(new long[]{0x0000000000008500L});
	public static final BitSet FOLLOW_tipo_in_attribute71 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_attribute73 = new BitSet(new long[]{0x0000000000004080L});
	public static final BitSet FOLLOW_COMMA_in_attribute76 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_attribute78 = new BitSet(new long[]{0x0000000000004080L});
	public static final BitSet FOLLOW_SEMICOLON_in_attribute82 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_modif_acceso_in_method93 = new BitSet(new long[]{0x0000000000008500L});
	public static final BitSet FOLLOW_tipo_in_method96 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_method98 = new BitSet(new long[]{0x0000000000020000L});
	public static final BitSet FOLLOW_17_in_method113 = new BitSet(new long[]{0x0000000000048500L});
	public static final BitSet FOLLOW_decl_args_in_method115 = new BitSet(new long[]{0x0000000000040000L});
	public static final BitSet FOLLOW_18_in_method118 = new BitSet(new long[]{0x0000000000800000L});
	public static final BitSet FOLLOW_23_in_method120 = new BitSet(new long[]{0x0000000001008700L});
	public static final BitSet FOLLOW_sentence_in_method122 = new BitSet(new long[]{0x0000000001008700L});
	public static final BitSet FOLLOW_24_in_method125 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_tipo_in_decl_args140 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_decl_args144 = new BitSet(new long[]{0x0000000000000082L});
	public static final BitSet FOLLOW_COMMA_in_decl_args155 = new BitSet(new long[]{0x0000000000008500L});
	public static final BitSet FOLLOW_tipo_in_decl_args159 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_decl_args163 = new BitSet(new long[]{0x0000000000000082L});
	public static final BitSet FOLLOW_tipo_in_declVar_local184 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_declVar_local188 = new BitSet(new long[]{0x0000000000004080L});
	public static final BitSet FOLLOW_COMMA_in_declVar_local199 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_declVar_local203 = new BitSet(new long[]{0x0000000000004080L});
	public static final BitSet FOLLOW_SEMICOLON_in_declVar_local215 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_assignment_in_sentence270 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_declVar_local_in_sentence274 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_ID_in_assignment287 = new BitSet(new long[]{0x0000000000400000L});
	public static final BitSet FOLLOW_22_in_assignment289 = new BitSet(new long[]{0x0000000000020230L});
	public static final BitSet FOLLOW_expr_in_assignment291 = new BitSet(new long[]{0x0000000000004000L});
	public static final BitSet FOLLOW_SEMICOLON_in_assignment307 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_multExpr_in_expr330 = new BitSet(new long[]{0x0000000000300002L});
	public static final BitSet FOLLOW_set_in_expr341 = new BitSet(new long[]{0x0000000000020230L});
	public static final BitSet FOLLOW_multExpr_in_expr349 = new BitSet(new long[]{0x0000000000300002L});
	public static final BitSet FOLLOW_atom_in_multExpr393 = new BitSet(new long[]{0x0000000000080002L});
	public static final BitSet FOLLOW_19_in_multExpr404 = new BitSet(new long[]{0x0000000000020230L});
	public static final BitSet FOLLOW_atom_in_multExpr408 = new BitSet(new long[]{0x0000000000080002L});
	public static final BitSet FOLLOW_ID_in_atom450 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_CINT_in_atom469 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_CDOUBLE_in_atom486 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_17_in_atom500 = new BitSet(new long[]{0x0000000000020230L});
	public static final BitSet FOLLOW_expr_in_atom502 = new BitSet(new long[]{0x0000000000040000L});
	public static final BitSet FOLLOW_18_in_atom504 = new BitSet(new long[]{0x0000000000000002L});
}
