package ac;

import bc.m0;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a extends ld.a {
    private final String l;
    private Gson m;
    private Gson n;

    private final ld.a.o y(ld.a.m mVar) {
        if (ld.a.n.a != (mVar != null ? mVar.d() : null) || !k.a("/playinfo", mVar.f())) {
            return z(404, "", "Request not support!");
        }
        List list = (List) mVar.getParameters().get("instance");
        int i = Integer.parseInt(String.valueOf(list != null ? (String) list.get(0) : null));
        return z(200, new JsonParser().parse(m0.l.a().D(i)), "Request successfully:" + i);
    }

    private final <T> ld.a.o z(int i, T t, String str) {
        ld.a.o oVarO = ld.a.o(this.n.toJson(new b(i, t, str)));
        k.e(oVarO, "newFixedLengthResponse(m…ttyGson.toJson(response))");
        return oVarO;
    }

    public a(int i) {
        super(i);
        String simpleName = a.class.getSimpleName();
        k.e(simpleName, "javaClass.simpleName");
        this.l = simpleName;
        this.m = new Gson();
        this.n = new GsonBuilder().setPrettyPrinting().create();
    }

    @Override // ld.a
    public ld.a.o t(ld.a.m mVar) {
        return y(mVar);
    }
}
