package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a1 {

    @yd.e(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", l = {406, 408}, m = "invokeSuspend")
    static final class a extends yd.j implements ee.p<le.d<? super View>, wd.d<? super td.t>, Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f1235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1236d;
        final /* synthetic */ View e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, wd.d dVar) {
            super(2, dVar);
            this.e = view;
        }

        public final wd.d<td.t> b(Object obj, wd.d<?> dVar) {
            kotlin.jvm.internal.k.f(dVar, "completion");
            a aVar = new a(this.e, dVar);
            aVar.f1235c = obj;
            return aVar;
        }

        @Override // ee.p
        public final Object invoke(le.d<? super View> dVar, wd.d<? super td.t> dVar2) {
            return ((a) b(dVar, dVar2)).h(td.t.a);
        }

        public final Object h(Object obj) {
            le.d dVar;
            Object objC = xd.b.c();
            int i = this.f1236d;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        td.n.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    dVar = (le.d) this.f1235c;
                    td.n.b(obj);
                }
                return td.t.a;
            }
            td.n.b(obj);
            dVar = (le.d) this.f1235c;
            View view = this.e;
            this.f1235c = dVar;
            this.f1236d = 1;
            if (dVar.a(view, this) == objC) {
                return objC;
            }
            View view2 = this.e;
            if (view2 instanceof ViewGroup) {
                le.b<View> bVarB = z0.b((ViewGroup) view2);
                this.f1235c = null;
                this.f1236d = 2;
                if (dVar.d(bVarB, this) == objC) {
                    return objC;
                }
            }
            return td.t.a;
        }
    }

    public static final le.b<View> a(View view) {
        kotlin.jvm.internal.k.f(view, "$this$allViews");
        return le.e.b(new a(view, null));
    }
}
