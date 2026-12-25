package com.google.android.gms.measurement.internal;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p extends k5 {
    private long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AccountManager f131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f132f;
    private long g;

    final boolean s() {
        h();
        long jCurrentTimeMillis = ((j5) this).a.c().currentTimeMillis();
        if (jCurrentTimeMillis - this.g > 86400000) {
            this.f132f = null;
        }
        Boolean bool = this.f132f;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (androidx.core.content.a.a(((j5) this).a.f(), "android.permission.GET_ACCOUNTS") != 0) {
            ((j5) this).a.b().y().a("Permission error checking for dasher/unicorn accounts");
            this.g = jCurrentTimeMillis;
            this.f132f = Boolean.FALSE;
            return false;
        }
        if (this.f131e == null) {
            this.f131e = AccountManager.get(((j5) this).a.f());
        }
        try {
            Account[] result = this.f131e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();
            if (result != null && result.length > 0) {
                this.f132f = Boolean.TRUE;
                this.g = jCurrentTimeMillis;
                return true;
            }
            Account[] result2 = this.f131e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();
            if (result2 != null && result2.length > 0) {
                this.f132f = Boolean.TRUE;
                this.g = jCurrentTimeMillis;
                return true;
            }
            this.g = jCurrentTimeMillis;
            this.f132f = Boolean.FALSE;
            return false;
        } catch (AuthenticatorException | OperationCanceledException | IOException e8) {
            ((j5) this).a.b().t().b("Exception checking account types", e8);
        }
    }

    p(q4 q4Var) {
        super(q4Var);
    }

    protected final boolean j() {
        Calendar calendar = Calendar.getInstance();
        this.c = TimeUnit.MINUTES.convert(calendar.get(15) + calendar.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        this.f130d = language.toLowerCase(locale2) + "-" + locale.getCountry().toLowerCase(locale2);
        return false;
    }

    final long o() {
        h();
        return this.g;
    }

    public final long p() {
        k();
        return this.c;
    }

    public final String q() {
        k();
        return this.f130d;
    }

    final void r() {
        h();
        this.f132f = null;
        this.g = 0L;
    }
}
