package wc;

import com.module.bean.DefinitionBean;
import com.module.bean.SourceBean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class n1$b extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
    final /* synthetic */ n1 e;
    final /* synthetic */ SourceBean f;
    final /* synthetic */ DefinitionBean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n1$b(n1 n1Var, SourceBean sourceBean, DefinitionBean definitionBean) {
        super(1);
        this.e = n1Var;
        this.f = sourceBean;
        this.g = definitionBean;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return td.t.a;
    }

    public final void invoke(String str) {
        this.e.Yb(this.f.getAudioTag(), this.g);
    }
}
