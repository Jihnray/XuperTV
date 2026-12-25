package c9;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class d<T> extends c<T> {
    public /* synthetic */ d(int i, List list, int i2, kotlin.jvm.internal.g gVar) {
        this(i, (i2 & 2) != 0 ? new ArrayList() : list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(int i, List<T> list) {
        super(i, list);
        kotlin.jvm.internal.k.f(list, "datas");
        o(false);
    }
}
