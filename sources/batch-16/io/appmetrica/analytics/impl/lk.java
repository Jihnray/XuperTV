package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lk {
    public final kk a;
    public volatile A9 b;
    public volatile A9 c;
    public volatile A9 d;
    public volatile A9 e;
    public volatile A9 f;
    public volatile A9 g;
    public volatile jk h;

    public lk() {
        this(new kk());
    }

    public lk(kk kkVar) {
        new HashMap();
        this.a = kkVar;
    }

    public final IHandlerExecutor a() {
        if (this.g == null) {
            synchronized (this) {
                if (this.g == null) {
                    this.a.getClass();
                    db dbVarA = A9.a("IAA-SDE");
                    this.g = new A9(dbVarA, dbVarA.getLooper(), new Handler(dbVarA.getLooper()));
                }
            }
        }
        return this.g;
    }

    public final IHandlerExecutor b() {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    this.a.getClass();
                    db dbVarA = A9.a("IAA-SMH-1");
                    this.d = new A9(dbVarA, dbVarA.getLooper(), new Handler(dbVarA.getLooper()));
                }
            }
        }
        return this.d;
    }

    public final IHandlerExecutor c() {
        if (this.e == null) {
            synchronized (this) {
                if (this.e == null) {
                    this.a.getClass();
                    db dbVarA = A9.a("IAA-SNTPE");
                    this.e = new A9(dbVarA, dbVarA.getLooper(), new Handler(dbVarA.getLooper()));
                }
            }
        }
        return this.e;
    }

    public final IHandlerExecutor d() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    this.a.getClass();
                    db dbVarA = A9.a("IAA-STE");
                    this.c = new A9(dbVarA, dbVarA.getLooper(), new Handler(dbVarA.getLooper()));
                }
            }
        }
        return this.c;
    }
}
