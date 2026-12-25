package com.google.firebase.installations;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i {
    public static final long b = TimeUnit.HOURS.toSeconds(1L);
    private static final Pattern c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static i f264d;
    private final c6.a a;

    public static i d(c6.a aVar) {
        if (f264d == null) {
            f264d = new i(aVar);
        }
        return f264d;
    }

    static boolean g(String str) {
        return c.matcher(str).matches();
    }

    static boolean h(String str) {
        return str.contains(":");
    }

    public long a() {
        return this.a.currentTimeMillis();
    }

    public long b() {
        return TimeUnit.MILLISECONDS.toSeconds(a());
    }

    private i(c6.a aVar) {
        this.a = aVar;
    }

    public static i c() {
        return d(c6.b.a());
    }

    public long e() {
        return (long) (Math.random() * 1000.0d);
    }

    public boolean f(a6.d dVar) {
        if (TextUtils.isEmpty(dVar.b()) || dVar.h() + dVar.c() < b() + b) {
            return true;
        }
        return false;
    }
}
