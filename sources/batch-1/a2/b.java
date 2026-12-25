package a2;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ImageHeaderParser> f34a = new ArrayList();

    public synchronized void a(ImageHeaderParser imageHeaderParser) {
        this.f34a.add(imageHeaderParser);
    }

    public synchronized List<ImageHeaderParser> b() {
        return this.f34a;
    }
}
