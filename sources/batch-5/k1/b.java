package k1;

/* JADX WARN: Enum visitor error
kcn96a.hn6rpj: Can't remove SSA var: r0v0 k1.b, still in use, count: 1, list:
  (r0v0 k1.b) from 0x001c: SPUT (r0v0 k1.b) (LINE:28) k1.b.c k1.b
	at dw5mv4.rd23e9.w888ba(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:10)
	at dw5mv4.aw4g8w.pe472t(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:157)
	at dw5mv4.aw4g8w.aw4g8w(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:22)
	at dw5mv4.aw4g8w.nag3n9(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:1)
	at dw5mv4.aw4g8w.w888ba(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:1)
	at dw5mv4.ygmbt3.accept(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:10)
	at java.util.ArrayList.forEach(ArrayList.java:1621)
	at dw5mv4.aw4g8w.ygmbt3(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:16)
	at dw5mv4.aw4g8w.s7mg8m(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:1)
	at jadx.core.dex.visitors.EnumVisitor.sy8xg2(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:275)
	at jadx.core.dex.visitors.EnumVisitor.mye8t4(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:7)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b {
    PREFER_ARGB_8888,
    PREFER_RGB_565;

    public static final b c = new b();

    static {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) d.clone();
    }

    private b() {
        super(str, i);
    }
}
