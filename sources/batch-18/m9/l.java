package m9;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.module.R;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l extends e9.e implements View.OnClickListener {
    public static final a K0 = new a(null);
    private View G0;
    private ee.l<? super Boolean, td.t> H0;
    private Disposable I0;
    public Map<Integer, View> J0 = new LinkedHashMap();
    private final String F0 = l.class.getSimpleName();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Long, td.t> {
        b() {
            super(1);
        }

        public final void b(Long l) {
            TextView textView = (TextView) l.this.G9(R.id.mTvCountDown);
            if (textView == null) {
                return;
            }
            kotlin.jvm.internal.k.e(l, "it");
            textView.setText(String.valueOf(((long) 10) - l.longValue()));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Long) obj);
            return td.t.a;
        }
    }

    public void C9() {
        this.J0.clear();
    }

    public View G9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.J0;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J9(l lVar) {
        kotlin.jvm.internal.k.f(lVar, "this$0");
        ee.l<? super Boolean, td.t> lVar2 = lVar.H0;
        if (lVar2 != null) {
            lVar2.invoke(Boolean.TRUE);
        }
        lVar.n9();
    }

    public final void H9() {
        ((Button) G9(R.id.mBtnReplay)).setOnClickListener(this);
        ((Button) G9(R.id.mBtnContinue)).setOnClickListener(this);
        Flowable flowableObserveOn = Flowable.intervalRange(0L, 11L, 0L, 1L, TimeUnit.SECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread());
        final b bVar = new b();
        this.I0 = flowableObserveOn.doOnNext(new Consumer() { // from class: m9.j
            public final void accept(Object obj) {
                l.I9(bVar, obj);
            }
        }).doOnComplete(new Action() { // from class: m9.k
            public final void run() {
                l.J9(this.a);
            }
        }).subscribe();
    }

    public final void K9(ee.l<? super Boolean, td.t> lVar) {
        kotlin.jvm.internal.k.f(lVar, "listener");
        this.H0 = lVar;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_continue_play, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public void Q7() {
        Disposable disposable = this.I0;
        if (disposable != null) {
            disposable.dispose();
        }
        super.Q7();
        C9();
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        Bundle bundleE6 = E6();
        kotlin.jvm.internal.k.c(bundleE6);
        int i = bundleE6.getInt("extra_play_time", 0);
        TextView textView = (TextView) G9(R.id.mTvPlayPositon);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String string = contextG6.getResources().getString(R.string.play_last_time);
        kotlin.jvm.internal.k.e(string, "context!!.resources.getS…(R.string.play_last_time)");
        String str = String.format(string, Arrays.copyOf(new Object[]{m2.d.m(((long) i) / 1000)}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        textView.setText(str);
        H9();
        ((Button) G9(R.id.mBtnContinue)).requestFocus();
        super.i8(view, bundle);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        super.onCancel(dialogInterface);
        ee.l<? super Boolean, td.t> lVar = this.H0;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        Disposable disposable = this.I0;
        if (disposable != null) {
            disposable.dispose();
        }
        n9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        kotlin.jvm.internal.k.f(view, "v");
        int id = view.getId();
        if (id == R.id.mBtnReplay) {
            ee.l<? super Boolean, td.t> lVar = this.H0;
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
            Disposable disposable = this.I0;
            if (disposable != null) {
                disposable.dispose();
            }
            m9();
            return;
        }
        if (id == R.id.mBtnContinue) {
            ee.l<? super Boolean, td.t> lVar2 = this.H0;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.TRUE);
            }
            Disposable disposable2 = this.I0;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            m9();
        }
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(bd.b.j(813), bd.b.g(493));
        }
    }
}
