package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.Ce;
import io.appmetrica.analytics.impl.Hb;
import io.appmetrica.analytics.impl.Ym;
import io.appmetrica.analytics.impl.Zk;
import io.appmetrica.analytics.impl.n4;
import io.appmetrica.analytics.impl.on;
import io.appmetrica.analytics.impl.rb;
import io.appmetrica.analytics.impl.w8;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class Attribute {
    public static BirthDateAttribute birthDate() {
        return new BirthDateAttribute();
    }

    public static BooleanAttribute customBoolean(String str) {
        return new BooleanAttribute(str, new rb(), new Hb(new n4(100)));
    }

    public static CounterAttribute customCounter(String str) {
        return new CounterAttribute(str, new rb(), new Hb(new n4(100)));
    }

    public static NumberAttribute customNumber(String str) {
        return new NumberAttribute(str, new rb(), new Hb(new n4(100)));
    }

    public static StringAttribute customString(String str) {
        return new StringAttribute(str, new Ym(200, "String attribute \"" + str + "\"", PublicLogger.getAnonymousInstance()), new rb(), new Hb(new n4(100)));
    }

    public static FirstPartyDataEmailSha256Attribute emailHash() {
        return new FirstPartyDataEmailSha256Attribute(new Zk(new w8()));
    }

    public static GenderAttribute gender() {
        return new GenderAttribute();
    }

    public static NameAttribute name() {
        return new NameAttribute();
    }

    public static NotificationsEnabledAttribute notificationsEnabled() {
        return new NotificationsEnabledAttribute();
    }

    public static FirstPartyDataPhoneSha256Attribute phoneHash() {
        return new FirstPartyDataPhoneSha256Attribute(new Zk(new Ce()));
    }

    public static FirstPartyDataTelegramLoginSha256Attribute telegramLoginHash() {
        return new FirstPartyDataTelegramLoginSha256Attribute(new Zk(new on()));
    }
}
