package d7;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b implements Serializable {
    private int a;
    private int b;
    private String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f468f;
    private long g;
    private long h;

    public b(int i, String str, String str2, String str3, long j, long j2) {
        this.a = str.hashCode() + i;
        this.b = i;
        this.c = str;
        this.f466d = str2;
        this.f467e = str3;
        this.f468f = j;
        this.g = j2;
    }

    public String a() {
        return this.f467e;
    }

    public String b() {
        return this.c;
    }

    public long c() {
        return this.g;
    }

    public int d() {
        return this.a;
    }

    public long e() {
        return this.h;
    }

    public long f() {
        return this.f468f;
    }

    public int g() {
        return this.b;
    }

    public String h() {
        return this.f466d;
    }

    public void i(String str) {
        this.c = str;
    }

    public void j(long j) {
        this.g = j;
    }

    public void k(int i) {
        this.a = i;
    }

    public void l(long j) {
        this.h = j;
    }

    public void m(long j) {
        this.f468f = j;
    }

    public void n(int i) {
        this.b = i;
    }

    public void o(String str) {
        this.f466d = str;
    }

    public b() {
    }
}
