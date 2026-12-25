package q7;

import core.request.result.Channel;
import core.request.result.ChildColumn;
import kotlin.jvm.internal.k;
import m2.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    public static final String a(Channel channel) {
        k.f(channel, "<this>");
        String strC = i.c(channel.getName(), channel.getAlias());
        k.e(strC, "getTitleByLang(name, alias)");
        return strC;
    }

    public static final String b(ChildColumn childColumn) {
        k.f(childColumn, "<this>");
        String strC = i.c(childColumn.getName(), childColumn.getAlias());
        k.e(strC, "getTitleByLang(name, alias)");
        return strC;
    }
}
