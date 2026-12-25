package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.C0126t4;
import io.appmetrica.analytics.impl.C0152u6;
import io.appmetrica.analytics.impl.C0282zl;
import io.appmetrica.analytics.impl.Ci;
import io.appmetrica.analytics.impl.Yk;
import io.appmetrica.analytics.impl.Zm;
import io.appmetrica.analytics.impl.a8;
import io.appmetrica.analytics.impl.b8;
import io.appmetrica.analytics.impl.fo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class GenderAttribute {
    private final C0152u6 a = new C0152u6("appmetrica_gender", new b8(), new C0282zl());

    public enum Gender {
        MALE("M"),
        FEMALE("F"),
        OTHER("O");

        private final String a;

        public String getStringValue() {
            return this.a;
        }

        Gender(String str) {
            this.a = str;
        }
    }

    public UserProfileUpdate<? extends fo> withValue(Gender gender) {
        String str = this.a.c;
        String stringValue = gender.getStringValue();
        a8 a8Var = new a8();
        C0152u6 c0152u6 = this.a;
        return new UserProfileUpdate<>(new Zm(str, stringValue, a8Var, c0152u6.a, new C0126t4(c0152u6.b)));
    }

    public UserProfileUpdate<? extends fo> withValueIfUndefined(Gender gender) {
        String str = this.a.c;
        String stringValue = gender.getStringValue();
        a8 a8Var = new a8();
        C0152u6 c0152u6 = this.a;
        return new UserProfileUpdate<>(new Zm(str, stringValue, a8Var, c0152u6.a, new Yk(c0152u6.b)));
    }

    public UserProfileUpdate<? extends fo> withValueReset() {
        C0152u6 c0152u6 = this.a;
        return new UserProfileUpdate<>(new Ci(0, c0152u6.c, c0152u6.a, c0152u6.b));
    }

    GenderAttribute() {
    }
}
