package wc;

import ca.s1;
import com.module.bean.AudioInfoBean;
import com.module.bean.DefinitionBean;
import com.module.bean.SourceBean;
import com.module.view.MFInfoBar;
import com.titan.ranger.bean.Media;
import com.titan.ranger.bean.Program;
import com.titans.entity.RangerPlayTag;
import com.vod.R;
import core.request.result.AssetData;
import core.request.result.TotalMovieListItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class n1$h extends kotlin.jvm.internal.l implements ee.l<ArrayList<Media>, td.t> {
    final /* synthetic */ kotlin.jvm.internal.w<ArrayList<Media>> e;
    final /* synthetic */ kotlin.jvm.internal.w<TotalMovieListItem> f;
    final /* synthetic */ n1 g;
    final /* synthetic */ ArrayList<Media> h;
    final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n1$h(kotlin.jvm.internal.w<ArrayList<Media>> wVar, kotlin.jvm.internal.w<TotalMovieListItem> wVar2, n1 n1Var, ArrayList<Media> arrayList, String str) {
        super(1);
        this.e = wVar;
        this.f = wVar2;
        this.g = n1Var;
        this.h = arrayList;
        this.i = str;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0053 */
    public final void b(ArrayList<Media> arrayList) {
        Integer numValueOf;
        List simpleProgramList;
        String language;
        String language2;
        kotlin.jvm.internal.k.e(arrayList, "it");
        if (!arrayList.isEmpty()) {
            ((ArrayList) this.e.a).addAll(arrayList);
        }
        if (((ArrayList) this.e.a).isEmpty()) {
            Object obj = this.f.a;
            if (obj != null) {
                kotlin.jvm.internal.k.c(obj);
                if (((TotalMovieListItem) obj).getMovieList() == null) {
                    n1.eb(this.g, false);
                    ((MFInfoBar) this.g.sa(R.id.mInfoBar)).setStatus(9);
                    n1.Bb(this.g);
                } else {
                    n1.eb(this.g, true);
                    s1.h(this.g.G6(), this.g.h7(R.string.vod_play_no_source_available, new Object[]{ca.w.a.F()}), new int[0]);
                    ((MFInfoBar) this.g.sa(R.id.mInfoBar)).setStatus(-2);
                }
            } else {
                n1.eb(this.g, true);
                s1.h(this.g.G6(), this.g.h7(R.string.vod_play_no_source_available, new Object[]{ca.w.a.F()}), new int[0]);
                ((MFInfoBar) this.g.sa(R.id.mInfoBar)).setStatus(-2);
            }
            n1.kb(this.g, false);
            n1.mb(this.g, true);
            n1.lb(this.g, true);
            return;
        }
        n1.mb(this.g, true);
        n1.lb(this.g, true);
        int size = n1.Da(this.g).size();
        for (int i = 0; i < size; i++) {
            if (kotlin.jvm.internal.k.a(((DefinitionBean) n1.Da(this.g).get(i)).getQuality(), n1.Sa(this.g).getQualityValue())) {
                n1.pb(this.g, i);
                break;
            }
        }
        DefinitionBean definitionBean = (DefinitionBean) n1.Da(this.g).get(n1.Ma(this.g));
        n1.Wa(this.g, definitionBean);
        SourceBean selectSource = definitionBean.getSelectSource();
        String name = this.h.get(0).getName();
        ArrayList<Media> arrayList2 = this.h;
        n1 n1Var = this.g;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (kotlin.jvm.internal.k.a(((Media) obj2).getQuality(), n1.Sa(n1Var).getQualityValue())) {
                arrayList3.add(obj2);
            }
        }
        ArrayList<Media> arrayList4 = this.h;
        ArrayList arrayList5 = new ArrayList();
        Iterator<T> it = arrayList4.iterator();
        while (true) {
            numValueOf = null;
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String lang = ((Media) next).getLang();
            AudioInfoBean selectAduio = selectSource.getSelectAduio();
            if (selectAduio != null && (language2 = selectAduio.getLanguage()) != null) {
                str = language2;
            }
            if (me.l.t(lang, str, false, 2, null)) {
                arrayList5.add(next);
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayList5 = new ArrayList();
            for (Object obj3 : arrayList3) {
                String lang2 = ((Media) obj3).getLang();
                AudioInfoBean selectAduio2 = selectSource.getSelectAduio();
                if (selectAduio2 == null || (language = selectAduio2.getLanguage()) == null) {
                    language = "";
                }
                if (me.l.t(lang2, language, false, 2, null)) {
                    arrayList5.add(obj3);
                }
            }
        }
        if (!arrayList5.isEmpty()) {
            name = ((Media) arrayList5.get(0)).getName();
        }
        List listDa = n1.Da(this.g);
        if (listDa != null) {
            Iterator it2 = listDa.iterator();
            while (it2.hasNext()) {
                int i2 = 0;
                for (Object obj4 : ((DefinitionBean) it2.next()).getSourceList()) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        ud.l.l();
                    }
                    SourceBean sourceBean = (SourceBean) obj4;
                    if (definitionBean.getSelectSourceIndex() == i2) {
                        name = sourceBean.getContentId();
                    }
                    i2 = i3;
                }
            }
        }
        String str2 = name;
        n1.kb(this.g, true);
        n1.eb(this.g, true);
        String strNa = n1.Na(this.g);
        String value = RangerPlayTag.VOD.getValue();
        String str3 = this.i;
        String str4 = str3 == null ? "" : str3;
        AssetData assetDataFa = n1.Fa(this.g);
        if (assetDataFa != null && (simpleProgramList = assetDataFa.getSimpleProgramList()) != null) {
            numValueOf = Integer.valueOf(simpleProgramList.size());
        }
        Program program = new Program(strNa, value, str4, String.valueOf(numValueOf), n1.Ha(this.g), "user", this.h, str2, 0L);
        if (n1.Ga(this.g)) {
            n1.Xa(this.g);
        }
        n1.ua(this.g, program);
        n1 n1Var2 = this.g;
        n1.Va(n1Var2, n1.Pa(n1Var2), n1.Na(this.g));
        this.g.U3();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((ArrayList) obj);
        return td.t.a;
    }
}
