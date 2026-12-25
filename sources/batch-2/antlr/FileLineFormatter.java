package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class FileLineFormatter {
    private static FileLineFormatter formatter = new DefaultFileLineFormatter();

    public abstract String getFormatString(String str, int i, int i2);

    public static FileLineFormatter getFormatter() {
        return formatter;
    }

    public static void setFormatter(FileLineFormatter fileLineFormatter) {
        formatter = fileLineFormatter;
    }
}
