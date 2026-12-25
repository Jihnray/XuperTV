package u1;

import com.bumptech.glide.load.data.e;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a implements e<ByteBuffer> {
    private final ByteBuffer a;

    /* JADX INFO: renamed from: u1.a$a, reason: collision with other inner class name */
    public static class C0004a implements e.a<ByteBuffer> {
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public e<ByteBuffer> b(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }
    }

    public void b() {
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public ByteBuffer a() {
        this.a.position(0);
        return this.a;
    }

    public a(ByteBuffer byteBuffer) {
        this.a = byteBuffer;
    }
}
