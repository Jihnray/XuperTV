package antlr.debug;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class InputBufferEvent extends Event {
    public static final int CONSUME = 0;
    public static final int LA = 1;
    public static final int MARK = 2;
    public static final int REWIND = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    char f206c;
    int lookaheadAmount;

    public InputBufferEvent(Object obj) {
        super(obj);
    }

    public InputBufferEvent(Object obj, int i, char c9, int i2) {
        super(obj);
        setValues(i, c9, i2);
    }

    public char getChar() {
        return this.f206c;
    }

    public int getLookaheadAmount() {
        return this.lookaheadAmount;
    }

    void setChar(char c9) {
        this.f206c = c9;
    }

    void setLookaheadAmount(int i) {
        this.lookaheadAmount = i;
    }

    @Override // java.util.EventObject
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("CharBufferEvent [");
        stringBuffer.append(getType() == 0 ? "CONSUME, " : "LA, ");
        stringBuffer.append(getChar());
        stringBuffer.append(",");
        stringBuffer.append(getLookaheadAmount());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    void setValues(int i, char c9, int i2) {
        super.setValues(i);
        setChar(c9);
        setLookaheadAmount(i2);
    }
}
