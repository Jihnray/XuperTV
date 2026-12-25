package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class CSharpCharFormatter implements CharFormatter {
    CSharpCharFormatter() {
    }

    @Override // antlr.CharFormatter
    public String escapeChar(int i, boolean z) {
        if (i == 9) {
            return "\\t";
        }
        if (i == 10) {
            return "\\n";
        }
        if (i == 13) {
            return "\\r";
        }
        if (i == 34) {
            return z ? "\"" : "\\\"";
        }
        if (i == 39) {
            return z ? "\\'" : "'";
        }
        if (i == 92) {
            return "\\\\";
        }
        if (i >= 32 && i <= 126) {
            return String.valueOf((char) i);
        }
        if (i >= 0 && i <= 15) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("\\u000");
            stringBuffer.append(Integer.toString(i, 16));
            return stringBuffer.toString();
        }
        if (16 <= i && i <= 255) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("\\u00");
            stringBuffer2.append(Integer.toString(i, 16));
            return stringBuffer2.toString();
        }
        if (256 > i || i > 4095) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("\\u");
            stringBuffer3.append(Integer.toString(i, 16));
            return stringBuffer3.toString();
        }
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append("\\u0");
        stringBuffer4.append(Integer.toString(i, 16));
        return stringBuffer4.toString();
    }

    @Override // antlr.CharFormatter
    public String escapeString(String str) {
        String str2 = new String();
        for (int i = 0; i < str.length(); i++) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str2);
            stringBuffer.append(escapeChar(str.charAt(i), false));
            str2 = stringBuffer.toString();
        }
        return str2;
    }

    @Override // antlr.CharFormatter
    public String literalChar(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("'");
        stringBuffer.append(escapeChar(i, true));
        stringBuffer.append("'");
        return stringBuffer.toString();
    }

    @Override // antlr.CharFormatter
    public String literalString(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("@\"\"\"");
        stringBuffer.append(escapeString(str));
        stringBuffer.append("\"\"\"");
        return stringBuffer.toString();
    }
}
