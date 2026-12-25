package v8;

import z8.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d {
    private String a = "";
    private String b = "";
    private String c = "";
    private String d = "";
    private String e = "";
    private String f = "";
    private String g = "";
    private String h = "";
    private String i = "";
    private boolean j = false;
    private boolean k = false;
    private String l = "";
    private String m = "";
    private int n;
    private int o;

    public String a() {
        return this.c;
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.i;
    }

    public String d() {
        return this.b;
    }

    public String e() {
        return this.h;
    }

    public String f() {
        return this.g;
    }

    public String g() {
        return this.f;
    }

    public String h() {
        return this.d;
    }

    public String i() {
        return this.e;
    }

    public boolean j() {
        return this.j;
    }

    public void k(String str) {
        this.c = str;
    }

    public void l(boolean z) {
        this.k = z;
    }

    public void m(String str) {
        this.a = str;
    }

    public void n(String str) {
        this.i = str;
    }

    public void o(String str) {
        this.b = str;
    }

    public void p(String str) {
        this.h = str;
    }

    public void s(String str) {
        this.d = str;
    }

    public String toString() {
        return "UpgradeConfig{officialUpgradeWebsite='" + this.a + "', serviceEmail='" + this.b + "', currentVersion='" + this.c + "', userId='" + this.d + "', userName='" + this.e + "', upgradeUrl='" + this.f + "', upgradeSpareUrl='" + this.g + "', upgradeApkMd5='" + this.h + "', savePath='" + this.i + "', isShowUserName=" + this.j + ", forceUpgrade=" + this.k + ", defaultUpgradeWebsite='" + this.l + "', onlineUpgradeWebsite='" + this.m + "', notifySmallResId=" + this.n + ", notifyLargeResId=" + this.o + '}';
    }

    public void q(String str) {
        this.g = h.c(str);
    }

    public void r(String str) {
        this.f = h.c(str);
    }
}
