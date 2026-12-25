package g8;

import android.view.KeyEvent;
import android.view.View;
import av.x0;
import ca.c0;
import ca.l1;
import com.main.R;
import com.module.event.FreeColumnGetDataEvent;
import com.module.event.RequestLiveColumnSuccessEvent;
import com.module.view.LoadingView;
import com.open.leanback.widget.VerticalGridView;
import com.widget.utils.SimpleItemDecoration;
import core.request.result.AssetList;
import core.request.result.Channel;
import core.request.result.ChildColumn;
import core.request.result.GetColumnContentsResultData;
import core.request.result.GetLiveDataResult;
import core.request.result.GetLiveDataResultData;
import core.request.result.GetShelveData;
import core.request.result.GetShelveResult;
import e9.f;
import ee.l;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k9.d;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.k;
import me.jessyan.autosize.utils.AutoSizeUtils;
import org.greenrobot.eventbus.ThreadMode;
import re.m;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c extends f<b8.a> implements b8.b {
    public static final a N0 = new a(null);
    private static final int O0 = 12;
    private static final int P0 = 9;
    private z7.a D0;
    private boolean E0;
    private List<ChildColumn> G0;
    private int J0;
    private ChildColumn K0;
    private boolean L0;
    public Map<Integer, View> M0 = new LinkedHashMap();
    private final String B0 = c.class.getSimpleName();
    private boolean C0 = true;
    private List<ChildColumn> F0 = new ArrayList();
    private HashMap<Integer, List<AssetList>> H0 = new HashMap<>();
    private List<Channel> I0 = new ArrayList();

    public View J9(int i8) {
        View viewFindViewById;
        Map<Integer, View> map = this.M0;
        View view = map.get(Integer.valueOf(i8));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i8)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i8), viewFindViewById);
        return viewFindViewById;
    }

    public void R2() {
        this.L0 = true;
        Q9();
    }

    public void k9() {
        this.M0.clear();
    }

    private final void P9() {
        List<ChildColumn> childColumnList;
        Object objA = o9.a.a.a(d.a.h());
        GetColumnContentsResultData getColumnContentsResultData = objA instanceof GetColumnContentsResultData ? (GetColumnContentsResultData) objA : null;
        if (getColumnContentsResultData == null || (childColumnList = getColumnContentsResultData.getChildColumnList()) == null) {
            return;
        }
        for (ChildColumn childColumn : childColumnList) {
            if (k.a(childColumn.getFree(), "1")) {
                this.K0 = childColumn;
                g7.f.a.U(childColumn.getId());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S9(l tmp0, Object obj) {
        k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T9(l tmp0, Object obj) {
        k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: renamed from: N9, reason: from bridge method before code generation */
    public b8.a w9() {
        return new d8.d(this, this);
    }

    public boolean O9() {
        z7.a aVar = this.D0;
        return aVar != null && aVar.j();
    }

    public final void Q9() {
        if (this.L0) {
            int i8 = this.J0;
            List<ChildColumn> list = this.G0;
            if (i8 >= (list != null ? list.size() : 0)) {
                LoadingView loadingView = (LoadingView) J9(R.id.mLoadingView);
                if (loadingView != null) {
                    loadingView.setVisibility(8);
                }
                z7.a aVar = this.D0;
                if (aVar != null) {
                    aVar.m(this.F0, this.I0, this.H0);
                }
            }
        }
    }

    public boolean T2() {
        LoadingView loadingView;
        z7.a aVar = this.D0;
        if (aVar != null && aVar.g()) {
            View view = (VerticalGridView) J9(R.id.mRecyclerFreeArea);
            if (view == null && (view = (LoadingView) J9(R.id.mLoadingView)) == null) {
                return false;
            }
            return view.requestFocus();
        }
        int i8 = R.id.mLoadingView;
        LoadingView loadingView2 = (LoadingView) J9(i8);
        if (!(loadingView2 != null && loadingView2.getVisibility() == 0) || (loadingView = (LoadingView) J9(i8)) == null) {
            return false;
        }
        return loadingView.requestFocus();
    }

    public boolean U4() {
        z7.a aVar = this.D0;
        return aVar != null && aVar.h();
    }

    public void X(GetShelveResult getShelveDataResult, int i8) {
        k.f(getShelveDataResult, "getShelveDataResult");
        this.J0++;
        GetShelveData data = getShelveDataResult.getData();
        if (wa.b.d(data != null ? data.getAssetList() : null)) {
            Q9();
            return;
        }
        HashMap<Integer, List<AssetList>> map = this.H0;
        Integer numValueOf = Integer.valueOf(i8);
        List assetList = getShelveDataResult.getData().getAssetList();
        k.d(assetList, "null cannot be cast to non-null type kotlin.collections.MutableList<core.request.result.AssetList>");
        List<AssetList> listB = a0.b(assetList);
        map.put(numValueOf, listB);
        x0.p(G6(), listB);
        Q9();
    }

    public void X0() {
        List<ChildColumn> list;
        if (this.E0) {
            if (this.F0.size() > 0 && this.H0.size() > 0 && this.I0.size() > 0) {
                int size = this.H0.size();
                List<ChildColumn> list2 = this.G0;
                if (size >= (list2 != null ? list2.size() : 0)) {
                    LoadingView loadingView = (LoadingView) J9(R.id.mLoadingView);
                    if (loadingView != null) {
                        loadingView.setVisibility(8);
                    }
                    z7.a aVar = this.D0;
                    if (aVar != null) {
                        aVar.m(this.F0, this.I0, this.H0);
                        return;
                    }
                    return;
                }
            }
            int i8 = R.id.mLoadingView;
            LoadingView loadingView2 = (LoadingView) J9(i8);
            if (loadingView2 != null) {
                loadingView2.setVisibility(0);
            }
            if (this.I0.size() == 0) {
                if (this.K0 == null) {
                    P9();
                    ChildColumn childColumn = this.K0;
                    if (childColumn != null && !this.F0.contains(childColumn)) {
                        this.F0.add(0, childColumn);
                    }
                }
                ChildColumn childColumn2 = this.K0;
                if (childColumn2 == null) {
                    this.L0 = true;
                }
                if (childColumn2 != null) {
                    this.L0 = false;
                    U9(childColumn2);
                }
            }
            if (this.G0 == null) {
                Object objA = o9.a.a.a(d.a.e());
                GetColumnContentsResultData getColumnContentsResultData = objA instanceof GetColumnContentsResultData ? (GetColumnContentsResultData) objA : null;
                List childColumnList = getColumnContentsResultData != null ? getColumnContentsResultData.getChildColumnList() : null;
                this.G0 = childColumnList;
                if (childColumnList != null) {
                    this.F0.addAll(childColumnList);
                }
            }
            int size2 = this.H0.size();
            List<ChildColumn> list3 = this.G0;
            if (size2 >= (list3 != null ? list3.size() : 0) || (list = this.G0) == null) {
                return;
            }
            LoadingView loadingView3 = (LoadingView) J9(i8);
            if (loadingView3 != null) {
                loadingView3.setVisibility(0);
            }
            this.H0.clear();
            this.J0 = 0;
            R9(list);
        }
    }

    @m(threadMode = ThreadMode.MAIN)
    public final void freeColumDataMessage(FreeColumnGetDataEvent event) {
        k.f(event, "event");
        X0();
    }

    public void k2(GetLiveDataResult data) {
        List channelList;
        k.f(data, "data");
        GetLiveDataResultData data2 = data.getData();
        if (data2 != null && (channelList = data2.getChannelList()) != null) {
            this.I0.clear();
            this.I0.addAll(channelList);
        }
        this.L0 = true;
        Q9();
    }

    public void l9() {
        this.D0 = new z7.a(new b(this), null, 2, null);
        this.E0 = true;
        int i8 = R.id.mRecyclerFreeArea;
        VerticalGridView mRecyclerFreeArea = (VerticalGridView) J9(i8);
        k.e(mRecyclerFreeArea, "mRecyclerFreeArea");
        c0.p(mRecyclerFreeArea, true, false, null, 6, null);
        ((VerticalGridView) J9(i8)).addItemDecoration(new SimpleItemDecoration(AutoSizeUtils.dp2px(G6(), 21.0f), false, false, 4, null));
        ((VerticalGridView) J9(i8)).setAdapter(this.D0);
    }

    protected void o9() {
        if (this.I0.size() > 0) {
            int size = this.H0.size();
            List<ChildColumn> list = this.G0;
            if (size >= (list != null ? list.size() : 0) && this.G0 != null) {
                return;
            }
        }
        X0();
    }

    public boolean onKeyDown(int i8, KeyEvent event) {
        k.f(event, "event");
        if (i8 == 4) {
            ee.a aVarE9 = E9();
            if (aVarE9 != null) {
                aVarE9.invoke();
            }
            return true;
        }
        if (i8 != 19 || !O9()) {
            return false;
        }
        ee.a aVarF9 = F9();
        if (aVarF9 != null) {
            aVarF9.invoke();
        }
        return true;
    }

    @m(threadMode = ThreadMode.MAIN)
    public final void requestLiveColumnSuccessMessage(RequestLiveColumnSuccessEvent event) {
        k.f(event, "event");
        X0();
    }

    public void s(String errCode, int i8) {
        k.f(errCode, "errCode");
        this.J0++;
        Q9();
    }

    public boolean v9() {
        return this.C0;
    }

    public int y9() {
        return R.layout.fragment_freefragment;
    }

    private final void R9(List<ChildColumn> list) {
        Observable.fromIterable(list).subscribe(new a(new c(this)), new b(d.e));
    }

    private final void U9(ChildColumn childColumn) {
        int id = childColumn.getId();
        ((b8.a) u9()).X0(id, (String) l1.b.b().f(String.valueOf(id), ""));
    }

    public void Q7() {
        super.Q7();
        k9();
    }
}
