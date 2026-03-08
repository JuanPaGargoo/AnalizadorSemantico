package analizador;
// $ANTLR 3.5.2 gramatica.g 2026-03-08 14:15:10

import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class gramaticaLexer extends Lexer {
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
	// delegators
	public Lexer[] getDelegates() {
		return new Lexer[] {};
	}

	public gramaticaLexer() {} 
	public gramaticaLexer(CharStream input) {
		this(input, new RecognizerSharedState());
	}
	public gramaticaLexer(CharStream input, RecognizerSharedState state) {
		super(input,state);
	}
	@Override public String getGrammarFileName() { return "gramatica.g"; }

	// $ANTLR start "T__17"
	public final void mT__17() throws RecognitionException {
		try {
			int _type = T__17;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:2:7: ( '(' )
			// gramatica.g:2:9: '('
			{
			match('('); 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__17"

	// $ANTLR start "T__18"
	public final void mT__18() throws RecognitionException {
		try {
			int _type = T__18;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:3:7: ( ')' )
			// gramatica.g:3:9: ')'
			{
			match(')'); 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__18"

	// $ANTLR start "T__19"
	public final void mT__19() throws RecognitionException {
		try {
			int _type = T__19;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:4:7: ( '*' )
			// gramatica.g:4:9: '*'
			{
			match('*'); 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__19"

	// $ANTLR start "T__20"
	public final void mT__20() throws RecognitionException {
		try {
			int _type = T__20;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:5:7: ( '+' )
			// gramatica.g:5:9: '+'
			{
			match('+'); 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__20"

	// $ANTLR start "T__21"
	public final void mT__21() throws RecognitionException {
		try {
			int _type = T__21;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:6:7: ( '-' )
			// gramatica.g:6:9: '-'
			{
			match('-'); 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__21"

	// $ANTLR start "T__22"
	public final void mT__22() throws RecognitionException {
		try {
			int _type = T__22;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:7:7: ( '=' )
			// gramatica.g:7:9: '='
			{
			match('='); 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__22"

	// $ANTLR start "T__23"
	public final void mT__23() throws RecognitionException {
		try {
			int _type = T__23;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:8:7: ( '{' )
			// gramatica.g:8:9: '{'
			{
			match('{'); 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__23"

	// $ANTLR start "T__24"
	public final void mT__24() throws RecognitionException {
		try {
			int _type = T__24;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:9:7: ( '}' )
			// gramatica.g:9:9: '}'
			{
			match('}'); 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__24"

	// $ANTLR start "INT"
	public final void mINT() throws RecognitionException {
		try {
			int _type = INT;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:116:11: ( 'int' )
			// gramatica.g:116:13: 'int'
			{
			match("int"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "INT"

	// $ANTLR start "DOUBLE"
	public final void mDOUBLE() throws RecognitionException {
		try {
			int _type = DOUBLE;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:117:11: ( 'double' )
			// gramatica.g:117:13: 'double'
			{
			match("double"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "DOUBLE"

	// $ANTLR start "VOID"
	public final void mVOID() throws RecognitionException {
		try {
			int _type = VOID;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:118:11: ( 'void' )
			// gramatica.g:118:13: 'void'
			{
			match("void"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "VOID"

	// $ANTLR start "PUBLIC"
	public final void mPUBLIC() throws RecognitionException {
		try {
			int _type = PUBLIC;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:119:11: ( 'public' )
			// gramatica.g:119:13: 'public'
			{
			match("public"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "PUBLIC"

	// $ANTLR start "PRIVATE"
	public final void mPRIVATE() throws RecognitionException {
		try {
			int _type = PRIVATE;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:120:11: ( 'private' )
			// gramatica.g:120:13: 'private'
			{
			match("private"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "PRIVATE"

	// $ANTLR start "PROTECTED"
	public final void mPROTECTED() throws RecognitionException {
		try {
			int _type = PROTECTED;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:121:11: ( 'protected' )
			// gramatica.g:121:13: 'protected'
			{
			match("protected"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "PROTECTED"

	// $ANTLR start "CLASS"
	public final void mCLASS() throws RecognitionException {
		try {
			int _type = CLASS;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:122:11: ( 'class' )
			// gramatica.g:122:13: 'class'
			{
			match("class"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "CLASS"

	// $ANTLR start "SEMICOLON"
	public final void mSEMICOLON() throws RecognitionException {
		try {
			int _type = SEMICOLON;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:124:11: ( ';' )
			// gramatica.g:124:13: ';'
			{
			match(';'); 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "SEMICOLON"

	// $ANTLR start "COMMA"
	public final void mCOMMA() throws RecognitionException {
		try {
			int _type = COMMA;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:125:11: ( ',' )
			// gramatica.g:125:13: ','
			{
			match(','); 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "COMMA"

	// $ANTLR start "CINT"
	public final void mCINT() throws RecognitionException {
		try {
			int _type = CINT;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:126:11: ( ( '0' .. '9' )+ )
			// gramatica.g:126:13: ( '0' .. '9' )+
			{
			// gramatica.g:126:13: ( '0' .. '9' )+
			int cnt1=0;
			loop1:
			while (true) {
				int alt1=2;
				int LA1_0 = input.LA(1);
				if ( ((LA1_0 >= '0' && LA1_0 <= '9')) ) {
					alt1=1;
				}

				switch (alt1) {
				case 1 :
					// gramatica.g:
					{
					if ( (input.LA(1) >= '0' && input.LA(1) <= '9') ) {
						input.consume();
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						recover(mse);
						throw mse;
					}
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

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "CINT"

	// $ANTLR start "CDOUBLE"
	public final void mCDOUBLE() throws RecognitionException {
		try {
			int _type = CDOUBLE;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:127:11: ( CINT '.' CINT )
			// gramatica.g:127:13: CINT '.' CINT
			{
			mCINT(); 

			match('.'); 
			mCINT(); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "CDOUBLE"

	// $ANTLR start "ID"
	public final void mID() throws RecognitionException {
		try {
			int _type = ID;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:129:11: ( ( 'a' .. 'z' | 'A' .. 'Z' ) ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' )* )
			// gramatica.g:129:13: ( 'a' .. 'z' | 'A' .. 'Z' ) ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' )*
			{
			if ( (input.LA(1) >= 'A' && input.LA(1) <= 'Z')||(input.LA(1) >= 'a' && input.LA(1) <= 'z') ) {
				input.consume();
			}
			else {
				MismatchedSetException mse = new MismatchedSetException(null,input);
				recover(mse);
				throw mse;
			}
			// gramatica.g:129:33: ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' )*
			loop2:
			while (true) {
				int alt2=2;
				int LA2_0 = input.LA(1);
				if ( ((LA2_0 >= '0' && LA2_0 <= '9')||(LA2_0 >= 'A' && LA2_0 <= 'Z')||(LA2_0 >= 'a' && LA2_0 <= 'z')) ) {
					alt2=1;
				}

				switch (alt2) {
				case 1 :
					// gramatica.g:
					{
					if ( (input.LA(1) >= '0' && input.LA(1) <= '9')||(input.LA(1) >= 'A' && input.LA(1) <= 'Z')||(input.LA(1) >= 'a' && input.LA(1) <= 'z') ) {
						input.consume();
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						recover(mse);
						throw mse;
					}
					}
					break;

				default :
					break loop2;
				}
			}

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "ID"

	// $ANTLR start "WS"
	public final void mWS() throws RecognitionException {
		try {
			int _type = WS;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// gramatica.g:130:11: ( ( ' ' | '\\n' | '\\r' | '\\t' )+ )
			// gramatica.g:130:13: ( ' ' | '\\n' | '\\r' | '\\t' )+
			{
			// gramatica.g:130:13: ( ' ' | '\\n' | '\\r' | '\\t' )+
			int cnt3=0;
			loop3:
			while (true) {
				int alt3=2;
				int LA3_0 = input.LA(1);
				if ( ((LA3_0 >= '\t' && LA3_0 <= '\n')||LA3_0=='\r'||LA3_0==' ') ) {
					alt3=1;
				}

				switch (alt3) {
				case 1 :
					// gramatica.g:
					{
					if ( (input.LA(1) >= '\t' && input.LA(1) <= '\n')||input.LA(1)=='\r'||input.LA(1)==' ' ) {
						input.consume();
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						recover(mse);
						throw mse;
					}
					}
					break;

				default :
					if ( cnt3 >= 1 ) break loop3;
					EarlyExitException eee = new EarlyExitException(3, input);
					throw eee;
				}
				cnt3++;
			}

			 _channel=HIDDEN; 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "WS"

	@Override
	public void mTokens() throws RecognitionException {
		// gramatica.g:1:8: ( T__17 | T__18 | T__19 | T__20 | T__21 | T__22 | T__23 | T__24 | INT | DOUBLE | VOID | PUBLIC | PRIVATE | PROTECTED | CLASS | SEMICOLON | COMMA | CINT | CDOUBLE | ID | WS )
		int alt4=21;
		alt4 = dfa4.predict(input);
		switch (alt4) {
			case 1 :
				// gramatica.g:1:10: T__17
				{
				mT__17(); 

				}
				break;
			case 2 :
				// gramatica.g:1:16: T__18
				{
				mT__18(); 

				}
				break;
			case 3 :
				// gramatica.g:1:22: T__19
				{
				mT__19(); 

				}
				break;
			case 4 :
				// gramatica.g:1:28: T__20
				{
				mT__20(); 

				}
				break;
			case 5 :
				// gramatica.g:1:34: T__21
				{
				mT__21(); 

				}
				break;
			case 6 :
				// gramatica.g:1:40: T__22
				{
				mT__22(); 

				}
				break;
			case 7 :
				// gramatica.g:1:46: T__23
				{
				mT__23(); 

				}
				break;
			case 8 :
				// gramatica.g:1:52: T__24
				{
				mT__24(); 

				}
				break;
			case 9 :
				// gramatica.g:1:58: INT
				{
				mINT(); 

				}
				break;
			case 10 :
				// gramatica.g:1:62: DOUBLE
				{
				mDOUBLE(); 

				}
				break;
			case 11 :
				// gramatica.g:1:69: VOID
				{
				mVOID(); 

				}
				break;
			case 12 :
				// gramatica.g:1:74: PUBLIC
				{
				mPUBLIC(); 

				}
				break;
			case 13 :
				// gramatica.g:1:81: PRIVATE
				{
				mPRIVATE(); 

				}
				break;
			case 14 :
				// gramatica.g:1:89: PROTECTED
				{
				mPROTECTED(); 

				}
				break;
			case 15 :
				// gramatica.g:1:99: CLASS
				{
				mCLASS(); 

				}
				break;
			case 16 :
				// gramatica.g:1:105: SEMICOLON
				{
				mSEMICOLON(); 

				}
				break;
			case 17 :
				// gramatica.g:1:115: COMMA
				{
				mCOMMA(); 

				}
				break;
			case 18 :
				// gramatica.g:1:121: CINT
				{
				mCINT(); 

				}
				break;
			case 19 :
				// gramatica.g:1:126: CDOUBLE
				{
				mCDOUBLE(); 

				}
				break;
			case 20 :
				// gramatica.g:1:134: ID
				{
				mID(); 

				}
				break;
			case 21 :
				// gramatica.g:1:137: WS
				{
				mWS(); 

				}
				break;

		}
	}


	protected DFA4 dfa4 = new DFA4(this);
	static final String DFA4_eotS =
		"\11\uffff\5\21\2\uffff\1\31\2\uffff\6\21\2\uffff\1\42\6\21\1\uffff\1\21"+
		"\1\52\5\21\1\uffff\3\21\1\63\1\64\1\65\2\21\3\uffff\1\70\1\21\1\uffff"+
		"\1\21\1\73\1\uffff";
	static final String DFA4_eofS =
		"\74\uffff";
	static final String DFA4_minS =
		"\1\11\10\uffff\1\156\2\157\1\162\1\154\2\uffff\1\56\2\uffff\1\164\1\165"+
		"\1\151\1\142\1\151\1\141\2\uffff\1\60\1\142\1\144\1\154\1\166\1\164\1"+
		"\163\1\uffff\1\154\1\60\1\151\1\141\1\145\1\163\1\145\1\uffff\1\143\1"+
		"\164\1\143\3\60\1\145\1\164\3\uffff\1\60\1\145\1\uffff\1\144\1\60\1\uffff";
	static final String DFA4_maxS =
		"\1\175\10\uffff\1\156\2\157\1\165\1\154\2\uffff\1\71\2\uffff\1\164\1\165"+
		"\1\151\1\142\1\157\1\141\2\uffff\1\172\1\142\1\144\1\154\1\166\1\164\1"+
		"\163\1\uffff\1\154\1\172\1\151\1\141\1\145\1\163\1\145\1\uffff\1\143\1"+
		"\164\1\143\3\172\1\145\1\164\3\uffff\1\172\1\145\1\uffff\1\144\1\172\1"+
		"\uffff";
	static final String DFA4_acceptS =
		"\1\uffff\1\1\1\2\1\3\1\4\1\5\1\6\1\7\1\10\5\uffff\1\20\1\21\1\uffff\1"+
		"\24\1\25\6\uffff\1\22\1\23\7\uffff\1\11\7\uffff\1\13\10\uffff\1\17\1\12"+
		"\1\14\2\uffff\1\15\2\uffff\1\16";
	static final String DFA4_specialS =
		"\74\uffff}>";
	static final String[] DFA4_transitionS = {
			"\2\22\2\uffff\1\22\22\uffff\1\22\7\uffff\1\1\1\2\1\3\1\4\1\17\1\5\2\uffff"+
			"\12\20\1\uffff\1\16\1\uffff\1\6\3\uffff\32\21\6\uffff\2\21\1\15\1\12"+
			"\4\21\1\11\6\21\1\14\5\21\1\13\4\21\1\7\1\uffff\1\10",
			"",
			"",
			"",
			"",
			"",
			"",
			"",
			"",
			"\1\23",
			"\1\24",
			"\1\25",
			"\1\27\2\uffff\1\26",
			"\1\30",
			"",
			"",
			"\1\32\1\uffff\12\20",
			"",
			"",
			"\1\33",
			"\1\34",
			"\1\35",
			"\1\36",
			"\1\37\5\uffff\1\40",
			"\1\41",
			"",
			"",
			"\12\21\7\uffff\32\21\6\uffff\32\21",
			"\1\43",
			"\1\44",
			"\1\45",
			"\1\46",
			"\1\47",
			"\1\50",
			"",
			"\1\51",
			"\12\21\7\uffff\32\21\6\uffff\32\21",
			"\1\53",
			"\1\54",
			"\1\55",
			"\1\56",
			"\1\57",
			"",
			"\1\60",
			"\1\61",
			"\1\62",
			"\12\21\7\uffff\32\21\6\uffff\32\21",
			"\12\21\7\uffff\32\21\6\uffff\32\21",
			"\12\21\7\uffff\32\21\6\uffff\32\21",
			"\1\66",
			"\1\67",
			"",
			"",
			"",
			"\12\21\7\uffff\32\21\6\uffff\32\21",
			"\1\71",
			"",
			"\1\72",
			"\12\21\7\uffff\32\21\6\uffff\32\21",
			""
	};

	static final short[] DFA4_eot = DFA.unpackEncodedString(DFA4_eotS);
	static final short[] DFA4_eof = DFA.unpackEncodedString(DFA4_eofS);
	static final char[] DFA4_min = DFA.unpackEncodedStringToUnsignedChars(DFA4_minS);
	static final char[] DFA4_max = DFA.unpackEncodedStringToUnsignedChars(DFA4_maxS);
	static final short[] DFA4_accept = DFA.unpackEncodedString(DFA4_acceptS);
	static final short[] DFA4_special = DFA.unpackEncodedString(DFA4_specialS);
	static final short[][] DFA4_transition;

	static {
		int numStates = DFA4_transitionS.length;
		DFA4_transition = new short[numStates][];
		for (int i=0; i<numStates; i++) {
			DFA4_transition[i] = DFA.unpackEncodedString(DFA4_transitionS[i]);
		}
	}

	protected class DFA4 extends DFA {

		public DFA4(BaseRecognizer recognizer) {
			this.recognizer = recognizer;
			this.decisionNumber = 4;
			this.eot = DFA4_eot;
			this.eof = DFA4_eof;
			this.min = DFA4_min;
			this.max = DFA4_max;
			this.accept = DFA4_accept;
			this.special = DFA4_special;
			this.transition = DFA4_transition;
		}
		@Override
		public String getDescription() {
			return "1:1: Tokens : ( T__17 | T__18 | T__19 | T__20 | T__21 | T__22 | T__23 | T__24 | INT | DOUBLE | VOID | PUBLIC | PRIVATE | PROTECTED | CLASS | SEMICOLON | COMMA | CINT | CDOUBLE | ID | WS );";
		}
	}

}
