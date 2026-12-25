package ka;

import com.module.view.notice.NoticeTextView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ NoticeTextView a;

    public /* synthetic */ c(NoticeTextView noticeTextView) {
        this.a = noticeTextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NoticeTextView.h(this.a);
    }
}
