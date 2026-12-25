package c9;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.R$id;
import com.module.R$layout;
import com.module.view.DownloadStatusView;
import com.module.view.SelectionView;
import core.request.result.SimpleProgramList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s extends c<SimpleProgramList> {
    private ee.q<? super View, ? super Integer, ? super SimpleProgramList, td.t> e;
    private int f;
    private int g;
    private boolean h;

    @Override // c9.c
    public long getItemId(int i) {
        return i;
    }

    public s() {
        super(R$layout.layout_item_selection, null, 2, null);
        this.f = SelectionView.t.a();
        this.g = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(s sVar, int i, SimpleProgramList simpleProgramList, View view) {
        kotlin.jvm.internal.k.f(sVar, "this$0");
        kotlin.jvm.internal.k.f(simpleProgramList, "$bean");
        ee.q<? super View, ? super Integer, ? super SimpleProgramList, td.t> qVar = sVar.e;
        if (qVar != null) {
            kotlin.jvm.internal.k.e(view, "it");
            qVar.a(view, Integer.valueOf(i), simpleProgramList);
        }
        if (sVar.h) {
            Iterator<T> it = sVar.g().iterator();
            while (it.hasNext()) {
                ((SimpleProgramList) it.next()).setSelected(false);
            }
            sVar.g().get(i).setSelected(true);
            sVar.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // c9.c
    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public void e(g gVar, final SimpleProgramList simpleProgramList) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(simpleProgramList, "bean");
        final int adapterPosition = gVar.getAdapterPosition();
        TextView textView = (TextView) gVar.a(R$id.mTextTitle);
        ImageView imageView = (ImageView) gVar.a(R$id.mImgPlaying);
        textView.setText(String.valueOf(simpleProgramList.getSeriesNumber()));
        if (this.h || !((this.g == -1 && this.f + 1 == simpleProgramList.getSeriesNumber()) || simpleProgramList.getSeriesNumber() == this.g)) {
            textView.setVisibility(0);
            imageView.setVisibility(4);
        } else {
            textView.setVisibility(4);
            imageView.setVisibility(0);
        }
        if (this.h) {
            q(gVar, simpleProgramList);
        }
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: c9.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s.s(this.a, adapterPosition, simpleProgramList, view);
            }
        });
    }

    public final void t(ee.q<? super View, ? super Integer, ? super SimpleProgramList, td.t> qVar) {
        kotlin.jvm.internal.k.f(qVar, "listener");
        this.e = qVar;
    }

    public final void u(int i, int i2) {
        this.f = i;
        this.g = i2;
        notifyDataSetChanged();
    }

    private final void q(g gVar, SimpleProgramList simpleProgramList) {
        if (simpleProgramList.isDownloaded()) {
            int i = R$id.mIvDownload;
            ((DownloadStatusView) gVar.a(i)).setVisibility(0);
            ((DownloadStatusView) gVar.a(i)).setFraction(simpleProgramList.getFraction());
        } else if (simpleProgramList.isDownloading()) {
            int i2 = R$id.mIvDownload;
            ((DownloadStatusView) gVar.a(i2)).setVisibility(0);
            ((DownloadStatusView) gVar.a(i2)).setFraction(simpleProgramList.getFraction());
        } else {
            ((DownloadStatusView) gVar.a(R$id.mIvDownload)).setVisibility(8);
        }
        if (simpleProgramList.isSelected()) {
            ((ImageView) gVar.a(R$id.mIvSelect)).setVisibility(0);
        } else {
            ((ImageView) gVar.a(R$id.mIvSelect)).setVisibility(8);
        }
    }
}
