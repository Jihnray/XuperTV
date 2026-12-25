package m9;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.module.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s extends e9.e {
    private final boolean F0;
    private final boolean G0;
    private View H0;
    private ee.a<td.t> I0;
    public Map<Integer, View> K0 = new LinkedHashMap();
    private final long J0 = 3L;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Long, td.t> {
        final /* synthetic */ kotlin.jvm.internal.v f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlin.jvm.internal.v vVar) {
            super(1);
            this.f = vVar;
        }

        public final void b(Long l) {
            if (s.this.J9()) {
                TextView textView = (TextView) s.this.I9(R.id.mTvClosedCountDown);
                Context contextG6 = s.this.G6();
                kotlin.jvm.internal.k.c(contextG6);
                Resources resources = contextG6.getResources();
                int i = R.string.adult_return_channel;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f.a);
                sb2.append('s');
                textView.setText(Html.fromHtml(resources.getString(i, sb2.toString())));
                this.f.a--;
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Long) obj);
            return td.t.a;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final b e = new b();

        b() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Disposable, td.t> {
        c() {
            super(1);
        }

        public final void b(Disposable disposable) {
            if (s.this.J9()) {
                ((TextView) s.this.I9(R.id.mTvClosedCountDown)).setVisibility(0);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Disposable) obj);
            return td.t.a;
        }
    }

    public void C9() {
        this.K0.clear();
    }

    public View I9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.K0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ void Q7() {
        super.Q7();
        C9();
    }

    public s(boolean z, boolean z2) {
        this.F0 = z;
        this.G0 = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O9(s sVar) {
        kotlin.jvm.internal.k.f(sVar, "this$0");
        sVar.m9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final boolean J9() {
        return this.G0;
    }

    public final void K9(ee.a<td.t> aVar) {
        kotlin.jvm.internal.k.f(aVar, "dialogCallback");
        this.I0 = aVar;
    }

    public final void L9() {
        kotlin.jvm.internal.v vVar = new kotlin.jvm.internal.v();
        vVar.a = this.J0;
        Observable observableCompose = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(this.J0 + 1).compose(v2.f.a());
        final a aVar = new a(vVar);
        Consumer consumer = new Consumer() { // from class: m9.o
            public final void accept(Object obj) {
                s.M9(aVar, obj);
            }
        };
        final b bVar = b.e;
        Consumer consumer2 = new Consumer() { // from class: m9.p
            public final void accept(Object obj) {
                s.N9(bVar, obj);
            }
        };
        Action action = new Action() { // from class: m9.q
            public final void run() {
                s.O9(this.a);
            }
        };
        final c cVar = new c();
        observableCompose.subscribe(consumer, consumer2, action, new Consumer() { // from class: m9.r
            public final void accept(Object obj) {
                s.P9(cVar, obj);
            }
        });
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_cr_status_changed_tips, viewGroup, false);
        this.H0 = viewInflate;
        return viewInflate;
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        if (this.F0) {
            ((ImageView) I9(R.id.mIvCr)).setImageResource(R.mipmap.icon_function_cr_switch_open);
            int i = R.id.mTvOpenedTips;
            ((TextView) I9(i)).setVisibility(0);
            TextView textView = (TextView) I9(i);
            Context contextG6 = G6();
            kotlin.jvm.internal.k.c(contextG6);
            textView.setText(Html.fromHtml(contextG6.getResources().getString(R.string.adult_live_visible)));
        } else {
            ((ImageView) I9(R.id.mIvCr)).setImageResource(R.mipmap.icon_function_cr_switch_close);
            int i2 = R.id.mTvClosedTips;
            ((TextView) I9(i2)).setVisibility(0);
            TextView textView2 = (TextView) I9(i2);
            Context contextG7 = G6();
            kotlin.jvm.internal.k.c(contextG7);
            textView2.setText(Html.fromHtml(contextG7.getResources().getString(R.string.adult_live_invisible)));
        }
        L9();
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
        w9(false);
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(bd.b.j(780), bd.b.g(280));
        }
    }

    public void m9() {
        super.m9();
        ee.a<td.t> aVar = this.I0;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
