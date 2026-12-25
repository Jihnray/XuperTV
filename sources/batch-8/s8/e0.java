package s8;

import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mine.R;
import com.module.event.RefreshUerInfoDisplayEvent;
import com.module.view.LoadingView;
import com.widget.utils.SimpleItemDecoration;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.ExchangeOrderInfo;
import core.request.result.GetExchangeOrderInfoResult;
import core.request.result.GetOrderInfoResult;
import core.request.result.OrderInfo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import me.jessyan.autosize.utils.AutoSizeUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e0 extends c<m8.s> implements m8.t, AdapterView.OnItemSelectedListener {
    private i8.v C0;
    private List<String> D0;
    private int G0;
    private boolean H0;
    public Map<Integer, View> I0 = new LinkedHashMap();
    private boolean B0 = true;
    private final td.f E0 = td.g.a(d.e);
    private String F0 = "0";

    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    public View S9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.I0;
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

    public void k9() {
        this.I0.clear();
    }

    protected void o9() {
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    private final void X0() {
        Log.d("OrderHistory", "initData");
        eb.e0 e0Var = eb.e0.a;
        if (e0Var.M()) {
            String string = a7().getString(R.string.personal_order_history);
            kotlin.jvm.internal.k.e(string, "resources.getString(R.st…g.personal_order_history)");
            String string2 = a7().getString(R.string.personal_exchange_record);
            kotlin.jvm.internal.k.e(string2, "resources.getString(R.st…personal_exchange_record)");
            this.D0 = ud.j.i(new String[]{string, string2});
            ca("0");
        } else if (e0Var.N()) {
            String string3 = a7().getString(R.string.personal_exchange_record);
            kotlin.jvm.internal.k.e(string3, "resources.getString(R.st…personal_exchange_record)");
            this.D0 = ud.j.i(new String[]{string3});
            ca("1");
        }
        Log.d("OrderHistory", "mTitles:" + this.D0);
        int i = R.id.recyclerView;
        RecyclerView recyclerView = (RecyclerView) S9(i);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(K8(), 0, false));
        }
        i8.v vVar = new i8.v();
        this.C0 = vVar;
        vVar.n(this.D0);
        RecyclerView recyclerView2 = (RecyclerView) S9(i);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.C0);
        }
        RecyclerView recyclerView3 = (RecyclerView) S9(i);
        if (recyclerView3 != null) {
            recyclerView3.post(new d0(this));
        }
        i8.v vVar2 = this.C0;
        if (vVar2 == null) {
            return;
        }
        vVar2.w(new c(this));
    }

    private final i8.z X9() {
        return (i8.z) this.E0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void aa(e0 e0Var) {
        kotlin.jvm.internal.k.f(e0Var, "this$0");
        RecyclerView recyclerView = (RecyclerView) e0Var.S9(R.id.recyclerView);
        View childAt = recyclerView != null ? recyclerView.getChildAt(0) : null;
        if (childAt == null) {
            return;
        }
        childAt.setSelected(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ba(e0 e0Var) {
        View childAt;
        kotlin.jvm.internal.k.f(e0Var, "this$0");
        int i = R.id.mListView;
        RecyclerView recyclerView = (RecyclerView) e0Var.S9(i);
        if (recyclerView != null) {
            recyclerView.requestFocusFromTouch();
        }
        RecyclerView recyclerView2 = (RecyclerView) e0Var.S9(i);
        if (recyclerView2 == null || (childAt = recyclerView2.getChildAt(0)) == null) {
            return;
        }
        childAt.requestFocus();
    }

    public String F1() {
        return this.F0;
    }

    protected boolean F9() {
        View childAt;
        int i = R.id.mListView;
        RecyclerView recyclerView = (RecyclerView) S9(i);
        if (recyclerView != null && recyclerView.hasFocus()) {
            this.H0 = false;
        }
        RecyclerView recyclerView2 = (RecyclerView) S9(R.id.recyclerView);
        if ((recyclerView2 == null || (childAt = recyclerView2.getChildAt(0)) == null || !childAt.hasFocus()) ? false : true) {
            return true;
        }
        RecyclerView recyclerView3 = (RecyclerView) S9(i);
        return recyclerView3 != null && recyclerView3.hasFocus();
    }

    public boolean G9() {
        return this.H0;
    }

    public void H(GetExchangeOrderInfoResult getExchangeOrderInfoResult) {
        List listU;
        kotlin.jvm.internal.k.f(getExchangeOrderInfoResult, "data");
        if (getExchangeOrderInfoResult.getData().size() <= 0) {
            int i = R.id.mTextNoRecords;
            TextView textView = (TextView) S9(i);
            if (textView != null) {
                textView.setText(g7(R.string.personal_no_conversion_recordes));
            }
            TextView textView2 = (TextView) S9(i);
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            ImageView imageView = (ImageView) S9(R.id.mIvNoRecords);
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            RecyclerView recyclerView = (RecyclerView) S9(R.id.mListView);
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            TextView textView3 = (TextView) S9(R.id.text_order_history_num);
            if (textView3 == null) {
                return;
            }
            textView3.setVisibility(8);
            return;
        }
        TextView textView4 = (TextView) S9(R.id.mTextNoRecords);
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        ImageView imageView2 = (ImageView) S9(R.id.mIvNoRecords);
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        RecyclerView recyclerView2 = (RecyclerView) S9(R.id.mListView);
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        List<ExchangeOrderInfo> data = getExchangeOrderInfoResult.getData();
        if (data != null) {
            ArrayList arrayList = new ArrayList(ud.j.m(data, 10));
            for (ExchangeOrderInfo exchangeOrderInfo : data) {
                kotlin.jvm.internal.k.d(exchangeOrderInfo, "null cannot be cast to non-null type kotlin.Any");
                arrayList.add(exchangeOrderInfo);
            }
            listU = ud.j.U(arrayList);
        } else {
            listU = null;
        }
        X9().l(listU);
        X9().notifyDataSetChanged();
        int i2 = R.id.text_order_history_num;
        TextView textView5 = (TextView) S9(i2);
        if (textView5 != null) {
            textView5.setVisibility(0);
        }
        TextView textView6 = (TextView) S9(i2);
        if (textView6 == null) {
            return;
        }
        textView6.setText(h7(R.string.total, new Object[]{Integer.valueOf(getExchangeOrderInfoResult.getData().size())}));
    }

    public boolean H9() {
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) S9(R.id.mRootLayout);
        return (autoLinearLayout != null ? autoLinearLayout.getFocusedChild() : null) != null;
    }

    public boolean J9() {
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) S9(R.id.mRootLayout);
        return autoLinearLayout != null && autoLinearLayout.getVisibility() == 0;
    }

    public void K(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        androidx.fragment.app.e eVarZ6 = z6();
        kotlin.jvm.internal.k.d(eVarZ6, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
        com.module.basemvp.a.F5((com.module.basemvp.a) eVarZ6, str, false, null, null, null, null, null, 126, null);
        int i = R.id.mTextNoRecords;
        TextView textView = (TextView) S9(i);
        if (textView != null) {
            textView.setText(g7(R.string.personal_order_record_get_failed));
        }
        TextView textView2 = (TextView) S9(i);
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        ImageView imageView = (ImageView) S9(R.id.mIvNoRecords);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        RecyclerView recyclerView = (RecyclerView) S9(R.id.mListView);
        if (recyclerView == null) {
            return;
        }
        recyclerView.setVisibility(8);
    }

    public boolean K9() {
        RecyclerView recyclerView = (RecyclerView) S9(R.id.mListView);
        return recyclerView != null && recyclerView.hasFocus();
    }

    public void L9() {
        RecyclerView recyclerView = (RecyclerView) S9(R.id.mListView);
        if (recyclerView != null) {
            recyclerView.requestFocus();
        }
    }

    public void M9() {
        View childAt;
        View childAt2;
        int i = R.id.recyclerView;
        RecyclerView recyclerView = (RecyclerView) S9(i);
        if (recyclerView != null && (childAt2 = recyclerView.getChildAt(0)) != null) {
            childAt2.requestFocus();
        }
        RecyclerView recyclerView2 = (RecyclerView) S9(i);
        View childAt3 = recyclerView2 != null ? recyclerView2.getChildAt(0) : null;
        if (childAt3 != null) {
            childAt3.setSelected(false);
        }
        List<String> list = this.D0;
        if (list == null || list.size() < 1) {
            return;
        }
        RecyclerView recyclerView3 = (RecyclerView) S9(i);
        if ((recyclerView3 == null || (childAt = recyclerView3.getChildAt(1)) == null || !childAt.isSelected()) ? false : true) {
            RecyclerView recyclerView4 = (RecyclerView) S9(i);
            View childAt4 = recyclerView4 != null ? recyclerView4.getChildAt(1) : null;
            if (childAt4 == null) {
                return;
            }
            childAt4.setSelected(false);
        }
    }

    public final List<String> Y9() {
        return this.D0;
    }

    /* JADX INFO: renamed from: Z9, reason: from bridge method before code generation */
    public m8.s w9() {
        return new o8.v(this, this);
    }

    public void c() {
        LoadingView loadingView = (LoadingView) S9(R.id.mLoadingView);
        if (loadingView == null) {
            return;
        }
        loadingView.setVisibility(0);
    }

    public void ca(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.F0 = str;
    }

    public void d() {
        LoadingView loadingView = (LoadingView) S9(R.id.mLoadingView);
        if (loadingView == null) {
            return;
        }
        loadingView.setVisibility(8);
    }

    public void k0(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        androidx.fragment.app.e eVarZ6 = z6();
        kotlin.jvm.internal.k.d(eVarZ6, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
        com.module.basemvp.a.F5((com.module.basemvp.a) eVarZ6, str, false, null, null, null, null, null, 126, null);
        LoadingView loadingView = (LoadingView) S9(R.id.mLoadingView);
        if (loadingView != null) {
            loadingView.setVisibility(8);
        }
        int i = R.id.mTextNoRecords;
        TextView textView = (TextView) S9(i);
        if (textView != null) {
            textView.setText(g7(R.string.personal_conversion_record_get_failed));
        }
        TextView textView2 = (TextView) S9(i);
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        ImageView imageView = (ImageView) S9(R.id.mIvNoRecords);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        RecyclerView recyclerView = (RecyclerView) S9(R.id.mListView);
        if (recyclerView == null) {
            return;
        }
        recyclerView.setVisibility(8);
    }

    public void o0(GetOrderInfoResult getOrderInfoResult) {
        List listU;
        kotlin.jvm.internal.k.f(getOrderInfoResult, "data");
        List data = getOrderInfoResult.getData();
        if ((data != null ? data.size() : 0) <= 0) {
            int i = R.id.mTextNoRecords;
            TextView textView = (TextView) S9(i);
            if (textView != null) {
                textView.setText(g7(R.string.personal_no_order_recordes));
            }
            TextView textView2 = (TextView) S9(i);
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            ImageView imageView = (ImageView) S9(R.id.mIvNoRecords);
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            RecyclerView recyclerView = (RecyclerView) S9(R.id.mListView);
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            TextView textView3 = (TextView) S9(R.id.text_order_history_num);
            if (textView3 == null) {
                return;
            }
            textView3.setVisibility(8);
            return;
        }
        TextView textView4 = (TextView) S9(R.id.mTextNoRecords);
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        ImageView imageView2 = (ImageView) S9(R.id.mIvNoRecords);
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        RecyclerView recyclerView2 = (RecyclerView) S9(R.id.mListView);
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        List<OrderInfo> data2 = getOrderInfoResult.getData();
        if (data2 != null) {
            ArrayList arrayList = new ArrayList(ud.j.m(data2, 10));
            for (OrderInfo orderInfo : data2) {
                kotlin.jvm.internal.k.d(orderInfo, "null cannot be cast to non-null type kotlin.Any");
                arrayList.add(orderInfo);
            }
            listU = ud.j.U(arrayList);
        } else {
            listU = null;
        }
        X9().l(listU);
        X9().notifyDataSetChanged();
        int i2 = R.id.text_order_history_num;
        TextView textView5 = (TextView) S9(i2);
        if (textView5 != null) {
            textView5.setVisibility(0);
        }
        TextView textView6 = (TextView) S9(i2);
        if (textView6 == null) {
            return;
        }
        int i3 = R.string.total;
        Object[] objArr = new Object[1];
        List data3 = getOrderInfoResult.getData();
        objArr[0] = data3 != null ? Integer.valueOf(data3.size()) : null;
        textView6.setText(h7(i3, objArr));
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (i == 20) {
            int i2 = R.id.recyclerView;
            if (((RecyclerView) S9(i2)).hasFocus()) {
                int i3 = R.id.mListView;
                RecyclerView recyclerView = (RecyclerView) S9(i3);
                if (recyclerView != null && recyclerView.getVisibility() == 0) {
                    RecyclerView recyclerView2 = (RecyclerView) S9(i3);
                    if (recyclerView2 != null) {
                        recyclerView2.post(new c0(this));
                    }
                } else {
                    RecyclerView recyclerView3 = (RecyclerView) S9(i2);
                    View childAt = recyclerView3 != null ? recyclerView3.getChildAt(this.G0) : null;
                    if (childAt != null) {
                        childAt.setSelected(false);
                    }
                }
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @re.m
    public final void refreshUerInfoDisplayMessage(RefreshUerInfoDisplayEvent refreshUerInfoDisplayEvent) {
        kotlin.jvm.internal.k.f(refreshUerInfoDisplayEvent, "event");
        X0();
        ((m8.s) u9()).F();
    }

    public boolean v9() {
        return this.B0;
    }

    public int y9() {
        return R.layout.fragment_order_history;
    }

    public void e8() {
        super.e8();
        if (eb.e0.a.O()) {
            ((m8.s) u9()).getRequest();
        }
    }

    public void l9() {
        X0();
        X9().setHasStableIds(true);
        int i = R.id.mListView;
        RecyclerView recyclerView = (RecyclerView) S9(i);
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
        }
        RecyclerView recyclerView2 = (RecyclerView) S9(i);
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(K8(), 1, false));
        }
        RecyclerView recyclerView3 = (RecyclerView) S9(i);
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new SimpleItemDecoration(AutoSizeUtils.dp2px(G6(), 32.0f), false, false, 4, null));
        }
        RecyclerView recyclerView4 = (RecyclerView) S9(i);
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(X9());
        }
        X9().v(new a(this));
        O9(new b(this));
    }
}
