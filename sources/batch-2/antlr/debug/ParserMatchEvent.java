package antlr.debug;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ParserMatchEvent extends GuessingEvent {
    public static int BITSET = 1;
    public static int CHAR = 2;
    public static int CHAR_BITSET = 3;
    public static int CHAR_RANGE = 5;
    public static int STRING = 4;
    public static int TOKEN;
    private boolean inverse;
    private boolean matched;
    private Object target;
    private String text;
    private int value;

    public ParserMatchEvent(Object obj) {
        super(obj);
    }

    public ParserMatchEvent(Object obj, int i, int i2, Object obj2, String str, int i3, boolean z, boolean z2) {
        super(obj);
        setValues(i, i2, obj2, str, i3, z, z2);
    }

    public Object getTarget() {
        return this.target;
    }

    public String getText() {
        return this.text;
    }

    public int getValue() {
        return this.value;
    }

    public boolean isInverse() {
        return this.inverse;
    }

    public boolean isMatched() {
        return this.matched;
    }

    void setInverse(boolean z) {
        this.inverse = z;
    }

    void setMatched(boolean z) {
        this.matched = z;
    }

    void setTarget(Object obj) {
        this.target = obj;
    }

    void setText(String str) {
        this.text = str;
    }

    void setValue(int i) {
        this.value = i;
    }

    @Override // java.util.EventObject
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("ParserMatchEvent [");
        stringBuffer.append(isMatched() ? "ok," : "bad,");
        stringBuffer.append(isInverse() ? "NOT " : "");
        stringBuffer.append(getType() == TOKEN ? "token," : "bitset,");
        stringBuffer.append(getValue());
        stringBuffer.append(",");
        stringBuffer.append(getTarget());
        stringBuffer.append(",");
        stringBuffer.append(getGuessing());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    void setValues(int i, int i2, Object obj, String str, int i3, boolean z, boolean z2) {
        super.setValues(i, i3);
        setValue(i2);
        setTarget(obj);
        setInverse(z);
        setMatched(z2);
        setText(str);
    }
}
