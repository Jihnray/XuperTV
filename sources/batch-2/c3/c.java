package c3;

import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c {
    public static final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f369b;

    private c() {
    }

    static {
        c cVar = new c();
        a = cVar;
        f369b = cVar.getClass().getSimpleName();
    }

    private final ByteBuffer d(String str) {
        byte[] bytes = str.getBytes(me.d.b);
        kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bytes.length);
        byteBufferAllocateDirect.put(bytes);
        byteBufferAllocateDirect.flip();
        kotlin.jvm.internal.k.e(byteBufferAllocateDirect, "directBuffer");
        return byteBufferAllocateDirect;
    }

    public final String a(ByteBuffer byteBuffer) {
        kotlin.jvm.internal.k.f(byteBuffer, "<this>");
        byteBuffer.rewind();
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return new String(bArr, me.d.b);
    }

    public final String b(ByteBuffer byteBuffer) {
        kotlin.jvm.internal.k.f(byteBuffer, "<this>");
        try {
            return a(byteBuffer);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public final ByteBuffer c(String str) {
        kotlin.jvm.internal.k.f(str, "<this>");
        try {
            return d(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final String e(Map<String, String> map) {
        kotlin.jvm.internal.k.f(map, "headMap");
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(entry.getKey() + ": " + entry.getValue() + "\r\n");
        }
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "StringBuilder().apply {\n…   }\n        }.toString()");
        return string;
    }
}
