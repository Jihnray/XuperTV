package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0202wa extends D2 {
    public final C0132ta b;
    public final C0132ta c;
    public final va d;

    public C0202wa(int i, int i2, int i3) {
        this(i, new C0132ta(i2), new C0132ta(i3));
    }

    public C0202wa(int i, C0132ta c0132ta, C0132ta c0132ta2) {
        super(i);
        this.d = new va();
        this.b = c0132ta;
        this.c = c0132ta2;
    }

    public final Nn a(Map<String, String> map) {
        HashMap map2;
        int bytesTruncated;
        int i = 0;
        if (map != null) {
            map2 = new HashMap();
            Set<Map.Entry<String, String>> setEntrySet = map.entrySet();
            Map.Entry[] entryArr = (Map.Entry[]) setEntrySet.toArray(new Map.Entry[setEntrySet.size()]);
            Arrays.sort(entryArr, this.d);
            int length = entryArr.length;
            bytesTruncated = 0;
            int i2 = 0;
            boolean z = false;
            int i3 = 0;
            while (i < length) {
                Map.Entry entry = entryArr[i];
                Nn nnA = this.b.a((String) entry.getKey());
                Nn nnA2 = this.c.a((String) entry.getValue());
                int utf8BytesLength = StringUtils.getUtf8BytesLength((String) entry.getValue()) + StringUtils.getUtf8BytesLength((String) entry.getKey());
                int utf8BytesLength2 = StringUtils.getUtf8BytesLength((String) nnA2.a) + StringUtils.getUtf8BytesLength((String) nnA.a);
                if (z || utf8BytesLength2 + i3 > ((D2) this).a) {
                    i2++;
                    bytesTruncated += utf8BytesLength;
                    z = true;
                } else {
                    bytesTruncated = nnA2.b.getBytesTruncated() + nnA.b.getBytesTruncated() + bytesTruncated;
                    int utf8BytesLength3 = StringUtils.getUtf8BytesLength((String) nnA2.a) + StringUtils.getUtf8BytesLength((String) nnA.a) + i3;
                    map2.put((String) nnA.a, (String) nnA2.a);
                    i3 = utf8BytesLength3;
                }
                i++;
            }
            i = i2;
        } else {
            map2 = null;
            bytesTruncated = 0;
        }
        return new Nn(map2, new C0020o4(i, bytesTruncated));
    }
}
