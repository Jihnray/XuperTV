package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class o9 extends IOException {
    static n9 a() {
        return new n9("Protocol message tag had invalid wire type.");
    }

    static o9 b() {
        return new o9("Protocol message contained an invalid tag (zero).");
    }

    static o9 c() {
        return new o9("Protocol message had invalid UTF-8.");
    }

    static o9 d() {
        return new o9("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static o9 e() {
        return new o9("Failed to parse the message.");
    }

    static o9 f() {
        return new o9("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public o9(String str) {
        super(str);
    }
}
