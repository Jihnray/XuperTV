package av;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class e1 {
    public static String a(String str, String str2, String str3) {
        if (!b.l()) {
            return "{\"o\":false,\"c\":0,\"e\":\"nl\"}";
        }
        try {
            String strA = b.a(str, str2, str3);
            return strA != null ? strA : "{\"o\":false,\"c\":0,\"e\":\"nr\"}";
        } catch (Throwable unused) {
            return "{\"o\":false,\"c\":0,\"e\":\"je\"}";
        }
    }
}
