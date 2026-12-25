package antlr.actions.cpp;

import antlr.ANTLRStringBuffer;
import antlr.ActionTransInfo;
import antlr.ByteBuffer;
import antlr.CharBuffer;
import antlr.CharScanner;
import antlr.CharStreamException;
import antlr.CharStreamIOException;
import antlr.CodeGenerator;
import antlr.InputBuffer;
import antlr.LexerSharedInputState;
import antlr.MismatchedCharException;
import antlr.NoViableAltForCharException;
import antlr.RecognitionException;
import antlr.RuleBlock;
import antlr.Token;
import antlr.TokenStreamException;
import antlr.TokenStreamIOException;
import antlr.TokenStreamRecognitionException;
import antlr.Tool;
import antlr.collections.impl.BitSet;
import antlr.collections.impl.Vector;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.util.Hashtable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ActionLexer extends CharScanner implements ActionLexerTokenTypes {
    private Tool antlrTool;
    protected RuleBlock currentRule;
    protected CodeGenerator generator;
    protected int lineOffset;
    ActionTransInfo transInfo;
    public static final BitSet _tokenSet_0 = new BitSet(mk_tokenSet_0());
    public static final BitSet _tokenSet_1 = new BitSet(mk_tokenSet_1());
    public static final BitSet _tokenSet_2 = new BitSet(mk_tokenSet_2());
    public static final BitSet _tokenSet_3 = new BitSet(mk_tokenSet_3());
    public static final BitSet _tokenSet_4 = new BitSet(mk_tokenSet_4());
    public static final BitSet _tokenSet_5 = new BitSet(mk_tokenSet_5());
    public static final BitSet _tokenSet_6 = new BitSet(mk_tokenSet_6());
    public static final BitSet _tokenSet_7 = new BitSet(mk_tokenSet_7());
    public static final BitSet _tokenSet_8 = new BitSet(mk_tokenSet_8());
    public static final BitSet _tokenSet_9 = new BitSet(mk_tokenSet_9());
    public static final BitSet _tokenSet_10 = new BitSet(mk_tokenSet_10());
    public static final BitSet _tokenSet_11 = new BitSet(mk_tokenSet_11());
    public static final BitSet _tokenSet_12 = new BitSet(mk_tokenSet_12());
    public static final BitSet _tokenSet_13 = new BitSet(mk_tokenSet_13());
    public static final BitSet _tokenSet_14 = new BitSet(mk_tokenSet_14());
    public static final BitSet _tokenSet_15 = new BitSet(mk_tokenSet_15());
    public static final BitSet _tokenSet_16 = new BitSet(mk_tokenSet_16());
    public static final BitSet _tokenSet_17 = new BitSet(mk_tokenSet_17());
    public static final BitSet _tokenSet_18 = new BitSet(mk_tokenSet_18());
    public static final BitSet _tokenSet_19 = new BitSet(mk_tokenSet_19());
    public static final BitSet _tokenSet_20 = new BitSet(mk_tokenSet_20());
    public static final BitSet _tokenSet_21 = new BitSet(mk_tokenSet_21());
    public static final BitSet _tokenSet_22 = new BitSet(mk_tokenSet_22());
    public static final BitSet _tokenSet_23 = new BitSet(mk_tokenSet_23());
    public static final BitSet _tokenSet_24 = new BitSet(mk_tokenSet_24());
    public static final BitSet _tokenSet_25 = new BitSet(mk_tokenSet_25());
    public static final BitSet _tokenSet_26 = new BitSet(mk_tokenSet_26());

    public ActionLexer(String str, RuleBlock ruleBlock, CodeGenerator codeGenerator, ActionTransInfo actionTransInfo) {
        this(new StringReader(str));
        this.currentRule = ruleBlock;
        this.generator = codeGenerator;
        this.transInfo = actionTransInfo;
    }

    private static final long[] mk_tokenSet_10() {
        return new long[]{576188709074894848L, 576460745995190270L, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_11() {
        return new long[]{576208504579171840L, 576460746532061182L, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_12() {
        return new long[]{288230376151711744L, 576460745995190270L, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_13() {
        return new long[]{3747275269732312576L, 671088640, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_15() {
        return new long[]{576183181451994624L, 576460746129407998L, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_16() {
        return new long[]{2306051920717948416L, 536870912, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_17() {
        return new long[]{2305843013508670976L, 0, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_18() {
        return new long[]{208911504254464L, 536870912, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_19() {
        return new long[]{288231527202947072L, 576460746129407998L, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_20() {
        return new long[]{189120294954496L, 0, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_21() {
        return new long[]{576370098428716544L, 576460746129407998L, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_22() {
        return new long[]{576315157207066112L, 576460746666278910L, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_23() {
        return new long[]{576190912393127424L, 576460745995190270L, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_24() {
        return new long[]{576188713369871872L, 576460745995190270L, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_25() {
        return new long[]{576459193230304768L, 576460746532061182L, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_26() {
        return new long[]{576388824486127104L, 576460746532061182L, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_3() {
        return new long[]{288230380446688768L, 576460745995190270L, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_4() {
        return new long[]{4294977024L, 0, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_5() {
        return new long[]{1103806604800L, 0, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_6() {
        return new long[]{576189812881499648L, 576460745995190270L, 0, 0, 0};
    }

    private static final long[] mk_tokenSet_9() {
        return new long[]{576179277326712832L, 576460745995190270L, 0, 0, 0};
    }

    @Override // antlr.CharScanner
    public void reportError(RecognitionException recognitionException) {
        Tool tool = this.antlrTool;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Syntax error in action: ");
        stringBuffer.append(recognitionException);
        tool.error(stringBuffer.toString(), getFilename(), getLine(), getColumn());
    }

    private static final long[] mk_tokenSet_0() {
        long[] jArr = new long[8];
        jArr[0] = -103079215112L;
        for (int i = 1; i <= 3; i++) {
            jArr[i] = -1;
        }
        return jArr;
    }

    private static final long[] mk_tokenSet_1() {
        long[] jArr = new long[8];
        jArr[0] = -145135534866440L;
        for (int i = 1; i <= 3; i++) {
            jArr[i] = -1;
        }
        return jArr;
    }

    private static final long[] mk_tokenSet_14() {
        long[] jArr = new long[8];
        jArr[0] = -4611686018427387912L;
        for (int i = 1; i <= 3; i++) {
            jArr[i] = -1;
        }
        return jArr;
    }

    private static final long[] mk_tokenSet_2() {
        long[] jArr = new long[8];
        jArr[0] = -141407503262728L;
        for (int i = 1; i <= 3; i++) {
            jArr[i] = -1;
        }
        return jArr;
    }

    private static final long[] mk_tokenSet_7() {
        long[] jArr = new long[8];
        jArr[0] = -17179869192L;
        jArr[1] = -268435457;
        for (int i = 2; i <= 3; i++) {
            jArr[i] = -1;
        }
        return jArr;
    }

    private static final long[] mk_tokenSet_8() {
        long[] jArr = new long[8];
        jArr[0] = -549755813896L;
        jArr[1] = -268435457;
        for (int i = 2; i <= 3; i++) {
            jArr[i] = -1;
        }
        return jArr;
    }

    public final void mACTION(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        int i = 0;
        while (true) {
            char cLA = LA(1);
            if (cLA == '#') {
                mAST_ITEM(false);
            } else if (cLA == '$') {
                mTEXT_ITEM(false);
            } else if (!_tokenSet_0.member(LA(1))) {
                break;
            } else {
                mSTUFF(false);
            }
            i++;
        }
        if (i < 1) {
            throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
        }
        if (z) {
            tokenMakeToken = makeToken(4);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    protected final void mARG(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        char cLA = LA(1);
        char c9 = 255;
        if (cLA != '\'') {
            switch (cLA) {
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9':
                    mINT_OR_FLOAT(false);
                    break;
                default:
                    if (_tokenSet_19.member(LA(1)) && LA(2) >= 3 && LA(2) <= 255 && LA(3) >= 3 && LA(3) <= 255) {
                        mTREE_ELEMENT(false);
                    } else {
                        if (LA(1) != '\"' || LA(2) < 3 || LA(2) > 255 || LA(3) < 3 || LA(3) > 255) {
                            throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                        }
                        mSTRING(false);
                    }
                    break;
            }
        } else {
            mCHAR(false);
        }
        for (int i = 2; _tokenSet_20.member(LA(1)) && _tokenSet_21.member(LA(i)) && LA(3) >= 3 && LA(3) <= c9; i = 2) {
            char cLA2 = LA(1);
            if (cLA2 == '\t' || cLA2 == '\n' || cLA2 == '\r' || cLA2 == ' ') {
                mWS(false);
            } else if (cLA2 != '-' && cLA2 != '/' && cLA2 != '*' && cLA2 != '+') {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
            char cLA3 = LA(1);
            if (cLA3 == '*') {
                match('*');
            } else if (cLA3 == '+') {
                match('+');
            } else if (cLA3 == '-') {
                match('-');
            } else {
                if (cLA3 != '/') {
                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                }
                match('/');
            }
            char cLA4 = LA(1);
            if (cLA4 == '\t' || cLA4 == '\n' || cLA4 == '\r' || cLA4 == ' ') {
                mWS(false);
            } else if (cLA4 != '_' && cLA4 != '\"' && cLA4 != '#' && cLA4 != '\'' && cLA4 != '(') {
                switch (cLA4) {
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                    case ':':
                        continue;
                    default:
                        switch (cLA4) {
                            case 'A':
                            case 'B':
                            case 'C':
                            case 'D':
                            case 'E':
                            case 'F':
                            case 'G':
                            case 'H':
                            case 'I':
                            case 'J':
                            case 'K':
                            case 'L':
                            case 'M':
                            case 'N':
                            case 'O':
                            case 'P':
                            case 'Q':
                            case 'R':
                            case 'S':
                            case 'T':
                            case 'U':
                            case 'V':
                            case 'W':
                            case 'X':
                            case 'Y':
                            case 'Z':
                            case '[':
                                continue;
                            default:
                                switch (cLA4) {
                                    case 'a':
                                    case 'b':
                                    case 'c':
                                    case 'd':
                                    case 'e':
                                    case 'f':
                                    case 'g':
                                    case 'h':
                                    case 'i':
                                    case 'j':
                                    case 'k':
                                    case 'l':
                                    case 'm':
                                    case 'n':
                                    case 'o':
                                    case 'p':
                                    case 'q':
                                    case 'r':
                                    case 's':
                                    case 't':
                                    case 'u':
                                    case 'v':
                                    case 'w':
                                    case 'x':
                                    case 'y':
                                    case 'z':
                                        break;
                                    default:
                                        throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                                }
                                break;
                        }
                        break;
                }
            }
            mARG(false);
            c9 = 255;
        }
        if (z) {
            tokenMakeToken = makeToken(16);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0126 */
    /* JADX WARN: Code duplicated, block: B:51:0x013c */
    /* JADX WARN: Code duplicated, block: B:58:0x015b */
    protected final void mAST_CONSTRUCTOR(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token token;
        char cLA;
        int length = this.text.length();
        int length2 = this.text.length();
        match('[');
        this.text.setLength(length2);
        char cLA2 = LA(1);
        if (cLA2 != '\t' && cLA2 != '\n' && cLA2 != '\r' && cLA2 != ' ') {
            if (cLA2 != '(' && cLA2 != '_' && cLA2 != '\"' && cLA2 != '#') {
                switch (cLA2) {
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                    case ':':
                        break;
                    default:
                        switch (cLA2) {
                            case 'A':
                            case 'B':
                            case 'C':
                            case 'D':
                            case 'E':
                            case 'F':
                            case 'G':
                            case 'H':
                            case 'I':
                            case 'J':
                            case 'K':
                            case 'L':
                            case 'M':
                            case 'N':
                            case 'O':
                            case 'P':
                            case 'Q':
                            case 'R':
                            case 'S':
                            case 'T':
                            case 'U':
                            case 'V':
                            case 'W':
                            case 'X':
                            case 'Y':
                            case 'Z':
                            case '[':
                                break;
                            default:
                                switch (cLA2) {
                                    case 'a':
                                    case 'b':
                                    case 'c':
                                    case 'd':
                                    case 'e':
                                    case 'f':
                                    case 'g':
                                    case 'h':
                                    case 'i':
                                    case 'j':
                                    case 'k':
                                    case 'l':
                                    case 'm':
                                    case 'n':
                                    case 'o':
                                    case 'p':
                                    case 'q':
                                    case 'r':
                                    case 's':
                                    case 't':
                                    case 'u':
                                    case 'v':
                                    case 'w':
                                    case 'x':
                                    case 'y':
                                    case 'z':
                                        break;
                                    default:
                                        throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                                }
                                break;
                        }
                        break;
                }
            }
        } else {
            int length3 = this.text.length();
            mWS(false);
            this.text.setLength(length3);
        }
        int length4 = this.text.length();
        mAST_CTOR_ELEMENT(true);
        this.text.setLength(length4);
        Token token2 = this._returnToken;
        char cLA3 = LA(1);
        if (cLA3 == '\t' || cLA3 == '\n' || cLA3 == '\r' || cLA3 == ' ') {
            int length5 = this.text.length();
            mWS(false);
            this.text.setLength(length5);
        } else if (cLA3 != ',' && cLA3 != ']') {
            throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
        }
        char cLA4 = LA(1);
        Token tokenMakeToken = null;
        if (cLA4 == ',') {
            int length6 = this.text.length();
            match(',');
            this.text.setLength(length6);
            char cLA5 = LA(1);
            if (cLA5 != '\t' && cLA5 != '\n' && cLA5 != '\r' && cLA5 != ' ') {
                if (cLA5 != '(' && cLA5 != '_' && cLA5 != '\"' && cLA5 != '#') {
                    switch (cLA5) {
                        default:
                            switch (cLA5) {
                                default:
                                    switch (cLA5) {
                                        case 'a':
                                        case 'b':
                                        case 'c':
                                        case 'd':
                                        case 'e':
                                        case 'f':
                                        case 'g':
                                        case 'h':
                                        case 'i':
                                        case 'j':
                                        case 'k':
                                        case 'l':
                                        case 'm':
                                        case 'n':
                                        case 'o':
                                        case 'p':
                                        case 'q':
                                        case 'r':
                                        case 's':
                                        case 't':
                                        case 'u':
                                        case 'v':
                                        case 'w':
                                        case 'x':
                                        case 'y':
                                        case 'z':
                                            break;
                                        default:
                                            throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                                    }
                                case 'A':
                                case 'B':
                                case 'C':
                                case 'D':
                                case 'E':
                                case 'F':
                                case 'G':
                                case 'H':
                                case 'I':
                                case 'J':
                                case 'K':
                                case 'L':
                                case 'M':
                                case 'N':
                                case 'O':
                                case 'P':
                                case 'Q':
                                case 'R':
                                case 'S':
                                case 'T':
                                case 'U':
                                case 'V':
                                case 'W':
                                case 'X':
                                case 'Y':
                                case 'Z':
                                case '[':
                                    int length7 = this.text.length();
                                    mAST_CTOR_ELEMENT(true);
                                    this.text.setLength(length7);
                                    token = this._returnToken;
                                    cLA = LA(1);
                                    if (cLA == '\t' || cLA == '\n' || cLA == '\r' || cLA == ' ') {
                                        int length8 = this.text.length();
                                        mWS(false);
                                        this.text.setLength(length8);
                                    } else if (cLA != ']') {
                                        throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                                    }
                                    break;
                            }
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                        case '8':
                        case '9':
                        case ':':
                            int length9 = this.text.length();
                            mAST_CTOR_ELEMENT(true);
                            this.text.setLength(length9);
                            token = this._returnToken;
                            cLA = LA(1);
                            if (cLA == '\t') {
                                int length10 = this.text.length();
                                mWS(false);
                                this.text.setLength(length10);
                            } else {
                                int length11 = this.text.length();
                                mWS(false);
                                this.text.setLength(length11);
                            }
                            break;
                    }
                }
            } else {
                int length12 = this.text.length();
                mWS(false);
                this.text.setLength(length12);
            }
            int length13 = this.text.length();
            mAST_CTOR_ELEMENT(true);
            this.text.setLength(length13);
            token = this._returnToken;
            cLA = LA(1);
            if (cLA == '\t') {
                int length14 = this.text.length();
                mWS(false);
                this.text.setLength(length14);
            } else {
                int length15 = this.text.length();
                mWS(false);
                this.text.setLength(length15);
            }
        } else {
            if (cLA4 != ']') {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
            token = null;
        }
        int length16 = this.text.length();
        match(']');
        this.text.setLength(length16);
        String strProcessStringForASTConstructor = this.generator.processStringForASTConstructor(token2.getText());
        if (token != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(strProcessStringForASTConstructor);
            stringBuffer.append(",");
            stringBuffer.append(token.getText());
            strProcessStringForASTConstructor = stringBuffer.toString();
        }
        this.text.setLength(length);
        this.text.append(this.generator.getASTCreateString(null, strProcessStringForASTConstructor));
        if (z) {
            tokenMakeToken = makeToken(10);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        }
        this._returnToken = tokenMakeToken;
    }

    protected final void mAST_CTOR_ELEMENT(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        if (LA(1) == '\"' && LA(2) >= 3 && LA(2) <= 255 && LA(3) >= 3 && LA(3) <= 255) {
            mSTRING(false);
        } else if (_tokenSet_19.member(LA(1)) && LA(2) >= 3 && LA(2) <= 255) {
            mTREE_ELEMENT(false);
        } else {
            if (LA(1) < '0' || LA(1) > '9') {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
            mINT(false);
        }
        if (z) {
            tokenMakeToken = makeToken(11);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b2 */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb */
    /* JADX WARN: Code duplicated, block: B:57:0x011e */
    /* JADX WARN: Code duplicated, block: B:60:0x0146 */
    /* JADX WARN: Code duplicated, block: B:63:0x014f */
    protected final void mAST_ITEM(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        String text;
        String strMapTreeId;
        Token tokenMakeToken;
        int length = this.text.length();
        if (LA(1) == '#' && LA(2) == '(') {
            int length2 = this.text.length();
            match('#');
            this.text.setLength(length2);
            mTREE(true);
        } else if (LA(1) == '#' && _tokenSet_3.member(LA(2))) {
            int length3 = this.text.length();
            match('#');
            this.text.setLength(length3);
            char cLA = LA(1);
            if (cLA != '\t' && cLA != '\n' && cLA != '\r' && cLA != ' ') {
                if (cLA != ':' && cLA != '_') {
                    switch (cLA) {
                        default:
                            switch (cLA) {
                                case 'a':
                                case 'b':
                                case 'c':
                                case 'd':
                                case 'e':
                                case 'f':
                                case 'g':
                                case 'h':
                                case 'i':
                                case 'j':
                                case 'k':
                                case 'l':
                                case 'm':
                                case 'n':
                                case 'o':
                                case 'p':
                                case 'q':
                                case 'r':
                                case 's':
                                case 't':
                                case 'u':
                                case 'v':
                                case 'w':
                                case 'x':
                                case 'y':
                                case 'z':
                                    break;
                                default:
                                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                            }
                        case 'A':
                        case 'B':
                        case 'C':
                        case 'D':
                        case 'E':
                        case 'F':
                        case 'G':
                        case 'H':
                        case 'I':
                        case 'J':
                        case 'K':
                        case 'L':
                        case 'M':
                        case 'N':
                        case 'O':
                        case 'P':
                        case 'Q':
                        case 'R':
                        case 'S':
                        case 'T':
                        case 'U':
                        case 'V':
                        case 'W':
                        case 'X':
                        case 'Y':
                        case 'Z':
                            mID(true);
                            Token token = this._returnToken;
                            text = token.getText();
                            strMapTreeId = this.generator.mapTreeId(token.getText(), this.transInfo);
                            if (strMapTreeId == null && !text.equals(strMapTreeId)) {
                                this.text.setLength(length);
                                this.text.append(strMapTreeId);
                            } else if (text.equals("if") || text.equals("define") || text.equals("ifdef") || text.equals("ifndef") || text.equals("else") || text.equals("elif") || text.equals("endif") || text.equals("warning") || text.equals("error") || text.equals("ident") || text.equals("pragma") || text.equals("include")) {
                                this.text.setLength(length);
                                ANTLRStringBuffer aNTLRStringBuffer = this.text;
                                StringBuffer stringBuffer = new StringBuffer();
                                stringBuffer.append("#");
                                stringBuffer.append(text);
                                aNTLRStringBuffer.append(stringBuffer.toString());
                            }
                            if (_tokenSet_4.member(LA(1))) {
                                mWS(false);
                            }
                            if (LA(1) == '=') {
                                mVAR_ASSIGN(false);
                            }
                            break;
                    }
                }
            } else {
                mWS(false);
            }
            mID(true);
            Token token2 = this._returnToken;
            text = token2.getText();
            strMapTreeId = this.generator.mapTreeId(token2.getText(), this.transInfo);
            if (strMapTreeId == null) {
                if (text.equals("if")) {
                    this.text.setLength(length);
                    ANTLRStringBuffer aNTLRStringBuffer2 = this.text;
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("#");
                    stringBuffer2.append(text);
                    aNTLRStringBuffer2.append(stringBuffer2.toString());
                } else {
                    this.text.setLength(length);
                    ANTLRStringBuffer aNTLRStringBuffer3 = this.text;
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append("#");
                    stringBuffer3.append(text);
                    aNTLRStringBuffer3.append(stringBuffer3.toString());
                }
            } else if (text.equals("if")) {
                this.text.setLength(length);
                ANTLRStringBuffer aNTLRStringBuffer4 = this.text;
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("#");
                stringBuffer4.append(text);
                aNTLRStringBuffer4.append(stringBuffer4.toString());
            } else {
                this.text.setLength(length);
                ANTLRStringBuffer aNTLRStringBuffer5 = this.text;
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append("#");
                stringBuffer5.append(text);
                aNTLRStringBuffer5.append(stringBuffer5.toString());
            }
            if (_tokenSet_4.member(LA(1))) {
                mWS(false);
            }
            if (LA(1) == '=') {
                mVAR_ASSIGN(false);
            }
        } else if (LA(1) == '#' && LA(2) == '[') {
            int length4 = this.text.length();
            match('#');
            this.text.setLength(length4);
            mAST_CONSTRUCTOR(true);
        } else {
            if (LA(1) != '#' || LA(2) != '#') {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
            match("##");
            if (this.currentRule != null) {
                StringBuffer stringBuffer6 = new StringBuffer();
                stringBuffer6.append(this.currentRule.getRuleName());
                stringBuffer6.append("_AST");
                String string = stringBuffer6.toString();
                this.text.setLength(length);
                this.text.append(string);
                ActionTransInfo actionTransInfo = this.transInfo;
                if (actionTransInfo != null) {
                    actionTransInfo.refRuleRoot = string;
                }
            } else {
                reportWarning("\"##\" not valid in this context");
                this.text.setLength(length);
                this.text.append("##");
            }
            if (_tokenSet_4.member(LA(1))) {
                mWS(false);
            }
            if (LA(1) == '=') {
                mVAR_ASSIGN(false);
            }
        }
        if (z) {
            tokenMakeToken = makeToken(6);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    protected final void mCHAR(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        match('\'');
        if (LA(1) == '\\') {
            mESC(false);
        } else {
            if (!_tokenSet_8.member(LA(1))) {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
            matchNot('\'');
        }
        match('\'');
        if (z) {
            tokenMakeToken = makeToken(22);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    protected final void mCOMMENT(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        if (LA(1) == '/' && LA(2) == '/') {
            mSL_COMMENT(false);
        } else {
            if (LA(1) != '/' || LA(2) != '*') {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
            mML_COMMENT(false);
        }
        if (z) {
            tokenMakeToken = makeToken(19);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    protected final void mDIGIT(boolean z) throws MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        matchRange('0', '9');
        if (z) {
            tokenMakeToken = makeToken(25);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    protected final void mESC(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        match('\\');
        char cLA = LA(1);
        if (cLA == '\"') {
            match('\"');
        } else if (cLA == '\'') {
            match('\'');
        } else if (cLA == '\\') {
            match('\\');
        } else if (cLA == 'b') {
            match('b');
        } else if (cLA == 'f') {
            match('f');
        } else if (cLA == 'n') {
            match('n');
        } else if (cLA == 'r') {
            match('r');
        } else if (cLA == 't') {
            match('t');
        } else if (cLA != 'v') {
            switch (cLA) {
                case '0':
                case '1':
                case '2':
                case '3':
                    matchRange('0', '3');
                    if (LA(1) >= '0' && LA(1) <= '9' && LA(2) >= 3 && LA(2) <= 255) {
                        mDIGIT(false);
                        if (LA(1) >= '0' && LA(1) <= '9' && LA(2) >= 3 && LA(2) <= 255) {
                            mDIGIT(false);
                        } else if (LA(1) < 3 || LA(1) > 255) {
                            throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                        }
                    } else if (LA(1) < 3 || LA(1) > 255) {
                        throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                    }
                    break;
                case '4':
                case '5':
                case '6':
                case '7':
                    matchRange('4', '7');
                    if (LA(1) >= '0' && LA(1) <= '9' && LA(2) >= 3 && LA(2) <= 255) {
                        mDIGIT(false);
                    } else if (LA(1) < 3 || LA(1) > 255) {
                        throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                    }
                    break;
                default:
                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
        } else {
            match('v');
        }
        if (z) {
            tokenMakeToken = makeToken(24);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    protected final void mID(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        char cLA = LA(1);
        if (cLA == ':') {
            match("::");
        } else if (cLA != '_') {
            switch (cLA) {
                case 'A':
                case 'B':
                case 'C':
                case 'D':
                case 'E':
                case 'F':
                case 'G':
                case 'H':
                case 'I':
                case 'J':
                case 'K':
                case 'L':
                case 'M':
                case 'N':
                case 'O':
                case 'P':
                case 'Q':
                case 'R':
                case 'S':
                case 'T':
                case 'U':
                case 'V':
                case 'W':
                case 'X':
                case 'Y':
                case 'Z':
                    matchRange('A', 'Z');
                    break;
                default:
                    switch (cLA) {
                        case 'a':
                        case 'b':
                        case 'c':
                        case 'd':
                        case 'e':
                        case 'f':
                        case 'g':
                        case 'h':
                        case 'i':
                        case 'j':
                        case 'k':
                        case 'l':
                        case 'm':
                        case 'n':
                        case 'o':
                        case 'p':
                        case 'q':
                        case 'r':
                        case 's':
                        case 't':
                        case 'u':
                        case 'v':
                        case 'w':
                        case 'x':
                        case 'y':
                        case 'z':
                            matchRange('a', 'z');
                            break;
                        default:
                            throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                    }
                    break;
            }
        } else {
            match('_');
        }
        while (_tokenSet_9.member(LA(1))) {
            char cLA2 = LA(1);
            if (cLA2 != '_') {
                switch (cLA2) {
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                        matchRange('0', '9');
                        break;
                    case ':':
                        match("::");
                        break;
                    default:
                        switch (cLA2) {
                            case 'A':
                            case 'B':
                            case 'C':
                            case 'D':
                            case 'E':
                            case 'F':
                            case 'G':
                            case 'H':
                            case 'I':
                            case 'J':
                            case 'K':
                            case 'L':
                            case 'M':
                            case 'N':
                            case 'O':
                            case 'P':
                            case 'Q':
                            case 'R':
                            case 'S':
                            case 'T':
                            case 'U':
                            case 'V':
                            case 'W':
                            case 'X':
                            case 'Y':
                            case 'Z':
                                matchRange('A', 'Z');
                                break;
                            default:
                                switch (cLA2) {
                                    case 'a':
                                    case 'b':
                                    case 'c':
                                    case 'd':
                                    case 'e':
                                    case 'f':
                                    case 'g':
                                    case 'h':
                                    case 'i':
                                    case 'j':
                                    case 'k':
                                    case 'l':
                                    case 'm':
                                    case 'n':
                                    case 'o':
                                    case 'p':
                                    case 'q':
                                    case 'r':
                                    case 's':
                                    case 't':
                                    case 'u':
                                    case 'v':
                                    case 'w':
                                    case 'x':
                                    case 'y':
                                    case 'z':
                                        matchRange('a', 'z');
                                        break;
                                    default:
                                        throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                                }
                                break;
                        }
                        break;
                }
            } else {
                match('_');
            }
        }
        if (z) {
            tokenMakeToken = makeToken(17);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0203 */
    /* JADX WARN: Code duplicated, block: B:103:0x0212 */
    /* JADX WARN: Code duplicated, block: B:105:0x021a */
    /* JADX WARN: Code duplicated, block: B:116:0x026a */
    /* JADX WARN: Code duplicated, block: B:118:0x0276 */
    /* JADX WARN: Code duplicated, block: B:138:0x02ba */
    /* JADX WARN: Code duplicated, block: B:141:0x02c5 */
    /* JADX WARN: Code duplicated, block: B:143:0x02ce */
    /* JADX WARN: Code duplicated, block: B:161:0x030b */
    /* JADX WARN: Code duplicated, block: B:172:0x034c */
    /* JADX WARN: Code duplicated, block: B:60:0x013f */
    /* JADX WARN: Code duplicated, block: B:79:0x017f */
    /* JADX WARN: Code duplicated, block: B:97:0x01f9 */
    /* JADX WARN: Code duplicated, block: B:99:0x0201 */
    protected final boolean mID_ELEMENT(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        char cLA;
        char cLA2;
        char cLA3;
        char cLA4;
        Token tokenMakeToken;
        ActionTransInfo actionTransInfo;
        int length = this.text.length();
        boolean z2 = true;
        mID(true);
        Token token = this._returnToken;
        if (_tokenSet_4.member(LA(1)) && _tokenSet_13.member(LA(2))) {
            int length2 = this.text.length();
            mWS(false);
            this.text.setLength(length2);
        } else if (!_tokenSet_13.member(LA(1))) {
            throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
        }
        char cLA5 = LA(1);
        if (cLA5 == '(') {
            cLA = LA(1);
            if (cLA != '(') {
                if (cLA == '<') {
                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                }
                match('<');
                while (_tokenSet_14.member(LA(1))) {
                    matchNot('>');
                }
                match('>');
            }
            match('(');
            if (!_tokenSet_4.member(LA(1)) && _tokenSet_15.member(LA(2)) && LA(3) >= 3 && LA(3) <= 255) {
                int length3 = this.text.length();
                mWS(false);
                this.text.setLength(length3);
            } else if (_tokenSet_15.member(LA(1)) || LA(2) < 3 || LA(2) > 255) {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
            cLA2 = LA(1);
            if (cLA2 != '\t' && cLA2 != '\n' && cLA2 != '\r' && cLA2 != ' ') {
                if (cLA2 == '_' && cLA2 != '\"' && cLA2 != '#') {
                    switch (cLA2) {
                        case '\'':
                        case '(':
                            mARG(false);
                            while (LA(1) == ',') {
                                match(',');
                                cLA4 = LA(1);
                                if (cLA4 != '\t') {
                                    int length4 = this.text.length();
                                    mWS(false);
                                    this.text.setLength(length4);
                                } else {
                                    int length5 = this.text.length();
                                    mWS(false);
                                    this.text.setLength(length5);
                                }
                                mARG(false);
                            }
                            break;
                        case ')':
                            break;
                        default:
                            switch (cLA2) {
                                default:
                                    switch (cLA2) {
                                        default:
                                            switch (cLA2) {
                                                case 'a':
                                                case 'b':
                                                case 'c':
                                                case 'd':
                                                case 'e':
                                                case 'f':
                                                case 'g':
                                                case 'h':
                                                case 'i':
                                                case 'j':
                                                case 'k':
                                                case 'l':
                                                case 'm':
                                                case 'n':
                                                case 'o':
                                                case 'p':
                                                case 'q':
                                                case 'r':
                                                case 's':
                                                case 't':
                                                case 'u':
                                                case 'v':
                                                case 'w':
                                                case 'x':
                                                case 'y':
                                                case 'z':
                                                    break;
                                                default:
                                                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                                            }
                                        case 'A':
                                        case 'B':
                                        case 'C':
                                        case 'D':
                                        case 'E':
                                        case 'F':
                                        case 'G':
                                        case 'H':
                                        case 'I':
                                        case 'J':
                                        case 'K':
                                        case 'L':
                                        case 'M':
                                        case 'N':
                                        case 'O':
                                        case 'P':
                                        case 'Q':
                                        case 'R':
                                        case 'S':
                                        case 'T':
                                        case 'U':
                                        case 'V':
                                        case 'W':
                                        case 'X':
                                        case 'Y':
                                        case 'Z':
                                        case '[':
                                            mARG(false);
                                            while (LA(1) == ',') {
                                                match(',');
                                                cLA4 = LA(1);
                                                if (cLA4 != '\t') {
                                                    int length6 = this.text.length();
                                                    mWS(false);
                                                    this.text.setLength(length6);
                                                } else {
                                                    int length7 = this.text.length();
                                                    mWS(false);
                                                    this.text.setLength(length7);
                                                }
                                                mARG(false);
                                            }
                                            break;
                                    }
                                case '0':
                                case '1':
                                case '2':
                                case '3':
                                case '4':
                                case '5':
                                case '6':
                                case '7':
                                case '8':
                                case '9':
                                case ':':
                                    mARG(false);
                                    while (LA(1) == ',') {
                                        match(',');
                                        cLA4 = LA(1);
                                        if (cLA4 != '\t') {
                                            int length8 = this.text.length();
                                            mWS(false);
                                            this.text.setLength(length8);
                                        } else {
                                            int length9 = this.text.length();
                                            mWS(false);
                                            this.text.setLength(length9);
                                        }
                                        mARG(false);
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    mARG(false);
                    while (LA(1) == ',') {
                        match(',');
                        cLA4 = LA(1);
                        if (cLA4 != '\t' || cLA4 == '\n' || cLA4 == '\r' || cLA4 == ' ') {
                            int length10 = this.text.length();
                            mWS(false);
                            this.text.setLength(length10);
                        } else if (cLA4 != '_' && cLA4 != '\"') {
                            if (cLA4 != '#') {
                                if (cLA4 != '\'' && cLA4 != '(') {
                                    switch (cLA4) {
                                        case '0':
                                        case '1':
                                        case '2':
                                        case '3':
                                        case '4':
                                        case '5':
                                        case '6':
                                        case '7':
                                        case '8':
                                        case '9':
                                        case ':':
                                            continue;
                                        default:
                                            switch (cLA4) {
                                                case 'A':
                                                case 'B':
                                                case 'C':
                                                case 'D':
                                                case 'E':
                                                case 'F':
                                                case 'G':
                                                case 'H':
                                                case 'I':
                                                case 'J':
                                                case 'K':
                                                case 'L':
                                                case 'M':
                                                case 'N':
                                                case 'O':
                                                case 'P':
                                                case 'Q':
                                                case 'R':
                                                case 'S':
                                                case 'T':
                                                case 'U':
                                                case 'V':
                                                case 'W':
                                                case 'X':
                                                case 'Y':
                                                case 'Z':
                                                case '[':
                                                    continue;
                                                default:
                                                    switch (cLA4) {
                                                        case 'a':
                                                        case 'b':
                                                        case 'c':
                                                        case 'd':
                                                        case 'e':
                                                        case 'f':
                                                        case 'g':
                                                        case 'h':
                                                        case 'i':
                                                        case 'j':
                                                        case 'k':
                                                        case 'l':
                                                        case 'm':
                                                        case 'n':
                                                        case 'o':
                                                        case 'p':
                                                        case 'q':
                                                        case 'r':
                                                        case 's':
                                                        case 't':
                                                        case 'u':
                                                        case 'v':
                                                        case 'w':
                                                        case 'x':
                                                        case 'y':
                                                        case 'z':
                                                            break;
                                                        default:
                                                            throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                }
                            }
                        }
                        mARG(false);
                    }
                }
            }
            cLA3 = LA(1);
            if (cLA3 != '\t' || cLA3 == '\n' || cLA3 == '\r' || cLA3 == ' ') {
                int length11 = this.text.length();
                mWS(false);
                this.text.setLength(length11);
            } else if (cLA3 != ')') {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
            match(')');
            z2 = false;
        } else {
            if (cLA5 == '.') {
                match('.');
                mID_ELEMENT(false);
            } else if (cLA5 == ':') {
                match("::");
                mID_ELEMENT(false);
            } else if (cLA5 == '<') {
                cLA = LA(1);
                if (cLA != '(') {
                    if (cLA == '<') {
                        throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                    }
                    match('<');
                    while (_tokenSet_14.member(LA(1))) {
                        matchNot('>');
                    }
                    match('>');
                }
                match('(');
                if (!_tokenSet_4.member(LA(1))) {
                    if (_tokenSet_15.member(LA(1))) {
                    }
                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                }
                if (_tokenSet_15.member(LA(1))) {
                }
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                cLA2 = LA(1);
                if (cLA2 != '\t') {
                    if (cLA2 == '_') {
                        mARG(false);
                        while (LA(1) == ',') {
                            match(',');
                            cLA4 = LA(1);
                            if (cLA4 != '\t') {
                                int length12 = this.text.length();
                                mWS(false);
                                this.text.setLength(length12);
                            } else {
                                int length13 = this.text.length();
                                mWS(false);
                                this.text.setLength(length13);
                            }
                            mARG(false);
                        }
                    } else {
                        mARG(false);
                        while (LA(1) == ',') {
                            match(',');
                            cLA4 = LA(1);
                            if (cLA4 != '\t') {
                                int length14 = this.text.length();
                                mWS(false);
                                this.text.setLength(length14);
                            } else {
                                int length15 = this.text.length();
                                mWS(false);
                                this.text.setLength(length15);
                            }
                            mARG(false);
                        }
                    }
                }
                cLA3 = LA(1);
                if (cLA3 != '\t') {
                    int length16 = this.text.length();
                    mWS(false);
                    this.text.setLength(length16);
                } else {
                    int length17 = this.text.length();
                    mWS(false);
                    this.text.setLength(length17);
                }
                match(')');
            } else if (cLA5 == '[') {
                int i = 0;
                while (LA(1) == '[') {
                    match('[');
                    char cLA6 = LA(1);
                    if (cLA6 != '\t' && cLA6 != '\n' && cLA6 != '\r' && cLA6 != ' ') {
                        if (cLA6 != '_' && cLA6 != '\"' && cLA6 != '#' && cLA6 != '\'' && cLA6 != '(') {
                            switch (cLA6) {
                                case '0':
                                case '1':
                                case '2':
                                case '3':
                                case '4':
                                case '5':
                                case '6':
                                case '7':
                                case '8':
                                case '9':
                                case ':':
                                    break;
                                default:
                                    switch (cLA6) {
                                        case 'A':
                                        case 'B':
                                        case 'C':
                                        case 'D':
                                        case 'E':
                                        case 'F':
                                        case 'G':
                                        case 'H':
                                        case 'I':
                                        case 'J':
                                        case 'K':
                                        case 'L':
                                        case 'M':
                                        case 'N':
                                        case 'O':
                                        case 'P':
                                        case 'Q':
                                        case 'R':
                                        case 'S':
                                        case 'T':
                                        case 'U':
                                        case 'V':
                                        case 'W':
                                        case 'X':
                                        case 'Y':
                                        case 'Z':
                                        case '[':
                                            break;
                                        default:
                                            switch (cLA6) {
                                                case 'a':
                                                case 'b':
                                                case 'c':
                                                case 'd':
                                                case 'e':
                                                case 'f':
                                                case 'g':
                                                case 'h':
                                                case 'i':
                                                case 'j':
                                                case 'k':
                                                case 'l':
                                                case 'm':
                                                case 'n':
                                                case 'o':
                                                case 'p':
                                                case 'q':
                                                case 'r':
                                                case 's':
                                                case 't':
                                                case 'u':
                                                case 'v':
                                                case 'w':
                                                case 'x':
                                                case 'y':
                                                case 'z':
                                                    break;
                                                default:
                                                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                                            }
                                            while (LA(1) == '[') {
                                                match('[');
                                                char cLA7 = LA(1);
                                                if (cLA7 != '\t') {
                                                    int length18 = this.text.length();
                                                    mWS(false);
                                                    this.text.setLength(length18);
                                                } else {
                                                    int length19 = this.text.length();
                                                    mWS(false);
                                                    this.text.setLength(length19);
                                                }
                                                break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                        }
                    } else {
                        int length110 = this.text.length();
                        mWS(false);
                        this.text.setLength(length110);
                    }
                    mARG(false);
                    char cLA8 = LA(1);
                    if (cLA8 == '\t' || cLA8 == '\n' || cLA8 == '\r' || cLA8 == ' ') {
                        int length20 = this.text.length();
                        mWS(false);
                        this.text.setLength(length20);
                    } else if (cLA8 != ']') {
                        throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                    }
                    match(']');
                    i++;
                }
                if (i < 1) {
                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                }
            } else if (LA(1) == '-' && LA(2) == '>' && _tokenSet_12.member(LA(3))) {
                match("->");
                mID_ELEMENT(false);
            } else {
                BitSet bitSet = _tokenSet_16;
                if (!bitSet.member(LA(1))) {
                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                }
                String strMapTreeId = this.generator.mapTreeId(token.getText(), this.transInfo);
                if (strMapTreeId != null) {
                    this.text.setLength(length);
                    this.text.append(strMapTreeId);
                }
                if (_tokenSet_17.member(LA(1)) && bitSet.member(LA(2)) && (actionTransInfo = this.transInfo) != null && actionTransInfo.refRuleRoot != null) {
                    char cLA9 = LA(1);
                    if (cLA9 == '\t' || cLA9 == '\n' || cLA9 == '\r' || cLA9 == ' ') {
                        mWS(false);
                    } else if (cLA9 != '=') {
                        throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                    }
                    mVAR_ASSIGN(false);
                } else if (!_tokenSet_18.member(LA(1))) {
                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                }
            }
            z2 = false;
        }
        if (z) {
            tokenMakeToken = makeToken(12);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
        return z2;
    }

    protected final void mINT(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        int i = 0;
        while (LA(1) >= '0' && LA(1) <= '9') {
            mDIGIT(false);
            i++;
        }
        if (i < 1) {
            throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
        }
        if (z) {
            tokenMakeToken = makeToken(26);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    protected final void mINT_OR_FLOAT(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        int i = 0;
        while (LA(1) >= '0' && LA(1) <= '9' && _tokenSet_25.member(LA(2))) {
            mDIGIT(false);
            i++;
        }
        if (i < 1) {
            throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
        }
        if (LA(1) == 'L' && _tokenSet_26.member(LA(2))) {
            match('L');
        } else if (LA(1) == 'l' && _tokenSet_26.member(LA(2))) {
            match('l');
        } else if (LA(1) == '.') {
            match('.');
            while (LA(1) >= '0' && LA(1) <= '9' && _tokenSet_26.member(LA(2))) {
                mDIGIT(false);
            }
        } else if (!_tokenSet_26.member(LA(1))) {
            throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
        }
        if (z) {
            tokenMakeToken = makeToken(27);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    protected final void mML_COMMENT(boolean z) throws MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        match("/*");
        while (true) {
            if (LA(1) == '*' && LA(2) == '/') {
                break;
            }
            if (LA(1) == '\r' && LA(2) == '\n' && LA(3) >= 3 && LA(3) <= 255) {
                match('\r');
                match('\n');
                newline();
            } else if (LA(1) == '\r' && LA(2) >= 3 && LA(2) <= 255 && LA(3) >= 3 && LA(3) <= 255) {
                match('\r');
                newline();
            } else if (LA(1) == '\n' && LA(2) >= 3 && LA(2) <= 255 && LA(3) >= 3 && LA(3) <= 255) {
                match('\n');
                newline();
            } else if (LA(1) < 3 || LA(1) > 255 || LA(2) < 3 || LA(2) > 255 || LA(3) < 3 || LA(3) > 255) {
                break;
            } else {
                matchNot(CharScanner.EOF_CHAR);
            }
        }
        match("*/");
        if (z) {
            tokenMakeToken = makeToken(21);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    protected final void mSL_COMMENT(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        match("//");
        while (LA(1) != '\n' && LA(1) != '\r' && LA(1) >= 3 && LA(1) <= 255 && LA(2) >= 3 && LA(2) <= 255) {
            matchNot(CharScanner.EOF_CHAR);
        }
        if (LA(1) == '\r' && LA(2) == '\n') {
            match("\r\n");
        } else if (LA(1) == '\n') {
            match('\n');
        } else {
            if (LA(1) != '\r') {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
            match('\r');
        }
        newline();
        if (z) {
            tokenMakeToken = makeToken(20);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    protected final void mSTRING(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        match('\"');
        while (true) {
            if (LA(1) != '\\') {
                if (!_tokenSet_7.member(LA(1))) {
                    break;
                } else {
                    matchNot('\"');
                }
            } else {
                mESC(false);
            }
        }
        match('\"');
        if (z) {
            tokenMakeToken = makeToken(23);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008a */
    /* JADX WARN: Code duplicated, block: B:32:0x0090 */
    /* JADX WARN: Code duplicated, block: B:33:0x0097 */
    /* JADX WARN: Code duplicated, block: B:35:0x00a3 */
    /* JADX WARN: Code duplicated, block: B:36:0x00a7 */
    protected final void mSTUFF(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        BitSet bitSet;
        int length = this.text.length();
        char cLA = LA(1);
        if (cLA == '\n') {
            match('\n');
            newline();
        } else if (cLA == '\"') {
            mSTRING(false);
        } else if (cLA == '\'') {
            mCHAR(false);
        } else if (LA(1) == '/' && (LA(2) == '*' || LA(2) == '/')) {
            mCOMMENT(false);
        } else if (LA(1) == '\r' && LA(2) == '\n') {
            match("\r\n");
            newline();
        } else if (LA(1) == '\\' && LA(2) == '#') {
            match('\\');
            match('#');
            this.text.setLength(length);
            this.text.append("#");
        } else if (LA(1) == '/') {
            BitSet bitSet2 = _tokenSet_1;
            if (bitSet2.member(LA(2))) {
                match('/');
                match(bitSet2);
            } else if (LA(1) == '\r') {
                match('\r');
                newline();
            } else {
                bitSet = _tokenSet_2;
                if (bitSet.member(LA(1))) {
                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                }
                match(bitSet);
            }
        } else if (LA(1) == '\r') {
            match('\r');
            newline();
        } else {
            bitSet = _tokenSet_2;
            if (bitSet.member(LA(1))) {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
            match(bitSet);
        }
        if (z) {
            tokenMakeToken = makeToken(5);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    protected final void mTEXT_ARG(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        char cLA = LA(1);
        if (cLA != '\t' && cLA != '\n' && cLA != '\r' && cLA != ' ') {
            if (cLA != '\"' && cLA != '$' && cLA != '\'' && cLA != '+' && cLA != '_') {
                switch (cLA) {
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                    case ':':
                        break;
                    default:
                        switch (cLA) {
                            case 'A':
                            case 'B':
                            case 'C':
                            case 'D':
                            case 'E':
                            case 'F':
                            case 'G':
                            case 'H':
                            case 'I':
                            case 'J':
                            case 'K':
                            case 'L':
                            case 'M':
                            case 'N':
                            case 'O':
                            case 'P':
                            case 'Q':
                            case 'R':
                            case 'S':
                            case 'T':
                            case 'U':
                            case 'V':
                            case 'W':
                            case 'X':
                            case 'Y':
                            case 'Z':
                                break;
                            default:
                                switch (cLA) {
                                    case 'a':
                                    case 'b':
                                    case 'c':
                                    case 'd':
                                    case 'e':
                                    case 'f':
                                    case 'g':
                                    case 'h':
                                    case 'i':
                                    case 'j':
                                    case 'k':
                                    case 'l':
                                    case 'm':
                                    case 'n':
                                    case 'o':
                                    case 'p':
                                    case 'q':
                                    case 'r':
                                    case 's':
                                    case 't':
                                    case 'u':
                                    case 'v':
                                    case 'w':
                                    case 'x':
                                    case 'y':
                                    case 'z':
                                        break;
                                    default:
                                        throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                                }
                                break;
                        }
                        break;
                }
            }
        } else {
            mWS(false);
        }
        int i = 0;
        while (_tokenSet_10.member(LA(1)) && LA(2) >= 3 && LA(2) <= 255) {
            mTEXT_ARG_ELEMENT(false);
            if (_tokenSet_4.member(LA(1)) && _tokenSet_11.member(LA(2))) {
                mWS(false);
            } else if (!_tokenSet_11.member(LA(1))) {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
            i++;
        }
        if (i < 1) {
            throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
        }
        if (z) {
            tokenMakeToken = makeToken(13);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043 */
    protected final void mTEXT_ARG_ELEMENT(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        char cLA = LA(1);
        if (cLA == '\"') {
            mSTRING(false);
        } else if (cLA == '$') {
            mTEXT_ITEM(false);
        } else if (cLA == '\'') {
            mCHAR(false);
        } else if (cLA == '+') {
            match('+');
        } else if (cLA != '_') {
            switch (cLA) {
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9':
                    mINT_OR_FLOAT(false);
                    break;
                default:
                    switch (cLA) {
                        default:
                            switch (cLA) {
                                case 'a':
                                case 'b':
                                case 'c':
                                case 'd':
                                case 'e':
                                case 'f':
                                case 'g':
                                case 'h':
                                case 'i':
                                case 'j':
                                case 'k':
                                case 'l':
                                case 'm':
                                case 'n':
                                case 'o':
                                case 'p':
                                case 'q':
                                case 'r':
                                case 's':
                                case 't':
                                case 'u':
                                case 'v':
                                case 'w':
                                case 'x':
                                case 'y':
                                case 'z':
                                    break;
                                default:
                                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                            }
                        case 'A':
                        case 'B':
                        case 'C':
                        case 'D':
                        case 'E':
                        case 'F':
                        case 'G':
                        case 'H':
                        case 'I':
                        case 'J':
                        case 'K':
                        case 'L':
                        case 'M':
                        case 'N':
                        case 'O':
                        case 'P':
                        case 'Q':
                        case 'R':
                        case 'S':
                        case 'T':
                        case 'U':
                        case 'V':
                        case 'W':
                        case 'X':
                        case 'Y':
                        case 'Z':
                            mTEXT_ARG_ID_ELEMENT(false);
                            break;
                    }
                case ':':
                    mTEXT_ARG_ID_ELEMENT(false);
                    break;
            }
        } else {
            mTEXT_ARG_ID_ELEMENT(false);
        }
        if (z) {
            tokenMakeToken = makeToken(14);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    protected final void mTEXT_ARG_ID_ELEMENT(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        mID(true);
        BitSet bitSet = _tokenSet_4;
        if (bitSet.member(LA(1)) && _tokenSet_22.member(LA(2))) {
            int length2 = this.text.length();
            mWS(false);
            this.text.setLength(length2);
        } else if (!_tokenSet_22.member(LA(1))) {
            throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
        }
        char cLA = LA(1);
        if (cLA == '(') {
            match('(');
            if (bitSet.member(LA(1)) && _tokenSet_23.member(LA(2)) && LA(3) >= 3 && LA(3) <= 255) {
                int length3 = this.text.length();
                mWS(false);
                this.text.setLength(length3);
            } else if (!_tokenSet_23.member(LA(1)) || LA(2) < 3 || LA(2) > 255) {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
            while (_tokenSet_24.member(LA(1)) && LA(2) >= 3 && LA(2) <= 255 && LA(3) >= 3 && LA(3) <= 255) {
                mTEXT_ARG(false);
                while (LA(1) == ',') {
                    match(',');
                    mTEXT_ARG(false);
                }
            }
            char cLA2 = LA(1);
            if (cLA2 == '\t' || cLA2 == '\n' || cLA2 == '\r' || cLA2 == ' ') {
                int length4 = this.text.length();
                mWS(false);
                this.text.setLength(length4);
            } else if (cLA2 != ')') {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
            match(')');
        } else if (cLA == '[') {
            int i = 0;
            while (LA(1) == '[') {
                match('[');
                if (_tokenSet_4.member(LA(1)) && _tokenSet_24.member(LA(2)) && LA(3) >= 3 && LA(3) <= 255) {
                    int length5 = this.text.length();
                    mWS(false);
                    this.text.setLength(length5);
                } else if (!_tokenSet_24.member(LA(1)) || LA(2) < 3 || LA(2) > 255 || LA(3) < 3 || LA(3) > 255) {
                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                }
                mTEXT_ARG(false);
                char cLA3 = LA(1);
                if (cLA3 == '\t' || cLA3 == '\n' || cLA3 == '\r' || cLA3 == ' ') {
                    int length6 = this.text.length();
                    mWS(false);
                    this.text.setLength(length6);
                } else if (cLA3 != ']') {
                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                }
                match(']');
                i++;
            }
            if (i < 1) {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
        } else if (cLA == '-') {
            match("->");
            mTEXT_ARG_ID_ELEMENT(false);
        } else if (cLA == '.') {
            match('.');
            mTEXT_ARG_ID_ELEMENT(false);
        } else if (LA(1) == ':' && LA(2) == ':' && _tokenSet_12.member(LA(3))) {
            match("::");
            mTEXT_ARG_ID_ELEMENT(false);
        } else if (!_tokenSet_11.member(LA(1))) {
            throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
        }
        if (z) {
            tokenMakeToken = makeToken(15);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    protected final void mTEXT_ITEM(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token token;
        Token tokenMakeToken;
        Token token2;
        int length = this.text.length();
        if (LA(1) == '$' && LA(2) == 'F' && LA(3) == 'O') {
            match("$FOLLOW");
            if (!_tokenSet_5.member(LA(1)) || !_tokenSet_6.member(LA(2)) || LA(3) < 3 || LA(3) > 255) {
                token2 = null;
            } else {
                char cLA = LA(1);
                if (cLA == '\t' || cLA == '\n' || cLA == '\r' || cLA == ' ') {
                    mWS(false);
                } else if (cLA != '(') {
                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                }
                match('(');
                mTEXT_ARG(true);
                token2 = this._returnToken;
                match(')');
            }
            String ruleName = this.currentRule.getRuleName();
            if (token2 != null) {
                ruleName = token2.getText();
            }
            String fOLLOWBitSet = this.generator.getFOLLOWBitSet(ruleName, 1);
            if (fOLLOWBitSet == null) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("$FOLLOW(");
                stringBuffer.append(ruleName);
                stringBuffer.append(")");
                stringBuffer.append(": unknown rule or bad lookahead computation");
                reportError(stringBuffer.toString());
            } else {
                this.text.setLength(length);
                this.text.append(fOLLOWBitSet);
            }
        } else if (LA(1) == '$' && LA(2) == 'F' && LA(3) == 'I') {
            match("$FIRST");
            if (!_tokenSet_5.member(LA(1)) || !_tokenSet_6.member(LA(2)) || LA(3) < 3 || LA(3) > 255) {
                token = null;
            } else {
                char cLA2 = LA(1);
                if (cLA2 == '\t' || cLA2 == '\n' || cLA2 == '\r' || cLA2 == ' ') {
                    mWS(false);
                } else if (cLA2 != '(') {
                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                }
                match('(');
                mTEXT_ARG(true);
                token = this._returnToken;
                match(')');
            }
            String ruleName2 = this.currentRule.getRuleName();
            if (token != null) {
                ruleName2 = token.getText();
            }
            String fIRSTBitSet = this.generator.getFIRSTBitSet(ruleName2, 1);
            if (fIRSTBitSet == null) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("$FIRST(");
                stringBuffer2.append(ruleName2);
                stringBuffer2.append(")");
                stringBuffer2.append(": unknown rule or bad lookahead computation");
                reportError(stringBuffer2.toString());
            } else {
                this.text.setLength(length);
                this.text.append(fIRSTBitSet);
            }
        } else if (LA(1) == '$' && LA(2) == 'a') {
            match("$append");
            char cLA3 = LA(1);
            if (cLA3 == '\t' || cLA3 == '\n' || cLA3 == '\r' || cLA3 == ' ') {
                mWS(false);
            } else if (cLA3 != '(') {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
            match('(');
            mTEXT_ARG(true);
            Token token3 = this._returnToken;
            match(')');
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("text += ");
            stringBuffer3.append(token3.getText());
            String string = stringBuffer3.toString();
            this.text.setLength(length);
            this.text.append(string);
        } else if (LA(1) == '$' && LA(2) == 's') {
            match("$set");
            if (LA(1) == 'T' && LA(2) == 'e') {
                match("Text");
                char cLA4 = LA(1);
                if (cLA4 == '\t' || cLA4 == '\n' || cLA4 == '\r' || cLA4 == ' ') {
                    mWS(false);
                } else if (cLA4 != '(') {
                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                }
                match('(');
                mTEXT_ARG(true);
                Token token4 = this._returnToken;
                match(')');
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("{ text.erase(_begin); text += ");
                stringBuffer4.append(token4.getText());
                stringBuffer4.append("; }");
                String string2 = stringBuffer4.toString();
                this.text.setLength(length);
                this.text.append(string2);
            } else if (LA(1) == 'T' && LA(2) == 'o') {
                match("Token");
                char cLA5 = LA(1);
                if (cLA5 == '\t' || cLA5 == '\n' || cLA5 == '\r' || cLA5 == ' ') {
                    mWS(false);
                } else if (cLA5 != '(') {
                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                }
                match('(');
                mTEXT_ARG(true);
                Token token5 = this._returnToken;
                match(')');
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append("_token = ");
                stringBuffer5.append(token5.getText());
                String string3 = stringBuffer5.toString();
                this.text.setLength(length);
                this.text.append(string3);
            } else {
                if (LA(1) != 'T' || LA(2) != 'y') {
                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                }
                match("Type");
                char cLA6 = LA(1);
                if (cLA6 == '\t' || cLA6 == '\n' || cLA6 == '\r' || cLA6 == ' ') {
                    mWS(false);
                } else if (cLA6 != '(') {
                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                }
                match('(');
                mTEXT_ARG(true);
                Token token6 = this._returnToken;
                match(')');
                StringBuffer stringBuffer6 = new StringBuffer();
                stringBuffer6.append("_ttype = ");
                stringBuffer6.append(token6.getText());
                String string4 = stringBuffer6.toString();
                this.text.setLength(length);
                this.text.append(string4);
            }
        } else {
            if (LA(1) != '$' || LA(2) != 'g') {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
            match("$getText");
            this.text.setLength(length);
            this.text.append("text.substr(_begin,text.length()-_begin)");
        }
        if (z) {
            tokenMakeToken = makeToken(7);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00cb */
    /* JADX WARN: Code duplicated, block: B:46:0x0110 */
    protected final void mTREE(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        Vector vector = new Vector(10);
        int length2 = this.text.length();
        char c9 = '(';
        match('(');
        this.text.setLength(length2);
        char cLA = LA(1);
        if (cLA != '\t' && cLA != '\n' && cLA != '\r' && cLA != ' ') {
            if (cLA != '(' && cLA != ':' && cLA != '_' && cLA != '\"' && cLA != '#') {
                switch (cLA) {
                    case 'A':
                    case 'B':
                    case 'C':
                    case 'D':
                    case 'E':
                    case 'F':
                    case 'G':
                    case 'H':
                    case 'I':
                    case 'J':
                    case 'K':
                    case 'L':
                    case 'M':
                    case 'N':
                    case 'O':
                    case 'P':
                    case 'Q':
                    case 'R':
                    case 'S':
                    case 'T':
                    case 'U':
                    case 'V':
                    case 'W':
                    case 'X':
                    case 'Y':
                    case 'Z':
                    case '[':
                        break;
                    default:
                        switch (cLA) {
                            case 'a':
                            case 'b':
                            case 'c':
                            case 'd':
                            case 'e':
                            case 'f':
                            case 'g':
                            case 'h':
                            case 'i':
                            case 'j':
                            case 'k':
                            case 'l':
                            case 'm':
                            case 'n':
                            case 'o':
                            case 'p':
                            case 'q':
                            case 'r':
                            case 's':
                            case 't':
                            case 'u':
                            case 'v':
                            case 'w':
                            case 'x':
                            case 'y':
                            case 'z':
                                break;
                            default:
                                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                        }
                        break;
                }
            }
        } else {
            int length3 = this.text.length();
            mWS(false);
            this.text.setLength(length3);
        }
        int length4 = this.text.length();
        mTREE_ELEMENT(true);
        this.text.setLength(length4);
        vector.appendElement(this.generator.processStringForASTConstructor(this._returnToken.getText()));
        char cLA2 = LA(1);
        if (cLA2 == '\t' || cLA2 == '\n' || cLA2 == '\r' || cLA2 == ' ') {
            int length5 = this.text.length();
            mWS(false);
            this.text.setLength(length5);
        } else if (cLA2 != ')' && cLA2 != ',') {
            throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
        }
        while (LA(1) == ',') {
            int length6 = this.text.length();
            match(',');
            this.text.setLength(length6);
            char cLA3 = LA(1);
            if (cLA3 == '\t' || cLA3 == '\n' || cLA3 == '\r' || cLA3 == ' ') {
                int length7 = this.text.length();
                mWS(false);
                this.text.setLength(length7);
            } else if (cLA3 != c9 && cLA3 != ':' && cLA3 != '_' && cLA3 != '\"') {
                if (cLA3 != '#') {
                    switch (cLA3) {
                        case 'A':
                        case 'B':
                        case 'C':
                        case 'D':
                        case 'E':
                        case 'F':
                        case 'G':
                        case 'H':
                        case 'I':
                        case 'J':
                        case 'K':
                        case 'L':
                        case 'M':
                        case 'N':
                        case 'O':
                        case 'P':
                        case 'Q':
                        case 'R':
                        case 'S':
                        case 'T':
                        case 'U':
                        case 'V':
                        case 'W':
                        case 'X':
                        case 'Y':
                        case 'Z':
                        case '[':
                            break;
                        default:
                            switch (cLA3) {
                                case 'a':
                                case 'b':
                                case 'c':
                                case 'd':
                                case 'e':
                                case 'f':
                                case 'g':
                                case 'h':
                                case 'i':
                                case 'j':
                                case 'k':
                                case 'l':
                                case 'm':
                                case 'n':
                                case 'o':
                                case 'p':
                                case 'q':
                                case 'r':
                                case 's':
                                case 't':
                                case 'u':
                                case 'v':
                                case 'w':
                                case 'x':
                                case 'y':
                                case 'z':
                                    break;
                                default:
                                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                            }
                            while (LA(1) == ',') {
                                int length8 = this.text.length();
                                match(',');
                                this.text.setLength(length8);
                                char cLA4 = LA(1);
                                if (cLA4 == '\t') {
                                    int length9 = this.text.length();
                                    mWS(false);
                                    this.text.setLength(length9);
                                } else {
                                    int length10 = this.text.length();
                                    mWS(false);
                                    this.text.setLength(length10);
                                }
                                break;
                            }
                            break;
                    }
                }
            }
            int length11 = this.text.length();
            mTREE_ELEMENT(true);
            this.text.setLength(length11);
            vector.appendElement(this.generator.processStringForASTConstructor(this._returnToken.getText()));
            char cLA5 = LA(1);
            if (cLA5 == '\t' || cLA5 == '\n' || cLA5 == '\r' || cLA5 == ' ') {
                int length12 = this.text.length();
                mWS(false);
                this.text.setLength(length12);
            } else if (cLA5 == ')') {
                continue;
            } else if (cLA5 != ',') {
                throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
            }
            c9 = '(';
        }
        this.text.setLength(length);
        this.text.append(this.generator.getASTCreateString(vector));
        int length13 = this.text.length();
        match(')');
        this.text.setLength(length13);
        if (z) {
            tokenMakeToken = makeToken(8);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x0109 */
    protected final void mTREE_ELEMENT(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        String strMapTreeId;
        int length = this.text.length();
        char cLA = LA(1);
        Token tokenMakeToken = null;
        if (cLA == '\"') {
            mSTRING(false);
        } else if (cLA == '(') {
            mTREE(false);
        } else if (cLA != ':' && cLA != '_') {
            switch (cLA) {
                case 'A':
                case 'B':
                case 'C':
                case 'D':
                case 'E':
                case 'F':
                case 'G':
                case 'H':
                case 'I':
                case 'J':
                case 'K':
                case 'L':
                case 'M':
                case 'N':
                case 'O':
                case 'P':
                case 'Q':
                case 'R':
                case 'S':
                case 'T':
                case 'U':
                case 'V':
                case 'W':
                case 'X':
                case 'Y':
                case 'Z':
                    mID_ELEMENT(false);
                    break;
                case '[':
                    mAST_CONSTRUCTOR(false);
                    break;
                default:
                    switch (cLA) {
                        case 'a':
                        case 'b':
                        case 'c':
                        case 'd':
                        case 'e':
                        case 'f':
                        case 'g':
                        case 'h':
                        case 'i':
                        case 'j':
                        case 'k':
                        case 'l':
                        case 'm':
                        case 'n':
                        case 'o':
                        case 'p':
                        case 'q':
                        case 'r':
                        case 's':
                        case 't':
                        case 'u':
                        case 'v':
                        case 'w':
                        case 'x':
                        case 'y':
                        case 'z':
                            mID_ELEMENT(false);
                            break;
                        default:
                            if (LA(1) == '#' && LA(2) == '(') {
                                int length2 = this.text.length();
                                match('#');
                                this.text.setLength(length2);
                                mTREE(false);
                            } else if (LA(1) == '#' && LA(2) == '[') {
                                int length3 = this.text.length();
                                match('#');
                                this.text.setLength(length3);
                                mAST_CONSTRUCTOR(false);
                            } else if (LA(1) == '#' && _tokenSet_12.member(LA(2))) {
                                int length4 = this.text.length();
                                match('#');
                                this.text.setLength(length4);
                                boolean zMID_ELEMENT = mID_ELEMENT(true);
                                Token token = this._returnToken;
                                if (!zMID_ELEMENT && (strMapTreeId = this.generator.mapTreeId(token.getText(), null)) != null) {
                                    this.text.setLength(length);
                                    this.text.append(strMapTreeId);
                                }
                            } else {
                                if (LA(1) != '#' || LA(2) != '#') {
                                    throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                                }
                                match("##");
                                if (this.currentRule == null) {
                                    reportError("\"##\" not valid in this context");
                                    this.text.setLength(length);
                                    this.text.append("##");
                                } else {
                                    StringBuffer stringBuffer = new StringBuffer();
                                    stringBuffer.append(this.currentRule.getRuleName());
                                    stringBuffer.append("_AST");
                                    String string = stringBuffer.toString();
                                    this.text.setLength(length);
                                    this.text.append(string);
                                }
                            }
                            break;
                    }
                    break;
            }
        } else {
            mID_ELEMENT(false);
        }
        if (z) {
            tokenMakeToken = makeToken(9);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        }
        this._returnToken = tokenMakeToken;
    }

    protected final void mVAR_ASSIGN(boolean z) throws MismatchedCharException {
        Token tokenMakeToken;
        ActionTransInfo actionTransInfo;
        int length = this.text.length();
        match('=');
        if (LA(1) != '=' && (actionTransInfo = this.transInfo) != null && actionTransInfo.refRuleRoot != null) {
            actionTransInfo.assignToRoot = true;
        }
        if (z) {
            tokenMakeToken = makeToken(18);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    protected final void mWS(boolean z) throws NoViableAltForCharException, MismatchedCharException {
        Token tokenMakeToken;
        int length = this.text.length();
        int i = 0;
        while (true) {
            if (LA(1) != '\r' || LA(2) != '\n') {
                if (LA(1) != ' ') {
                    if (LA(1) != '\t') {
                        if (LA(1) != '\r') {
                            if (LA(1) != '\n') {
                                break;
                            }
                            match('\n');
                            newline();
                        } else {
                            match('\r');
                            newline();
                        }
                    } else {
                        match('\t');
                    }
                } else {
                    match(' ');
                }
            } else {
                match('\r');
                match('\n');
                newline();
            }
            i++;
        }
        if (i < 1) {
            throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
        }
        if (z) {
            tokenMakeToken = makeToken(28);
            tokenMakeToken.setText(new String(this.text.getBuffer(), length, this.text.length() - length));
        } else {
            tokenMakeToken = null;
        }
        this._returnToken = tokenMakeToken;
    }

    @Override // antlr.CharScanner
    public void reportError(String str) {
        this.antlrTool.error(str, getFilename(), getLine(), getColumn());
    }

    public void setTool(Tool tool) {
        this.antlrTool = tool;
    }

    @Override // antlr.TokenStream
    public Token nextToken() throws TokenStreamException {
        Token token;
        do {
            resetText();
            try {
                try {
                    if (LA(1) >= 3 && LA(1) <= 255) {
                        mACTION(true);
                    } else if (LA(1) == 65535) {
                        uponEOF();
                        this._returnToken = makeToken(1);
                    } else {
                        throw new NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());
                    }
                    token = this._returnToken;
                } catch (RecognitionException e) {
                    throw new TokenStreamRecognitionException(e);
                }
            } catch (CharStreamException e2) {
                if (e2 instanceof CharStreamIOException) {
                    throw new TokenStreamIOException(((CharStreamIOException) e2).f204io);
                }
                throw new TokenStreamException(e2.getMessage());
            }
        } while (token == null);
        this._returnToken.setType(token.getType());
        return this._returnToken;
    }

    @Override // antlr.CharScanner
    public void reportWarning(String str) {
        if (getFilename() == null) {
            this.antlrTool.warning(str);
        } else {
            this.antlrTool.warning(str, getFilename(), getLine(), getColumn());
        }
    }

    public void setLineOffset(int i) {
        setLine(i);
    }

    public ActionLexer(InputStream inputStream) {
        this(new ByteBuffer(inputStream));
    }

    public ActionLexer(Reader reader) {
        this(new CharBuffer(reader));
    }

    public ActionLexer(InputBuffer inputBuffer) {
        this(new LexerSharedInputState(inputBuffer));
    }

    public ActionLexer(LexerSharedInputState lexerSharedInputState) {
        super(lexerSharedInputState);
        this.lineOffset = 0;
        this.caseSensitiveLiterals = true;
        setCaseSensitive(true);
        this.literals = new Hashtable();
    }
}
