package yc;

import android.app.Activity;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.module.db.UmengPush;
import com.module.db.UmengPushDao;
import com.module.event.MsgUnReadSizeUpdateEvent;
import com.vod.R;
import com.vod.view.MainFocusListView;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.concurrent.Callable;
import mc.a1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k extends PopupWindow {
    private Activity a;
    private TextView b;
    private MainFocusListView c;
    private TextView d;
    private FrameLayout e;
    private final td.f f;
    private final td.f g;
    private ma.c h;
    private oc.d i;
    private Disposable j;
    private oc.b k;

    public static final class a {
        private List<UmengPush> a;
        private int b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.k.a(this.a, aVar.a) && this.b == aVar.b;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b;
        }

        public String toString() {
            return "PushMsgList(list=" + this.a + ", unReadSize=" + this.b + ')';
        }

        public a(List<UmengPush> list, int i) {
            kotlin.jvm.internal.k.f(list, "list");
            this.a = list;
            this.b = i;
        }

        public final List<UmengPush> a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<a, td.t> {
        b() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(a aVar, k kVar) {
            kotlin.jvm.internal.k.f(kVar, "this$0");
            if (aVar.a().size() > 0) {
                kVar.p().requestFocus();
                kVar.p().setSelection(0);
            }
        }

        public final void d(final a aVar) {
            k.this.z(aVar.b());
            k.this.q().f(aVar.a());
            MainFocusListView mainFocusListViewP = k.this.p();
            final k kVar = k.this;
            mainFocusListViewP.postDelayed(new Runnable() { // from class: yc.l
                @Override // java.lang.Runnable
                public final void run() {
                    k.b.e(aVar, kVar);
                }
            }, 200L);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            d((a) obj);
            return td.t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            k.this.z(0);
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<a1> {
        public static final d e = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final a1 invoke() {
            return new a1();
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.a<UmengPushDao> {
        public static final e e = new e();

        e() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final UmengPushDao invoke() {
            return new UmengPushDao();
        }
    }

    public final void C(UmengPush umengPush) {
        kotlin.jvm.internal.k.f(umengPush, "message");
    }

    public k(Activity activity) {
        kotlin.jvm.internal.k.f(activity, "activity");
        this.a = activity;
        this.f = td.g.a(e.e);
        this.g = td.g.a(d.e);
        Activity activity2 = this.a;
        kotlin.jvm.internal.k.d(activity2, "null cannot be cast to non-null type android.content.Context");
        setContentView(LayoutInflater.from(activity2).inflate(R.layout.layout_news, (ViewGroup) null));
        setWidth(bd.b.j(580));
        setHeight(-1);
        setFocusable(true);
        View viewFindViewById = getContentView().findViewById(R.id.mTextMessageNumber);
        kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.b = (TextView) viewFindViewById;
        View viewFindViewById2 = getContentView().findViewById(R.id.mListViewMessage);
        kotlin.jvm.internal.k.d(viewFindViewById2, "null cannot be cast to non-null type com.vod.view.MainFocusListView");
        this.c = (MainFocusListView) viewFindViewById2;
        View viewFindViewById3 = getContentView().findViewById(R.id.mTextEmpty);
        kotlin.jvm.internal.k.d(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        this.d = (TextView) viewFindViewById3;
        View viewFindViewById4 = getContentView().findViewById(R.id.mFocusBorderView);
        kotlin.jvm.internal.k.d(viewFindViewById4, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.e = (FrameLayout) viewFindViewById4;
        s();
    }

    private final void B(UmengPush umengPush) {
        Activity activity = this.a;
        kotlin.jvm.internal.k.d(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        androidx.fragment.app.o oVarA4 = ((androidx.fragment.app.e) activity).a4();
        kotlin.jvm.internal.k.e(oVarA4, "activity as FragmentActi…y).supportFragmentManager");
        oc.b bVar = this.k;
        boolean z = false;
        if (bVar != null && bVar.B7()) {
            z = true;
        }
        if (!z) {
            oc.b bVar2 = new oc.b();
            this.k = bVar2;
            bVar2.I9(oVarA4, "pushUpgradeDialog", umengPush);
            return;
        }
        oc.b bVar3 = this.k;
        if (bVar3 != null) {
            bVar3.m9();
        }
        oc.b bVar4 = this.k;
        if (bVar4 != null) {
            bVar4.I9(oVarA4, "pushUpgradeDialog", umengPush);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a m(k kVar) {
        kotlin.jvm.internal.k.f(kVar, "this$0");
        String strM = m2.c.m(kVar.a);
        UmengPushDao umengPushDaoR = kVar.r();
        kotlin.jvm.internal.k.e(strM, "versionName");
        umengPushDaoR.deleteMessageByMsgId(strM);
        List listQueryAllMessage = kVar.r().queryAllMessage();
        kotlin.jvm.internal.k.d(listQueryAllMessage, "null cannot be cast to non-null type kotlin.collections.MutableList<com.module.db.UmengPush>");
        return new a(kotlin.jvm.internal.a0.b(listQueryAllMessage), kVar.r().queryMessageUnReadSize());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(final k kVar, AdapterView adapterView, View view, int i, long j) {
        kotlin.jvm.internal.k.f(kVar, "this$0");
        final UmengPush umengPush = (UmengPush) kVar.q().getItem(i);
        if (umengPush != null) {
            String messageType = umengPush.getMessageType();
            if (kotlin.jvm.internal.k.a(messageType, UmengPush.TYPE_ORDER)) {
                kVar.D(umengPush);
            } else if (kotlin.jvm.internal.k.a(messageType, UmengPush.TYPE_UPGRADE)) {
                kVar.E(umengPush);
            } else if (kotlin.jvm.internal.k.a(messageType, UmengPush.TYPE_LOGIN)) {
                kVar.C(umengPush);
            } else if (kotlin.jvm.internal.k.a(messageType, UmengPush.TYPE_EVENT)) {
                kVar.B(umengPush);
            }
            if (kotlin.jvm.internal.k.a(umengPush.getStatus(), UmengPush.ALREADY_READ)) {
                return;
            }
            v2.g.c("update msg status", new Runnable() { // from class: yc.f
                @Override // java.lang.Runnable
                public final void run() {
                    k.u(this.a, umengPush);
                }
            }, false);
            umengPush.setStatus(UmengPush.ALREADY_READ);
            kVar.q().i(kVar.c, i);
            kVar.z(kVar.q().h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(k kVar, UmengPush umengPush) {
        kotlin.jvm.internal.k.f(kVar, "this$0");
        kotlin.jvm.internal.k.f(umengPush, "$message");
        UmengPushDao umengPushDaoR = kVar.r();
        String msgId = umengPush.getMsgId();
        kotlin.jvm.internal.k.e(msgId, "message.msgId");
        UmengPushDao.updateMessageStatusByMsgId$default(umengPushDaoR, msgId, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(final k kVar, View view) {
        kotlin.jvm.internal.k.f(kVar, "this$0");
        v2.g.c("delete msg", new Runnable() { // from class: yc.g
            @Override // java.lang.Runnable
            public final void run() {
                k.w(this.a);
            }
        }, false);
        kVar.z(0);
        kVar.q().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(k kVar) {
        kotlin.jvm.internal.k.f(kVar, "this$0");
        kVar.r().deleteAllMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(k kVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(kVar, "this$0");
        if (keyEvent.getAction() != 0 || i != 4) {
            return false;
        }
        kVar.dismiss();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y(k kVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(kVar, "this$0");
        if (keyEvent.getAction() != 0 || i != 4) {
            return false;
        }
        kVar.dismiss();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(int i) {
        StringBuilder sb;
        String string = this.a.getString(R.string.message_number_hint);
        kotlin.jvm.internal.k.e(string, "activity.getString(R.string.message_number_hint)");
        String string2 = this.a.getString(i > 1 ? R.string.message_number_hint_end_complex : R.string.message_number_hint_end);
        kotlin.jvm.internal.k.e(string2, "if (it >1)activity.getSt….message_number_hint_end)");
        boolean z = false;
        if (1 <= i && i < 10) {
            z = true;
        }
        if (z) {
            sb = new StringBuilder();
            sb.append('0');
        } else {
            sb = new StringBuilder();
            sb.append("");
        }
        sb.append(i);
        String string3 = sb.toString();
        SpannableString spannableString = new SpannableString(string + string3 + string2);
        spannableString.setSpan(new TextAppearanceSpan(this.a, R.style.style_msg_size_color), string.length() - 1, string.length() + string3.length(), 33);
        this.b.setText(spannableString);
    }

    public final void A() {
        setAnimationStyle(R.style.message_pop_style);
        showAtLocation(this.a.getWindow().getDecorView().findViewById(android.R.id.content), 3, 0, 0);
        l();
    }

    public final void D(UmengPush umengPush) {
        kotlin.jvm.internal.k.f(umengPush, "message");
        Activity activity = this.a;
        kotlin.jvm.internal.k.d(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        androidx.fragment.app.o oVarA4 = ((androidx.fragment.app.e) activity).a4();
        kotlin.jvm.internal.k.e(oVarA4, "activity as FragmentActi…y).supportFragmentManager");
        ma.c cVar = this.h;
        boolean z = false;
        if (cVar != null && cVar.B7()) {
            z = true;
        }
        if (!z) {
            ma.c cVar2 = new ma.c();
            this.h = cVar2;
            cVar2.K9(oVarA4, "pushProgramDialog", umengPush);
            return;
        }
        ma.c cVar3 = this.h;
        if (cVar3 != null) {
            cVar3.m9();
        }
        ma.c cVar4 = this.h;
        if (cVar4 != null) {
            cVar4.K9(oVarA4, "pushProgramDialog", umengPush);
        }
    }

    public final void E(UmengPush umengPush) {
        kotlin.jvm.internal.k.f(umengPush, "message");
        Activity activity = this.a;
        kotlin.jvm.internal.k.d(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        androidx.fragment.app.o oVarA4 = ((androidx.fragment.app.e) activity).a4();
        kotlin.jvm.internal.k.e(oVarA4, "activity as FragmentActi…y).supportFragmentManager");
        oc.d dVar = this.i;
        boolean z = false;
        if (dVar != null && dVar.B7()) {
            z = true;
        }
        if (!z) {
            oc.d dVar2 = new oc.d();
            this.i = dVar2;
            dVar2.P9(oVarA4, "pushUpgradeDialog", umengPush);
            return;
        }
        oc.d dVar3 = this.i;
        if (dVar3 != null) {
            dVar3.m9();
        }
        oc.d dVar4 = this.i;
        if (dVar4 != null) {
            dVar4.P9(oVarA4, "pushUpgradeDialog", umengPush);
        }
    }

    public final void k(float f) {
        WindowManager.LayoutParams attributes = this.a.getWindow().getAttributes();
        attributes.alpha = f;
        this.a.getWindow().setAttributes(attributes);
    }

    public final MainFocusListView p() {
        return this.c;
    }

    public final a1 q() {
        return (a1) this.g.getValue();
    }

    public final UmengPushDao r() {
        return (UmengPushDao) this.f.getValue();
    }

    public final void s() {
        this.c.setAdapter((ListAdapter) q());
        this.c.setFocusable(true);
        this.c.setFocusableInTouchMode(true);
        this.c.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: yc.b
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                k.t(this.a, adapterView, view, i, j);
            }
        });
        this.d.setOnClickListener(new View.OnClickListener() { // from class: yc.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                k.v(this.a, view);
            }
        });
        this.d.setOnKeyListener(new View.OnKeyListener() { // from class: yc.d
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return k.x(this.a, view, i, keyEvent);
            }
        });
        this.c.setOnKeyListener(new View.OnKeyListener() { // from class: yc.e
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return k.y(this.a, view, i, keyEvent);
            }
        });
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        boolean zIsDisposed;
        Disposable disposable;
        re.c.d().m(new MsgUnReadSizeUpdateEvent());
        this.e.setVisibility(8);
        super.dismiss();
        k(1.0f);
        Disposable disposable2 = this.j;
        if (disposable2 != null) {
            zIsDisposed = disposable2.isDisposed();
        } else {
            zIsDisposed = true;
        }
        if (!zIsDisposed && (disposable = this.j) != null) {
            disposable.dispose();
        }
    }

    public final void l() {
        q().a();
        Observable observableCompose = Observable.fromCallable(new Callable() { // from class: yc.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return k.m(this.a);
            }
        }).compose(v2.f.a());
        final b bVar = new b();
        Consumer consumer = new Consumer() { // from class: yc.i
            public final void accept(Object obj) {
                k.n(bVar, obj);
            }
        };
        final c cVar = new c();
        this.j = observableCompose.subscribe(consumer, new Consumer() { // from class: yc.j
            public final void accept(Object obj) {
                k.o(cVar, obj);
            }
        });
    }
}
