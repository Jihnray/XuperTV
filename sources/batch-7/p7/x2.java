package p7;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.common.utils.mark.live.SearchLiveRootView;
import com.live.R;
import com.live.bean.SearchBean;
import com.widget.recyclerView.LinearLayoutManagerTV;
import com.widget.recyclerView.RecyclerViewTV;
import core.request.result.Channel;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.UserInfo;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import l7.k4;
import me.jessyan.autosize.utils.AutoSizeUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x2 extends g9.d<k4> implements j7.u, View.OnClickListener, View.OnFocusChangeListener {
    private View F0;
    private View G0;
    private View H0;
    private f7.o0 I0;
    private ee.a<td.t> J0;
    private boolean z0;
    public Map<Integer, View> M0 = new LinkedHashMap();
    private final String y0 = "SearchLiveFragment";
    private final ArrayList<Channel> A0 = new ArrayList<>();
    private final ArrayList<Channel> B0 = new ArrayList<>();
    private final HashMap<String, Integer> C0 = new HashMap<>();
    private final HashMap<String, Integer> D0 = new HashMap<>();
    private final ArrayList<Channel> E0 = new ArrayList<>();
    private View.OnKeyListener K0 = new View.OnKeyListener() { // from class: p7.q2
        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i, KeyEvent keyEvent) {
            return x2.Y9(this.a, view, i, keyEvent);
        }
    };
    private View.OnKeyListener L0 = new View.OnKeyListener() { // from class: p7.r2
        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i, KeyEvent keyEvent) {
            return x2.Z9(this.a, view, i, keyEvent);
        }
    };

    static final class a extends kotlin.jvm.internal.l implements ee.l<String, Bitmap> {
        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Bitmap invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            int iDp2px = AutoSizeUtils.dp2px(x2.this.G6(), 213.0f);
            return m2.m.c(str, iDp2px, iDp2px);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Bitmap, td.t> {
        b() {
            super(1);
        }

        public final void b(Bitmap bitmap) {
            if (bitmap != null) {
                ((ImageView) x2.this.L9(R.id.mQrFeedBack)).setImageBitmap(bitmap);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Bitmap) obj);
            return td.t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final c e = new c();

        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    public static final class d implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            x2.this.F0 = null;
            String string = ((EditText) x2.this.L9(R.id.mEditSearch)).getText().toString();
            int length = string.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = kotlin.jvm.internal.k.h(string.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            if (!TextUtils.isEmpty(string.subSequence(i, length + 1).toString())) {
                ((ImageView) x2.this.L9(R.id.ivSearchHint)).setVisibility(8);
                x2 x2Var = x2.this;
                x2Var.ca(me.l.f0(((EditText) x2Var.L9(R.id.mEditSearch)).getText().toString()).toString());
            } else {
                if (!((EditText) x2.this.L9(R.id.mEditSearch)).hasFocus()) {
                    ((ImageView) x2.this.L9(R.id.ivSearchHint)).setVisibility(0);
                }
                x2.this.ma(true);
                x2.this.ka();
            }
        }
    }

    public static final class e implements f7.o0.a {
        e() {
        }

        public void a(int i) {
            Integer numValueOf = (Integer) x2.this.C0.get(((Channel) x2.this.A0.get(i)).getName());
            ArrayList arrayList = x2.this.B0;
            kotlin.jvm.internal.k.c(numValueOf);
            String channelCode = ((Channel) arrayList.get(numValueOf.intValue())).getChannelCode();
            boolean z = false;
            if (x2.this.E0.size() > 0) {
                int size = x2.this.E0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj = x2.this.E0.get(i2);
                    kotlin.jvm.internal.k.e(obj, "mFreeColumnList[i]");
                    if (((Channel) obj).getChannelCode().equals(channelCode)) {
                        numValueOf = Integer.valueOf(i2);
                        z = true;
                        break;
                    }
                }
            }
            x2 x2Var = x2.this;
            Channel channel = (Channel) (z ? x2Var.E0 : x2Var.B0).get(numValueOf.intValue());
            kotlin.jvm.internal.k.e(channel, "if (isFree) mFreeColumnL…lse mChannelList[index!!]");
            ((k4) x2.this.u9()).X(z, x2.this.E0, channel);
        }
    }

    public static final class f implements f7.o0.b {
        f() {
        }

        public void a(boolean z, int i, View view) {
            kotlin.jvm.internal.k.f(view, "view");
            if (!z) {
                x2.this.F0 = view;
                return;
            }
            x2 x2Var = x2.this;
            x2Var.F0 = x2Var.G0;
            x2.this.G0 = view;
        }
    }

    private final void la() {
    }

    public View L9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.M0;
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
        k9();
    }

    public void k9() {
        this.M0.clear();
    }

    private final void W9() {
        int i = R.id.mEditSearch;
        if (((EditText) L9(i)) != null) {
            ((EditText) L9(i)).getText().clear();
        }
        if (this.F0 != null) {
            this.F0 = null;
        }
        if (this.H0 != null) {
            this.H0 = null;
        }
        ma(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Y9(x2 x2Var, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(x2Var, "this$0");
        if (keyEvent.getAction() != 0 || i != 21) {
            return false;
        }
        if (!(x2Var.T6() instanceof e1)) {
            return true;
        }
        Fragment fragmentT6 = x2Var.T6();
        kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
        ((e1) fragmentT6).pa();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Z9(x2 x2Var, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(x2Var, "this$0");
        if (keyEvent.getAction() == 0) {
            if (i != 21) {
                if (i == 22) {
                    int id = view.getId();
                    int i2 = R.id.mRecyclerResult;
                    if (id != i2 && ((RelativeLayout) x2Var.L9(R.id.mLayoutResult)).getVisibility() == 0) {
                        View view2 = x2Var.F0;
                        if (view2 == null) {
                            ((RecyclerViewTV) x2Var.L9(i2)).setFocusable(true);
                            ((RecyclerViewTV) x2Var.L9(i2)).requestFocus();
                            if (((RecyclerViewTV) x2Var.L9(i2)).getChildAt(0) != null) {
                                ((RecyclerViewTV) x2Var.L9(i2)).getChildAt(0).requestFocus();
                            }
                        } else if (view2 != null) {
                            view2.requestFocus();
                        }
                        x2Var.H0 = view;
                    }
                    return true;
                }
            } else {
                if (view.getId() == R.id.mEditSearch) {
                    if (x2Var.T6() instanceof e1) {
                        Fragment fragmentT6 = x2Var.T6();
                        kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
                        ((e1) fragmentT6).pa();
                    }
                    return true;
                }
                if (view.getId() == R.id.mRecyclerResult) {
                    ((Button) x2Var.L9(R.id.f)).requestFocus();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ca(String str) {
        int iC;
        if (this.B0.size() <= 0) {
            ma(false);
            la();
            return;
        }
        this.A0.clear();
        this.C0.clear();
        ArrayList<SearchBean> arrayList = new ArrayList();
        int size = this.B0.size();
        for (int i = 0; i < size; i++) {
            String name = this.B0.get(i).getName();
            if (str.length() <= name.length() && (iC = me.l.C(name, str, 0, true, 2, null)) != -1) {
                Channel channel = this.B0.get(i);
                kotlin.jvm.internal.k.e(channel, "mChannelList[pos]");
                arrayList.add(new SearchBean(iC, channel, i));
            }
        }
        if (arrayList.size() > 0) {
            if (arrayList.size() > 1) {
                Collections.sort(arrayList);
            }
            for (SearchBean searchBean : arrayList) {
                this.A0.add(searchBean.getChannel());
                this.C0.put(searchBean.getChannel().getName(), Integer.valueOf(searchBean.getPos()));
            }
        }
        f7.o0 o0Var = this.I0;
        if (o0Var != null) {
            o0Var.notifyDataSetChanged();
        }
        if (this.A0.size() > 0) {
            ma(true);
        } else {
            ma(false);
            la();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027 */
    private final void da() {
        String email;
        GetAuthInfoResultData data;
        String showFlag;
        eb.e0 e0Var = eb.e0.a;
        String str = "";
        if (e0Var.x() == null) {
            email = "";
        } else {
            UserInfo userInfoX = e0Var.x();
            if ((userInfoX != null ? userInfoX.getEmail() : null) != null) {
                UserInfo userInfoX2 = e0Var.x();
                email = userInfoX2 != null ? userInfoX2.getEmail() : null;
            } else {
                email = "";
            }
        }
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        Object[] objArr = new Object[8];
        objArr[0] = k9.d.a.o();
        Context contextG6 = G6();
        objArr[1] = contextG6 != null ? k2.a.a.a().j(contextG6) : null;
        UserInfo userInfoX3 = e0Var.x();
        objArr[2] = userInfoX3 != null ? userInfoX3.getUserId() : null;
        objArr[3] = Locale.getDefault().getLanguage();
        objArr[4] = Integer.valueOf(m2.c.l(G6()));
        objArr[5] = email;
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        if (getAuthInfoResultG != null && (data = getAuthInfoResultG.getData()) != null && (showFlag = data.getShowFlag()) != null) {
            str = showFlag;
        }
        objArr[6] = str;
        objArr[7] = Long.valueOf(new Date().getTime());
        String str2 = String.format("http://%s/#/feedback?appId=%s&userId=%s&lang=%s&appVersion=%s&email=%s&tvType=1&userType=%s&timeStamp=%s", Arrays.copyOf(objArr, 8));
        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
        Observable observableJust = Observable.just(str2);
        final a aVar = new a();
        Observable observableCompose = observableJust.map(new Function() { // from class: p7.s2
            public final Object apply(Object obj) {
                return x2.ea(aVar, obj);
            }
        }).compose(N3()).compose(v2.f.a());
        final b bVar = new b();
        Consumer consumer = new Consumer() { // from class: p7.t2
            public final void accept(Object obj) {
                x2.fa(bVar, obj);
            }
        };
        final c cVar = c.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: p7.u2
            public final void accept(Object obj) {
                x2.ga(cVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap ea(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Bitmap) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fa(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ga(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void ha() {
        int i = R.id.mEditSearch;
        ((EditText) L9(i)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p7.v2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                x2.ia(this.a, view, z);
            }
        });
        int i2 = R.id.mImageFeedBack;
        ((ImageButton) L9(i2)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p7.w2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                x2.ja(this.a, view, z);
            }
        });
        ((EditText) L9(i)).addTextChangedListener(new d());
        f7.o0 o0Var = this.I0;
        if (o0Var != null) {
            o0Var.g(new e());
        }
        f7.o0 o0Var2 = this.I0;
        if (o0Var2 != null) {
            o0Var2.h(new f());
        }
        int i3 = R.id.mImageDelete;
        ((ImageButton) L9(i3)).setOnClickListener(this);
        ((ImageButton) L9(R.id.mImageSpace)).setOnClickListener(this);
        int i4 = R.id.mImageClear;
        ((ImageButton) L9(i4)).setOnClickListener(this);
        ((ImageButton) L9(i2)).setOnClickListener(this);
        int i5 = R.id.a;
        ((Button) L9(i5)).setOnClickListener(this);
        int i6 = R.id.Á;
        ((Button) L9(i6)).setOnClickListener(this);
        int i7 = R.id.b;
        ((Button) L9(i7)).setOnClickListener(this);
        int i8 = R.id.c;
        ((Button) L9(i8)).setOnClickListener(this);
        int i9 = R.id.d;
        ((Button) L9(i9)).setOnClickListener(this);
        int i10 = R.id.e;
        ((Button) L9(i10)).setOnClickListener(this);
        int i11 = R.id.É;
        ((Button) L9(i11)).setOnClickListener(this);
        int i12 = R.id.f;
        ((Button) L9(i12)).setOnClickListener(this);
        int i13 = R.id.g;
        ((Button) L9(i13)).setOnClickListener(this);
        int i14 = R.id.h;
        ((Button) L9(i14)).setOnClickListener(this);
        int i15 = R.id.i;
        ((Button) L9(i15)).setOnClickListener(this);
        int i16 = R.id.Í;
        ((Button) L9(i16)).setOnClickListener(this);
        int i17 = R.id.j;
        ((Button) L9(i17)).setOnClickListener(this);
        int i18 = R.id.k;
        ((Button) L9(i18)).setOnClickListener(this);
        int i19 = R.id.l;
        ((Button) L9(i19)).setOnClickListener(this);
        int i20 = R.id.m;
        ((Button) L9(i20)).setOnClickListener(this);
        int i21 = R.id.n;
        ((Button) L9(i21)).setOnClickListener(this);
        int i22 = R.id.Ñ;
        ((Button) L9(i22)).setOnClickListener(this);
        int i23 = R.id.o;
        ((Button) L9(i23)).setOnClickListener(this);
        int i24 = R.id.Ó;
        ((Button) L9(i24)).setOnClickListener(this);
        int i25 = R.id.p;
        ((Button) L9(i25)).setOnClickListener(this);
        int i26 = R.id.q;
        ((Button) L9(i26)).setOnClickListener(this);
        int i27 = R.id.r;
        ((Button) L9(i27)).setOnClickListener(this);
        int i28 = R.id.s;
        ((Button) L9(i28)).setOnClickListener(this);
        int i29 = R.id.t;
        ((Button) L9(i29)).setOnClickListener(this);
        int i30 = R.id.u;
        ((Button) L9(i30)).setOnClickListener(this);
        int i31 = R.id.Ú;
        ((Button) L9(i31)).setOnClickListener(this);
        int i32 = R.id.Ü;
        ((Button) L9(i32)).setOnClickListener(this);
        int i33 = R.id.v;
        ((Button) L9(i33)).setOnClickListener(this);
        int i34 = R.id.w;
        ((Button) L9(i34)).setOnClickListener(this);
        int i35 = R.id.x;
        ((Button) L9(i35)).setOnClickListener(this);
        int i36 = R.id.y;
        ((Button) L9(i36)).setOnClickListener(this);
        int i37 = R.id.z;
        ((Button) L9(i37)).setOnClickListener(this);
        int i38 = R.id.key_0;
        ((Button) L9(i38)).setOnClickListener(this);
        int i39 = R.id.key_1;
        ((Button) L9(i39)).setOnClickListener(this);
        int i40 = R.id.key_2;
        ((Button) L9(i40)).setOnClickListener(this);
        int i41 = R.id.key_3;
        ((Button) L9(i41)).setOnClickListener(this);
        int i42 = R.id.key_4;
        ((Button) L9(i42)).setOnClickListener(this);
        int i43 = R.id.key_5;
        ((Button) L9(i43)).setOnClickListener(this);
        int i44 = R.id.key_6;
        ((Button) L9(i44)).setOnClickListener(this);
        int i45 = R.id.key_7;
        ((Button) L9(i45)).setOnClickListener(this);
        int i46 = R.id.key_8;
        ((Button) L9(i46)).setOnClickListener(this);
        int i47 = R.id.key_9;
        ((Button) L9(i47)).setOnClickListener(this);
        ((Button) L9(i5)).setOnKeyListener(this.K0);
        ((Button) L9(i11)).setOnKeyListener(this.K0);
        ((Button) L9(i17)).setOnKeyListener(this.K0);
        ((Button) L9(i23)).setOnKeyListener(this.K0);
        ((Button) L9(i29)).setOnKeyListener(this.K0);
        ((Button) L9(i35)).setOnKeyListener(this.K0);
        ((Button) L9(i41)).setOnKeyListener(this.K0);
        ((ImageButton) L9(i4)).setOnKeyListener(this.K0);
        ((Button) L9(i47)).setOnKeyListener(this.K0);
        ((EditText) L9(i)).setOnKeyListener(this.L0);
        ((Button) L9(i10)).setOnKeyListener(this.L0);
        ((Button) L9(i16)).setOnKeyListener(this.L0);
        ((Button) L9(i22)).setOnKeyListener(this.L0);
        ((Button) L9(i28)).setOnKeyListener(this.L0);
        ((Button) L9(i34)).setOnKeyListener(this.L0);
        ((Button) L9(i40)).setOnKeyListener(this.L0);
        ((Button) L9(i46)).setOnKeyListener(this.L0);
        ((ImageButton) L9(i3)).setOnKeyListener(this.L0);
        ((ImageButton) L9(i2)).setOnKeyListener(this.L0);
        ((RecyclerViewTV) L9(R.id.mRecyclerResult)).setOnKeyListener(this.L0);
        ((ImageButton) L9(i3)).setOnFocusChangeListener(this);
        ((ImageButton) L9(i4)).setOnFocusChangeListener(this);
        ((Button) L9(i5)).setOnFocusChangeListener(this);
        ((Button) L9(i6)).setOnFocusChangeListener(this);
        ((Button) L9(i7)).setOnFocusChangeListener(this);
        ((Button) L9(i8)).setOnFocusChangeListener(this);
        ((Button) L9(i9)).setOnFocusChangeListener(this);
        ((Button) L9(i10)).setOnFocusChangeListener(this);
        ((Button) L9(i11)).setOnFocusChangeListener(this);
        ((Button) L9(i12)).setOnFocusChangeListener(this);
        ((Button) L9(i13)).setOnFocusChangeListener(this);
        ((Button) L9(i14)).setOnFocusChangeListener(this);
        ((Button) L9(i15)).setOnFocusChangeListener(this);
        ((Button) L9(i16)).setOnFocusChangeListener(this);
        ((Button) L9(i17)).setOnFocusChangeListener(this);
        ((Button) L9(i18)).setOnFocusChangeListener(this);
        ((Button) L9(i19)).setOnFocusChangeListener(this);
        ((Button) L9(i20)).setOnFocusChangeListener(this);
        ((Button) L9(i21)).setOnFocusChangeListener(this);
        ((Button) L9(i22)).setOnFocusChangeListener(this);
        ((Button) L9(i23)).setOnFocusChangeListener(this);
        ((Button) L9(i24)).setOnFocusChangeListener(this);
        ((Button) L9(i25)).setOnFocusChangeListener(this);
        ((Button) L9(i26)).setOnFocusChangeListener(this);
        ((Button) L9(i27)).setOnFocusChangeListener(this);
        ((Button) L9(i28)).setOnFocusChangeListener(this);
        ((Button) L9(i29)).setOnFocusChangeListener(this);
        ((Button) L9(i30)).setOnFocusChangeListener(this);
        ((Button) L9(i31)).setOnFocusChangeListener(this);
        ((Button) L9(i32)).setOnFocusChangeListener(this);
        ((Button) L9(i33)).setOnFocusChangeListener(this);
        ((Button) L9(i34)).setOnFocusChangeListener(this);
        ((Button) L9(i35)).setOnFocusChangeListener(this);
        ((Button) L9(i36)).setOnFocusChangeListener(this);
        ((Button) L9(i37)).setOnFocusChangeListener(this);
        ((Button) L9(i38)).setOnFocusChangeListener(this);
        ((Button) L9(i39)).setOnFocusChangeListener(this);
        ((Button) L9(i40)).setOnFocusChangeListener(this);
        ((Button) L9(i41)).setOnFocusChangeListener(this);
        ((Button) L9(i42)).setOnFocusChangeListener(this);
        ((Button) L9(i43)).setOnFocusChangeListener(this);
        ((Button) L9(i44)).setOnFocusChangeListener(this);
        ((Button) L9(i45)).setOnFocusChangeListener(this);
        ((Button) L9(i46)).setOnFocusChangeListener(this);
        ((Button) L9(i47)).setOnFocusChangeListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ia(x2 x2Var, View view, boolean z) {
        kotlin.jvm.internal.k.f(x2Var, "this$0");
        if (z) {
            ((EditText) x2Var.L9(R.id.mEditSearch)).setHint("");
            ((ImageView) x2Var.L9(R.id.ivSearchHint)).setVisibility(8);
            ee.a<td.t> aVar = x2Var.J0;
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        String string = ((EditText) x2Var.L9(R.id.mEditSearch)).getText().toString();
        int length = string.length() - 1;
        int i = 0;
        boolean z2 = false;
        while (i <= length) {
            boolean z3 = kotlin.jvm.internal.k.h(string.charAt(!z2 ? i : length), 32) <= 0;
            if (z2) {
                if (!z3) {
                    break;
                } else {
                    length--;
                }
            } else if (z3) {
                i++;
            } else {
                z2 = true;
            }
        }
        if (TextUtils.isEmpty(string.subSequence(i, length + 1).toString())) {
            ((ImageView) x2Var.L9(R.id.ivSearchHint)).setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ja(x2 x2Var, View view, boolean z) {
        kotlin.jvm.internal.k.f(x2Var, "this$0");
        if (!z) {
            ((LinearLayout) x2Var.L9(R.id.mLayoutFeedBack)).setVisibility(8);
        } else {
            ((LinearLayout) x2Var.L9(R.id.mLayoutFeedBack)).setVisibility(0);
            x2Var.da();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ka() {
        this.A0.clear();
        this.A0.addAll(this.B0);
        this.C0.clear();
        this.C0.putAll(this.D0);
        f7.o0 o0Var = this.I0;
        if (o0Var != null) {
            o0Var.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ma(boolean z) {
        int i = R.id.mLayoutResult;
        if (((RelativeLayout) L9(i)) != null) {
            ((RelativeLayout) L9(i)).setVisibility(z ? 0 : 8);
        }
    }

    public ArrayList<Channel> B4() {
        return this.E0;
    }

    /* JADX INFO: renamed from: X9, reason: from bridge method before code generation */
    public k4 w9() {
        return new k4(this, this);
    }

    public final void aa(ee.a<td.t> aVar) {
        kotlin.jvm.internal.k.f(aVar, "callback");
        this.J0 = aVar;
    }

    public final void ba() {
        ((Button) L9(R.id.a)).requestFocus();
    }

    public void l9() {
        ((EditText) L9(R.id.mEditSearch)).setCursorVisible(true);
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        this.I0 = new f7.o0(contextG6, this.A0);
        int i = R.id.mRecyclerResult;
        ((RecyclerViewTV) L9(i)).setHasFixedSize(true);
        ((RecyclerViewTV) L9(i)).setLayoutManager(new LinearLayoutManagerTV(G6(), 1, false));
        ((RecyclerViewTV) L9(i)).setAdapter(this.I0);
        ha();
    }

    protected void o9() {
        ((SearchLiveRootView) L9(R.id.mRootView)).setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!(view instanceof ImageView)) {
            if (view instanceof TextView) {
                ((EditText) L9(R.id.mEditSearch)).getText().append((CharSequence) ((TextView) view).getTag().toString());
                return;
            }
            return;
        }
        ImageView imageView = (ImageView) view;
        if (imageView.getId() == R.id.mImageDelete) {
            int i = R.id.mEditSearch;
            if (((EditText) L9(i)).length() > 0) {
                ((EditText) L9(i)).getText().delete(((EditText) L9(i)).length() - 1, ((EditText) L9(i)).length());
                return;
            }
            return;
        }
        if (imageView.getId() == R.id.mImageClear) {
            ((EditText) L9(R.id.mEditSearch)).getText().clear();
            return;
        }
        if (imageView.getId() == R.id.mImageSpace) {
            ((EditText) L9(R.id.mEditSearch)).getText().append((CharSequence) " ");
        } else if (imageView.getId() == R.id.mImageFeedBack) {
            ((LinearLayout) L9(R.id.mLayoutFeedBack)).setVisibility(0);
            da();
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        ee.a<td.t> aVar;
        if (!z || (aVar = this.J0) == null) {
            return;
        }
        aVar.invoke();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x00ab */
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        View view;
        kotlin.jvm.internal.k.f(keyEvent, "event");
        boolean z = false;
        switch (keyEvent.getKeyCode()) {
            case 19:
                int i2 = R.id.mRecyclerResult;
                if (((RecyclerViewTV) L9(i2)).hasFocus() && ((RecyclerViewTV) L9(i2)).getChildAdapterPosition(((RecyclerViewTV) L9(i2)).getFocusedChild()) == 0) {
                    return true;
                }
                return false;
            case 20:
                int i3 = R.id.mRecyclerResult;
                if (((RecyclerViewTV) L9(i3)).hasFocus() && ((RecyclerViewTV) L9(i3)).getChildAdapterPosition(((RecyclerViewTV) L9(i3)).getFocusedChild()) == this.A0.size() - 1) {
                    z = true;
                }
                if (((ImageButton) L9(R.id.mImageFeedBack)).hasFocus()) {
                    return true;
                }
                return z;
            case 21:
                if (((RecyclerViewTV) L9(R.id.mRecyclerResult)).hasFocus() && (view = this.H0) != null) {
                    if (view == null) {
                        return true;
                    }
                    view.requestFocus();
                    return true;
                }
                return false;
            case 22:
                if (((RecyclerViewTV) L9(R.id.mRecyclerResult)).hasFocus() || ((LinearLayout) L9(R.id.mLayoutFeedBack)).hasFocus()) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    public boolean v9() {
        return this.z0;
    }

    public int y9() {
        return R.layout.fragment_search_live;
    }

    public void z3() {
        ArrayList arrayListI = g7.f.a.i();
        this.B0.clear();
        int size = arrayListI.size();
        for (int i = 0; i < size; i++) {
            String name = ((Channel) arrayListI.get(i)).getName();
            this.B0.add((Channel) arrayListI.get(i));
            this.D0.put(name, Integer.valueOf(i));
        }
    }

    public void T7(boolean z) {
        super.T7(z);
        if (z) {
            W9();
            return;
        }
        int i = R.id.mEditSearch;
        if (((EditText) L9(i)) != null) {
            ((EditText) L9(i)).setCursorVisible(true);
        }
    }
}
