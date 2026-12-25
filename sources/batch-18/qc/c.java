package qc;

import core.request.result.ContentList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface c extends h9.a {

    public static final class a {
        public static /* synthetic */ void a(c cVar, ContentList contentList, String str, String str2, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processRecommendClick");
            }
            if ((i & 8) != 0) {
                z = false;
            }
            cVar.Z0(contentList, str, str2, z);
        }

        public static /* synthetic */ void b(c cVar, String str, boolean z, String str2, String str3, String str4, String str5, boolean z2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startCategoryActivity");
            }
            cVar.R0(str, z, str2, (i & 8) != 0 ? "" : str3, str4, str5, (i & 64) != 0 ? false : z2);
        }
    }

    void R0(String str, boolean z, String str2, String str3, String str4, String str5, boolean z2);

    void Z0(ContentList contentList, String str, String str2, boolean z);
}
