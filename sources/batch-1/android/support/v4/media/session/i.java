package android.support.v4.media.session;

import androidx.media.AudioAttributesCompat;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioAttributesCompat f319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f321d;
    private final int e;

    i(int i, int i2, int i3, int i4, int i5) {
        this(i, new AudioAttributesCompat.a().b(i2).a(), i3, i4, i5);
    }

    i(int i, AudioAttributesCompat audioAttributesCompat, int i2, int i3, int i4) {
        this.f318a = i;
        this.f319b = audioAttributesCompat;
        this.f320c = i2;
        this.f321d = i3;
        this.e = i4;
    }
}
