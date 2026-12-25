package ca;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y {
    public static final y a = new y();

    static final class a extends kotlin.jvm.internal.l implements ee.a<Intent> {
        final /* synthetic */ ee.l<Intent, Intent> e;
        final /* synthetic */ Intent f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(ee.l<? super Intent, ? extends Intent> lVar, Intent intent) {
            super(0);
            this.e = lVar;
            this.f = intent;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke() {
            return (Intent) this.e.invoke(this.f);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<Intent> {
        final /* synthetic */ Intent e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Intent intent) {
            super(0);
            this.e = intent;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke() {
            return this.e;
        }
    }

    private y() {
    }

    public static /* synthetic */ void d(y yVar, Context context, Class cls, Boolean bool, ee.l lVar, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = Boolean.TRUE;
        }
        yVar.c(context, cls, bool, lVar);
    }

    public final void a(Context context, ee.a<? extends Intent> aVar) {
        kotlin.jvm.internal.k.f(context, "<this>");
        kotlin.jvm.internal.k.f(aVar, "intent");
        try {
            context.startActivity((Intent) aVar.invoke());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void b(Context context, Class<?> cls) {
        kotlin.jvm.internal.k.f(context, "<this>");
        kotlin.jvm.internal.k.f(cls, "clazz");
        Intent intent = new Intent(context, cls);
        intent.setFlags(262144);
        a(context, new b(intent));
    }

    public final void c(Context context, Class<?> cls, Boolean bool, ee.l<? super Intent, ? extends Intent> lVar) {
        kotlin.jvm.internal.k.f(context, "<this>");
        kotlin.jvm.internal.k.f(cls, "clazz");
        kotlin.jvm.internal.k.f(lVar, "addExtra");
        Intent intent = new Intent(context, cls);
        if (context.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv") && k2.a.a.a().p() && kotlin.jvm.internal.k.a(bool, Boolean.TRUE)) {
            intent.setFlags(262144);
        }
        a(context, new a(lVar, intent));
    }
}
