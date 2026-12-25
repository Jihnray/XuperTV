package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.C0126t4;
import io.appmetrica.analytics.impl.C0152u6;
import io.appmetrica.analytics.impl.C0282zl;
import io.appmetrica.analytics.impl.Ci;
import io.appmetrica.analytics.impl.K2;
import io.appmetrica.analytics.impl.Yk;
import io.appmetrica.analytics.impl.Zm;
import io.appmetrica.analytics.impl.a8;
import io.appmetrica.analytics.impl.b8;
import io.appmetrica.analytics.impl.fo;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class BirthDateAttribute {
    private final C0152u6 a = new C0152u6("appmetrica_birth_date", new b8(), new C0282zl());

    public UserProfileUpdate<? extends fo> withBirthDate(Calendar calendar) {
        return a(calendar, "yyyy-MM-dd", new C0126t4(this.a.b));
    }

    public UserProfileUpdate<? extends fo> withBirthDateIfUndefined(Calendar calendar) {
        return a(calendar, "yyyy-MM-dd", new Yk(this.a.b));
    }

    final UserProfileUpdate a(Calendar calendar, String str, K2 k2) {
        return new UserProfileUpdate(new Zm(this.a.c, new SimpleDateFormat(str).format(calendar.getTime()), new a8(), new b8(), k2));
    }

    public UserProfileUpdate<? extends fo> withAge(int i) {
        int i2 = Calendar.getInstance(Locale.US).get(1) - i;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i2);
        return a(gregorianCalendar, "yyyy", new C0126t4(this.a.b));
    }

    public UserProfileUpdate<? extends fo> withAgeIfUndefined(int i) {
        int i2 = Calendar.getInstance(Locale.US).get(1) - i;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i2);
        return a(gregorianCalendar, "yyyy", new Yk(this.a.b));
    }

    public UserProfileUpdate<? extends fo> withValueReset() {
        return new UserProfileUpdate<>(new Ci(0, this.a.c, new b8(), new C0282zl()));
    }

    BirthDateAttribute() {
    }

    public UserProfileUpdate<? extends fo> withBirthDate(int i) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        return a(gregorianCalendar, "yyyy", new C0126t4(this.a.b));
    }

    public UserProfileUpdate<? extends fo> withBirthDateIfUndefined(int i) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        return a(gregorianCalendar, "yyyy", new Yk(this.a.b));
    }

    public UserProfileUpdate<? extends fo> withBirthDate(int i, int i2) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        gregorianCalendar.set(2, i2 - 1);
        gregorianCalendar.set(5, 1);
        return a(gregorianCalendar, "yyyy-MM", new C0126t4(this.a.b));
    }

    public UserProfileUpdate<? extends fo> withBirthDateIfUndefined(int i, int i2) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        gregorianCalendar.set(2, i2 - 1);
        gregorianCalendar.set(5, 1);
        return a(gregorianCalendar, "yyyy-MM", new Yk(this.a.b));
    }

    public UserProfileUpdate<? extends fo> withBirthDate(int i, int i2, int i3) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        gregorianCalendar.set(2, i2 - 1);
        gregorianCalendar.set(5, i3);
        return a(gregorianCalendar, "yyyy-MM-dd", new C0126t4(this.a.b));
    }

    public UserProfileUpdate<? extends fo> withBirthDateIfUndefined(int i, int i2, int i3) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        gregorianCalendar.set(2, i2 - 1);
        gregorianCalendar.set(5, i3);
        return a(gregorianCalendar, "yyyy-MM-dd", new Yk(this.a.b));
    }
}
