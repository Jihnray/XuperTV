package antlr;

import antlr.collections.impl.BitSet;
import antlr.collections.impl.Vector;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Lookahead implements Cloneable {
    String cycle;
    BitSet epsilonDepth;
    BitSet fset;
    boolean hasEpsilon;

    public Lookahead() {
        this.hasEpsilon = false;
        this.fset = new BitSet();
    }

    public void resetEpsilon() {
        this.hasEpsilon = false;
    }

    public void setEpsilon() {
        this.hasEpsilon = true;
    }

    public String toString() {
        String string;
        String string2 = this.fset.toString(",");
        String string3 = "";
        String str = containsEpsilon() ? "+<epsilon>" : "";
        if (this.cycle != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("; FOLLOW(");
            stringBuffer.append(this.cycle);
            stringBuffer.append(")");
            string = stringBuffer.toString();
        } else {
            string = "";
        }
        if (this.epsilonDepth != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("; depths=");
            stringBuffer2.append(this.epsilonDepth.toString(","));
            string3 = stringBuffer2.toString();
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(string2);
        stringBuffer3.append(str);
        stringBuffer3.append(string);
        stringBuffer3.append(string3);
        return stringBuffer3.toString();
    }

    public static Lookahead of(int i) {
        Lookahead lookahead = new Lookahead();
        lookahead.fset.add(i);
        return lookahead;
    }

    public void combineWith(Lookahead lookahead) {
        if (this.cycle == null) {
            this.cycle = lookahead.cycle;
        }
        if (lookahead.containsEpsilon()) {
            this.hasEpsilon = true;
        }
        BitSet bitSet = this.epsilonDepth;
        if (bitSet != null) {
            BitSet bitSet2 = lookahead.epsilonDepth;
            if (bitSet2 != null) {
                bitSet.orInPlace(bitSet2);
            }
        } else {
            BitSet bitSet3 = lookahead.epsilonDepth;
            if (bitSet3 != null) {
                this.epsilonDepth = (BitSet) bitSet3.clone();
            }
        }
        this.fset.orInPlace(lookahead.fset);
    }

    public boolean containsEpsilon() {
        return this.hasEpsilon;
    }

    public Lookahead intersection(Lookahead lookahead) {
        Lookahead lookahead2 = new Lookahead(this.fset.and(lookahead.fset));
        if (this.hasEpsilon && lookahead.hasEpsilon) {
            lookahead2.setEpsilon();
        }
        return lookahead2;
    }

    public boolean nil() {
        return this.fset.nil() && !this.hasEpsilon;
    }

    public Object clone() {
        try {
            Lookahead lookahead = (Lookahead) super.clone();
            lookahead.fset = (BitSet) this.fset.clone();
            lookahead.cycle = this.cycle;
            BitSet bitSet = this.epsilonDepth;
            if (bitSet != null) {
                lookahead.epsilonDepth = (BitSet) bitSet.clone();
            }
            return lookahead;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public Lookahead(BitSet bitSet) {
        this.hasEpsilon = false;
        this.fset = bitSet;
    }

    public Lookahead(String str) {
        this();
        this.cycle = str;
    }

    public String toString(String str, CharFormatter charFormatter) {
        String string;
        String string2 = this.fset.toString(str, charFormatter);
        String string3 = "";
        String str2 = containsEpsilon() ? "+<epsilon>" : "";
        if (this.cycle != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("; FOLLOW(");
            stringBuffer.append(this.cycle);
            stringBuffer.append(")");
            string = stringBuffer.toString();
        } else {
            string = "";
        }
        if (this.epsilonDepth != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("; depths=");
            stringBuffer2.append(this.epsilonDepth.toString(","));
            string3 = stringBuffer2.toString();
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(string2);
        stringBuffer3.append(str2);
        stringBuffer3.append(string);
        stringBuffer3.append(string3);
        return stringBuffer3.toString();
    }

    public String toString(String str, CharFormatter charFormatter, Grammar grammar) {
        if (grammar instanceof LexerGrammar) {
            return toString(str, charFormatter);
        }
        return toString(str, grammar.tokenManager.getVocabulary());
    }

    public String toString(String str, Vector vector) {
        String string;
        String string2 = this.fset.toString(str, vector);
        String string3 = "";
        if (this.cycle != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("; FOLLOW(");
            stringBuffer.append(this.cycle);
            stringBuffer.append(")");
            string = stringBuffer.toString();
        } else {
            string = "";
        }
        if (this.epsilonDepth != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("; depths=");
            stringBuffer2.append(this.epsilonDepth.toString(","));
            string3 = stringBuffer2.toString();
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(string2);
        stringBuffer3.append(string);
        stringBuffer3.append(string3);
        return stringBuffer3.toString();
    }
}
